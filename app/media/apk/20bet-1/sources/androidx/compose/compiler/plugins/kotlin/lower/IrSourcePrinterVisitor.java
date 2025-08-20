package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.exifinterface.media.ExifInterface;
import com.amplitude.api.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.Modality;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrAnonymousInitializer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationBase;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrEnumEntry;
import org.jetbrains.kotlin.ir.declarations.IrErrorDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrExternalPackageFragment;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrLocalDelegatedProperty;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrPackageFragment;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrScript;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrTypeAlias;
import org.jetbrains.kotlin.ir.declarations.IrTypeParameter;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.expressions.IrBlock;
import org.jetbrains.kotlin.ir.expressions.IrBlockBody;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrBreak;
import org.jetbrains.kotlin.ir.expressions.IrBreakContinue;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrCallableReference;
import org.jetbrains.kotlin.ir.expressions.IrCatch;
import org.jetbrains.kotlin.ir.expressions.IrClassReference;
import org.jetbrains.kotlin.ir.expressions.IrComposite;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstKind;
import org.jetbrains.kotlin.ir.expressions.IrConstantArray;
import org.jetbrains.kotlin.ir.expressions.IrConstantObject;
import org.jetbrains.kotlin.ir.expressions.IrConstantPrimitive;
import org.jetbrains.kotlin.ir.expressions.IrConstantValue;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrContainerExpression;
import org.jetbrains.kotlin.ir.expressions.IrContinue;
import org.jetbrains.kotlin.ir.expressions.IrDeclarationReference;
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrDoWhileLoop;
import org.jetbrains.kotlin.ir.expressions.IrDynamicExpression;
import org.jetbrains.kotlin.ir.expressions.IrDynamicMemberExpression;
import org.jetbrains.kotlin.ir.expressions.IrDynamicOperatorExpression;
import org.jetbrains.kotlin.ir.expressions.IrElseBranch;
import org.jetbrains.kotlin.ir.expressions.IrEnumConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrErrorCallExpression;
import org.jetbrains.kotlin.ir.expressions.IrErrorExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody;
import org.jetbrains.kotlin.ir.expressions.IrFieldAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionReference;
import org.jetbrains.kotlin.ir.expressions.IrGetClass;
import org.jetbrains.kotlin.ir.expressions.IrGetEnumValue;
import org.jetbrains.kotlin.ir.expressions.IrGetField;
import org.jetbrains.kotlin.ir.expressions.IrGetObjectValue;
import org.jetbrains.kotlin.ir.expressions.IrGetSingletonValue;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrInstanceInitializerCall;
import org.jetbrains.kotlin.ir.expressions.IrLocalDelegatedPropertyReference;
import org.jetbrains.kotlin.ir.expressions.IrLoop;
import org.jetbrains.kotlin.ir.expressions.IrMemberAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrPropertyReference;
import org.jetbrains.kotlin.ir.expressions.IrRawFunctionReference;
import org.jetbrains.kotlin.ir.expressions.IrReturn;
import org.jetbrains.kotlin.ir.expressions.IrSetField;
import org.jetbrains.kotlin.ir.expressions.IrSetValue;
import org.jetbrains.kotlin.ir.expressions.IrSpreadElement;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.IrStringConcatenation;
import org.jetbrains.kotlin.ir.expressions.IrSuspendableExpression;
import org.jetbrains.kotlin.ir.expressions.IrSuspensionPoint;
import org.jetbrains.kotlin.ir.expressions.IrSyntheticBody;
import org.jetbrains.kotlin.ir.expressions.IrThrow;
import org.jetbrains.kotlin.ir.expressions.IrTry;
import org.jetbrains.kotlin.ir.expressions.IrTypeOperator;
import org.jetbrains.kotlin.ir.expressions.IrTypeOperatorCall;
import org.jetbrains.kotlin.ir.expressions.IrValueAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.IrVarargElement;
import org.jetbrains.kotlin.ir.expressions.IrWhen;
import org.jetbrains.kotlin.ir.expressions.IrWhileLoop;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol;
import org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol;
import org.jetbrains.kotlin.ir.symbols.IrTypeAliasSymbol;
import org.jetbrains.kotlin.ir.types.IrDynamicType;
import org.jetbrains.kotlin.ir.types.IrErrorType;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrStarProjection;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeAbbreviation;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.IrTypePredicatesKt;
import org.jetbrains.kotlin.ir.types.IrTypeProjection;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementVisitor;
import org.jetbrains.kotlin.ir.visitors.IrElementVisitorVoid;
import org.jetbrains.kotlin.ir.visitors.IrVisitorsKt;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.types.Variance;
import org.jetbrains.kotlin.utils.Printer;
/* compiled from: IrSourcePrinter.kt */
@Metadata(d1 = {"\u0000\u0094\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0017\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0082\bJ&\u0010 \u001a\u00020\u00062\u001b\u0010!\u001a\u0017\u0012\b\u0012\u00060#j\u0002`$\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b%H\u0082\bJ\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060'2\u0006\u0010(\u001a\u00020)H\u0002J\u0017\u0010*\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0082\bJ\u0010\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020)H\u0002J\u0012\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\u000e\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u000202J\b\u00103\u001a\u00020\u000fH\u0002J\u0012\u00103\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\u0010\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u000206H\u0002J\u0016\u00107\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u0002060'H\u0002J\u0010\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020GH\u0016J\u0010\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020QH\u0016J\u0014\u0010R\u001a\u00020\u001d2\n\u0010:\u001a\u0006\u0012\u0002\b\u00030SH\u0016J\u0010\u0010T\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020\u001d2\u0006\u0010:\u001a\u000206H\u0016J\u0010\u0010W\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020XH\u0016J\u0010\u0010Y\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020ZH\u0016J\u0010\u0010[\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\\H\u0016J\u0010\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020_H\u0016J\u0010\u0010`\u001a\u00020\u001d2\u0006\u0010a\u001a\u00020bH\u0016J\u0010\u0010c\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020dH\u0016J\u0010\u0010e\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020hH\u0016J\u0010\u0010i\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020jH\u0016J\u0010\u0010k\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020\u0015H\u0016J\u0010\u0010l\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0013H\u0016J\u0010\u0010m\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020nH\u0016J\u0010\u0010o\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020pH\u0016J\u0010\u0010q\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020rH\u0016J\u0010\u0010s\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020vH\u0016J\u0010\u0010w\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020xH\u0016J\u0010\u0010y\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020zH\u0016J\u0010\u0010{\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020|H\u0016J\u0010\u0010}\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020~H\u0016J\u0011\u0010\u007f\u001a\u00020\u001d2\u0007\u0010^\u001a\u00030\u0080\u0001H\u0016J\u0012\u0010\u0081\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030\u0082\u0001H\u0016J\u0012\u0010\u0083\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030\u0084\u0001H\u0016J\u0012\u0010\u0085\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u0086\u0001H\u0016J\u0012\u0010\u0087\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u0088\u0001H\u0016J\u0012\u0010\u0089\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u008a\u0001H\u0016J\u0012\u0010\u008b\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u008c\u0001H\u0016J\u0012\u0010\u008d\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030\u008e\u0001H\u0016J\u0013\u0010\u008f\u0001\u001a\u00020\u001d2\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J\u0012\u0010\u0092\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u0093\u0001H\u0016J\u0012\u0010\u0094\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u0095\u0001H\u0016J\u0013\u0010\u0096\u0001\u001a\u00020\u001d2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0016J\u0012\u0010\u0099\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030\u009a\u0001H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030\u009c\u0001H\u0016J\u0012\u0010\u009d\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030\u009e\u0001H\u0016J\u0012\u0010\u009f\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030 \u0001H\u0016J\u0012\u0010¡\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030¢\u0001H\u0016J\u0012\u0010£\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030¤\u0001H\u0016J\u0012\u0010¥\u0001\u001a\u00020\u001d2\u0007\u0010L\u001a\u00030¦\u0001H\u0016J\u0012\u0010§\u0001\u001a\u00020\u001d2\u0007\u0010:\u001a\u00030¨\u0001H\u0016J\u0012\u0010©\u0001\u001a\u00020\u001d2\u0007\u0010^\u001a\u00030ª\u0001H\u0016J%\u0010«\u0001\u001a\u0003H¬\u0001\"\u0005\b\u0000\u0010¬\u00012\u000e\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u0003H¬\u00010\u001f¢\u0006\u0003\u0010®\u0001J\u001a\u0010¯\u0001\u001a\u0005\u0018\u00010\u0084\u0001*\u00020M2\b\u0010°\u0001\u001a\u00030¢\u0001H\u0002J\u0018\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060'*\u0007\u0012\u0002\b\u00030²\u0001H\u0002J\u001e\u0010³\u0001\u001a\u00020\b*\u00030´\u00012\u000e\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010'H\u0002J\u0017\u0010³\u0001\u001a\u00020\b*\u00030´\u00012\u0007\u0010·\u0001\u001a\u00020\u0015H\u0002J\f\u0010-\u001a\u00020\u001d*\u00020bH\u0002J\u0019\u0010¸\u0001\u001a\u00020\u001d*\u00030¹\u00012\t\b\u0002\u0010º\u0001\u001a\u00020\bH\u0002J#\u0010»\u0001\u001a\u00020\u001d*\u00020\u00132\t\b\u0002\u0010¼\u0001\u001a\u00020\b2\t\b\u0002\u0010½\u0001\u001a\u00020\bH\u0002J\u000b\u0010¾\u0001\u001a\u00020\u001d*\u00020\u0015J\u000b\u0010¿\u0001\u001a\u00020\u001d*\u00020MJ\u000b\u0010À\u0001\u001a\u00020\u001d*\u00020\u0015J\u001f\u0010Á\u0001\u001a\u00020\u001d*\u0007\u0012\u0002\b\u00030²\u00012\u000b\b\u0002\u0010Â\u0001\u001a\u0004\u0018\u00010\u0006H\u0002J\u001e\u0010Ã\u0001\u001a\u00020\u001d*\b\u0012\u0004\u0012\u00020b0'2\t\b\u0002\u0010Ä\u0001\u001a\u00020\u0006H\u0002J\u0018\u0010Å\u0001\u001a\u00020\u001d*\u00020\u00152\t\b\u0002\u0010Æ\u0001\u001a\u00020\bH\u0002J\u0018\u00104\u001a\u00020\u001d*\u00060#j\u0002`$2\u0006\u00105\u001a\u000206H\u0002J\u001c\u0010Ç\u0001\u001a\u00020\u001d*\u00060#j\u0002`$2\t\u0010È\u0001\u001a\u0004\u0018\u00010bH\u0002J\u001b\u0010É\u0001\u001a\u00020\u001d*\u00030Ê\u00012\u000b\u0010Ë\u0001\u001a\u00060#j\u0002`$H\u0002J\u001b\u0010Ì\u0001\u001a\u00020\u001d*\u00030Ê\u00012\u000b\u0010Ë\u0001\u001a\u00060#j\u0002`$H\u0002J\r\u0010Í\u0001\u001a\u00020\u0006*\u000202H\u0002J\u000e\u0010Î\u0001\u001a\u00020\u0006*\u00030Ï\u0001H\u0002J\u000e\u0010Ð\u0001\u001a\u00020\u0006*\u00030Ñ\u0001H\u0002J\u000e\u0010Ò\u0001\u001a\u00020\u0006*\u00030Ó\u0001H\u0002J\r\u0010Ô\u0001\u001a\u00020\u0006*\u000202H\u0002J#\u0010Õ\u0001\u001a\u00020\u001d*\u00020\u00152\u0013\u0010\u00ad\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0\"H\u0082\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\u00020\b*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0018\u0010\u0017\u001a\u00020\b*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u00020\u0006*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006Ö\u0001"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/IrSourcePrinterVisitor;", "Lorg/jetbrains/kotlin/ir/visitors/IrElementVisitorVoid;", "out", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "indentUnit", "", "useFir", "", "(Ljava/lang/Appendable;Ljava/lang/String;Z)V", "currentScope", "Landroidx/compose/compiler/plugins/kotlin/lower/Scope;", "isInNotCall", "printIntsAsBinary", "printer", "Lorg/jetbrains/kotlin/utils/Printer;", "returnTargetToCall", "", "Lorg/jetbrains/kotlin/ir/symbols/IrReturnTargetSymbol;", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionAccessExpression;", "isDelegatedPropertySetter", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)Z", "isLambda", "normalizedName", "Lorg/jetbrains/kotlin/ir/declarations/IrValueDeclaration;", "getNormalizedName", "(Lorg/jetbrains/kotlin/ir/declarations/IrValueDeclaration;)Ljava/lang/String;", "bracedBlock", "", TtmlNode.TAG_BODY, "Lkotlin/Function0;", "buildTrimEnd", "fn", "Lkotlin/Function1;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Lkotlin/ExtensionFunctionType;", "getPlaceholderParameterNames", "", "expectedCount", "", "indented", "intAsBinaryString", "value", "print", "obj", "", "printType", "type", "Lorg/jetbrains/kotlin/ir/types/IrType;", "println", "renderAsAnnotation", "irAnnotation", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "renderTypeAnnotations", "annotations", "visitBlock", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrBlock;", "visitBlockBody", "Lorg/jetbrains/kotlin/ir/expressions/IrBlockBody;", "visitBranch", Constants.AMP_PLAN_BRANCH, "Lorg/jetbrains/kotlin/ir/expressions/IrBranch;", "visitBreak", "jump", "Lorg/jetbrains/kotlin/ir/expressions/IrBreak;", "visitBreakContinue", "Lorg/jetbrains/kotlin/ir/expressions/IrBreakContinue;", "visitCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "visitCatch", "aCatch", "Lorg/jetbrains/kotlin/ir/expressions/IrCatch;", "visitClass", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "visitClassReference", "Lorg/jetbrains/kotlin/ir/expressions/IrClassReference;", "visitComposite", "Lorg/jetbrains/kotlin/ir/expressions/IrComposite;", "visitConst", "Lorg/jetbrains/kotlin/ir/expressions/IrConst;", "visitConstructor", "Lorg/jetbrains/kotlin/ir/declarations/IrConstructor;", "visitConstructorCall", "visitContainerExpression", "Lorg/jetbrains/kotlin/ir/expressions/IrContainerExpression;", "visitContinue", "Lorg/jetbrains/kotlin/ir/expressions/IrContinue;", "visitDelegatingConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrDelegatingConstructorCall;", "visitDoWhileLoop", "loop", "Lorg/jetbrains/kotlin/ir/expressions/IrDoWhileLoop;", "visitElement", "element", "Lorg/jetbrains/kotlin/ir/IrElement;", "visitElseBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrElseBranch;", "visitExpressionBody", "Lorg/jetbrains/kotlin/ir/expressions/IrExpressionBody;", "visitField", "Lorg/jetbrains/kotlin/ir/declarations/IrField;", "visitFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "visitFunction", "visitFunctionAccess", "visitFunctionExpression", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionExpression;", "visitFunctionReference", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionReference;", "visitGetEnumValue", "Lorg/jetbrains/kotlin/ir/expressions/IrGetEnumValue;", "visitGetField", "Lorg/jetbrains/kotlin/ir/expressions/IrGetField;", "visitGetObjectValue", "Lorg/jetbrains/kotlin/ir/expressions/IrGetObjectValue;", "visitGetValue", "Lorg/jetbrains/kotlin/ir/expressions/IrGetValue;", "visitInstanceInitializerCall", "Lorg/jetbrains/kotlin/ir/expressions/IrInstanceInitializerCall;", "visitLocalDelegatedProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrLocalDelegatedProperty;", "visitLocalDelegatedPropertyReference", "Lorg/jetbrains/kotlin/ir/expressions/IrLocalDelegatedPropertyReference;", "visitLoop", "Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "visitModuleFragment", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "visitProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "visitPropertyReference", "Lorg/jetbrains/kotlin/ir/expressions/IrPropertyReference;", "visitReturn", "Lorg/jetbrains/kotlin/ir/expressions/IrReturn;", "visitSetField", "Lorg/jetbrains/kotlin/ir/expressions/IrSetField;", "visitSetValue", "Lorg/jetbrains/kotlin/ir/expressions/IrSetValue;", "visitSimpleFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "visitSpreadElement", "spread", "Lorg/jetbrains/kotlin/ir/expressions/IrSpreadElement;", "visitStringConcatenation", "Lorg/jetbrains/kotlin/ir/expressions/IrStringConcatenation;", "visitThrow", "Lorg/jetbrains/kotlin/ir/expressions/IrThrow;", "visitTry", "aTry", "Lorg/jetbrains/kotlin/ir/expressions/IrTry;", "visitTypeAlias", "Lorg/jetbrains/kotlin/ir/declarations/IrTypeAlias;", "visitTypeOperator", "Lorg/jetbrains/kotlin/ir/expressions/IrTypeOperatorCall;", "visitTypeParameter", "Lorg/jetbrains/kotlin/ir/declarations/IrTypeParameter;", "visitValueAccess", "Lorg/jetbrains/kotlin/ir/expressions/IrValueAccessExpression;", "visitValueParameter", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "visitVararg", "Lorg/jetbrains/kotlin/ir/expressions/IrVararg;", "visitVariable", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "visitWhen", "Lorg/jetbrains/kotlin/ir/expressions/IrWhen;", "visitWhileLoop", "Lorg/jetbrains/kotlin/ir/expressions/IrWhileLoop;", "withIntsAsBinaryLiterals", ExifInterface.GPS_DIRECTION_TRUE, "block", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "correspondingProperty", "param", "getValueParameterNamesForDebug", "Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;", "isLastStatementIn", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "statements", "Lorg/jetbrains/kotlin/ir/IrStatement;", SentryStackFrame.JsonKeys.FUNCTION, "printAnnotations", "Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;", "onePerLine", "printArgumentList", "forceParameterNames", "forceSingleLine", "printAsLambda", "printAsObject", "printBody", "printExplicitReceiver", "suffix", "printJoin", "separator", "printPropertyAccessor", "isSetter", "renderAsAnnotationArgument", "irElement", "renderDeclarationFqn", "Lorg/jetbrains/kotlin/ir/declarations/IrDeclaration;", "sb", "renderDeclarationParentFqn", "renderSrc", "renderTypeAbbreviation", "Lorg/jetbrains/kotlin/ir/types/IrTypeAbbreviation;", "renderTypeAliasFqn", "Lorg/jetbrains/kotlin/ir/symbols/IrTypeAliasSymbol;", "renderTypeArgument", "Lorg/jetbrains/kotlin/ir/types/IrTypeArgument;", "renderTypeInner", "scoped", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class IrSourcePrinterVisitor implements IrElementVisitorVoid {
    private Scope currentScope;
    private boolean isInNotCall;
    private boolean printIntsAsBinary;
    private final Printer printer;
    private final Map<IrReturnTargetSymbol, IrFunctionAccessExpression> returnTargetToCall;
    private final boolean useFir;

    /* compiled from: IrSourcePrinter.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrTypeOperator.values().length];
            try {
                iArr[IrTypeOperator.IMPLICIT_COERCION_TO_UNIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IrTypeOperator.NOT_INSTANCEOF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IrTypeOperator.CAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IrTypeOperator.IMPLICIT_CAST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IrTypeOperator.SAFE_CAST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IrTypeOperator.SAM_CONVERSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IrTypeOperator.IMPLICIT_NOTNULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IrTypeOperator.INSTANCEOF.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IrSourcePrinterVisitor(Appendable appendable, String str, boolean z) {
        this.useFir = z;
        this.printer = new Printer(appendable, str);
        this.currentScope = new Scope(null, null, 3, null);
        this.returnTargetToCall = new LinkedHashMap();
    }

    public /* synthetic */ IrSourcePrinterVisitor(Appendable appendable, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appendable, (i & 2) != 0 ? "  " : str, (i & 4) != 0 ? false : z);
    }

    public /* bridge */ /* synthetic */ Object visitAnonymousInitializer(IrAnonymousInitializer irAnonymousInitializer, Object obj) {
        visitAnonymousInitializer(irAnonymousInitializer, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitAnonymousInitializer(IrAnonymousInitializer irAnonymousInitializer) {
        IrElementVisitorVoid.DefaultImpls.visitAnonymousInitializer(this, irAnonymousInitializer);
    }

    public void visitAnonymousInitializer(IrAnonymousInitializer irAnonymousInitializer, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitAnonymousInitializer(this, irAnonymousInitializer, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBlock(IrBlock irBlock, Object obj) {
        visitBlock(irBlock, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBlock(IrBlock irBlock, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBlock(this, irBlock, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBlockBody(IrBlockBody irBlockBody, Object obj) {
        visitBlockBody(irBlockBody, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBlockBody(IrBlockBody irBlockBody, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBlockBody(this, irBlockBody, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBody(IrBody irBody, Object obj) {
        visitBody(irBody, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBody(IrBody irBody) {
        IrElementVisitorVoid.DefaultImpls.visitBody(this, irBody);
    }

    public void visitBody(IrBody irBody, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBody(this, irBody, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBranch(IrBranch irBranch, Object obj) {
        visitBranch(irBranch, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBranch(IrBranch irBranch, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBranch(this, irBranch, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBreak(IrBreak irBreak, Object obj) {
        visitBreak(irBreak, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBreak(IrBreak irBreak, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBreak(this, irBreak, r2);
    }

    public /* bridge */ /* synthetic */ Object visitBreakContinue(IrBreakContinue irBreakContinue, Object obj) {
        visitBreakContinue(irBreakContinue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitBreakContinue(IrBreakContinue irBreakContinue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitBreakContinue(this, irBreakContinue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitCall(IrCall irCall, Object obj) {
        visitCall(irCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitCall(IrCall irCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitCall(this, irCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitCallableReference(IrCallableReference irCallableReference, Object obj) {
        visitCallableReference((IrCallableReference<?>) irCallableReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitCallableReference(IrCallableReference<?> irCallableReference) {
        IrElementVisitorVoid.DefaultImpls.visitCallableReference(this, irCallableReference);
    }

    public void visitCallableReference(IrCallableReference<?> irCallableReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitCallableReference(this, irCallableReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitCatch(IrCatch irCatch, Object obj) {
        visitCatch(irCatch, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitCatch(IrCatch irCatch, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitCatch(this, irCatch, r2);
    }

    public /* bridge */ /* synthetic */ Object visitClass(IrClass irClass, Object obj) {
        visitClass(irClass, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitClass(IrClass irClass, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitClass(this, irClass, r2);
    }

    public /* bridge */ /* synthetic */ Object visitClassReference(IrClassReference irClassReference, Object obj) {
        visitClassReference(irClassReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitClassReference(IrClassReference irClassReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitClassReference(this, irClassReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitComposite(IrComposite irComposite, Object obj) {
        visitComposite(irComposite, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitComposite(IrComposite irComposite, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitComposite(this, irComposite, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConst(IrConst irConst, Object obj) {
        visitConst((IrConst<?>) irConst, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConst(IrConst<?> irConst, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConst(this, irConst, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstantArray(IrConstantArray irConstantArray, Object obj) {
        visitConstantArray(irConstantArray, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstantArray(IrConstantArray irConstantArray) {
        IrElementVisitorVoid.DefaultImpls.visitConstantArray(this, irConstantArray);
    }

    public void visitConstantArray(IrConstantArray irConstantArray, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstantArray(this, irConstantArray, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstantObject(IrConstantObject irConstantObject, Object obj) {
        visitConstantObject(irConstantObject, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstantObject(IrConstantObject irConstantObject) {
        IrElementVisitorVoid.DefaultImpls.visitConstantObject(this, irConstantObject);
    }

    public void visitConstantObject(IrConstantObject irConstantObject, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstantObject(this, irConstantObject, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstantPrimitive(IrConstantPrimitive irConstantPrimitive, Object obj) {
        visitConstantPrimitive(irConstantPrimitive, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstantPrimitive(IrConstantPrimitive irConstantPrimitive) {
        IrElementVisitorVoid.DefaultImpls.visitConstantPrimitive(this, irConstantPrimitive);
    }

    public void visitConstantPrimitive(IrConstantPrimitive irConstantPrimitive, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstantPrimitive(this, irConstantPrimitive, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstantValue(IrConstantValue irConstantValue, Object obj) {
        visitConstantValue(irConstantValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstantValue(IrConstantValue irConstantValue) {
        IrElementVisitorVoid.DefaultImpls.visitConstantValue(this, irConstantValue);
    }

    public void visitConstantValue(IrConstantValue irConstantValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstantValue(this, irConstantValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstructor(IrConstructor irConstructor, Object obj) {
        visitConstructor(irConstructor, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstructor(IrConstructor irConstructor, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstructor(this, irConstructor, r2);
    }

    public /* bridge */ /* synthetic */ Object visitConstructorCall(IrConstructorCall irConstructorCall, Object obj) {
        visitConstructorCall(irConstructorCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitConstructorCall(IrConstructorCall irConstructorCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitConstructorCall(this, irConstructorCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitContainerExpression(IrContainerExpression irContainerExpression, Object obj) {
        visitContainerExpression(irContainerExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitContainerExpression(IrContainerExpression irContainerExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitContainerExpression(this, irContainerExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitContinue(IrContinue irContinue, Object obj) {
        visitContinue(irContinue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitContinue(IrContinue irContinue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitContinue(this, irContinue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDeclaration(IrDeclarationBase irDeclarationBase, Object obj) {
        visitDeclaration(irDeclarationBase, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDeclaration(IrDeclarationBase irDeclarationBase) {
        IrElementVisitorVoid.DefaultImpls.visitDeclaration(this, irDeclarationBase);
    }

    public void visitDeclaration(IrDeclarationBase irDeclarationBase, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDeclaration(this, irDeclarationBase, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDeclarationReference(IrDeclarationReference irDeclarationReference, Object obj) {
        visitDeclarationReference(irDeclarationReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDeclarationReference(IrDeclarationReference irDeclarationReference) {
        IrElementVisitorVoid.DefaultImpls.visitDeclarationReference(this, irDeclarationReference);
    }

    public void visitDeclarationReference(IrDeclarationReference irDeclarationReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDeclarationReference(this, irDeclarationReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDelegatingConstructorCall(IrDelegatingConstructorCall irDelegatingConstructorCall, Object obj) {
        visitDelegatingConstructorCall(irDelegatingConstructorCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDelegatingConstructorCall(IrDelegatingConstructorCall irDelegatingConstructorCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDelegatingConstructorCall(this, irDelegatingConstructorCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDoWhileLoop(IrDoWhileLoop irDoWhileLoop, Object obj) {
        visitDoWhileLoop(irDoWhileLoop, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDoWhileLoop(IrDoWhileLoop irDoWhileLoop, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDoWhileLoop(this, irDoWhileLoop, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDynamicExpression(IrDynamicExpression irDynamicExpression, Object obj) {
        visitDynamicExpression(irDynamicExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDynamicExpression(IrDynamicExpression irDynamicExpression) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicExpression(this, irDynamicExpression);
    }

    public void visitDynamicExpression(IrDynamicExpression irDynamicExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicExpression(this, irDynamicExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDynamicMemberExpression(IrDynamicMemberExpression irDynamicMemberExpression, Object obj) {
        visitDynamicMemberExpression(irDynamicMemberExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDynamicMemberExpression(IrDynamicMemberExpression irDynamicMemberExpression) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicMemberExpression(this, irDynamicMemberExpression);
    }

    public void visitDynamicMemberExpression(IrDynamicMemberExpression irDynamicMemberExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicMemberExpression(this, irDynamicMemberExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitDynamicOperatorExpression(IrDynamicOperatorExpression irDynamicOperatorExpression, Object obj) {
        visitDynamicOperatorExpression(irDynamicOperatorExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitDynamicOperatorExpression(IrDynamicOperatorExpression irDynamicOperatorExpression) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicOperatorExpression(this, irDynamicOperatorExpression);
    }

    public void visitDynamicOperatorExpression(IrDynamicOperatorExpression irDynamicOperatorExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitDynamicOperatorExpression(this, irDynamicOperatorExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitElement(IrElement irElement, Object obj) {
        visitElement(irElement, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitElement(IrElement irElement, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitElement(this, irElement, r2);
    }

    public /* bridge */ /* synthetic */ Object visitElseBranch(IrElseBranch irElseBranch, Object obj) {
        visitElseBranch(irElseBranch, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitElseBranch(IrElseBranch irElseBranch, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitElseBranch(this, irElseBranch, r2);
    }

    public /* bridge */ /* synthetic */ Object visitEnumConstructorCall(IrEnumConstructorCall irEnumConstructorCall, Object obj) {
        visitEnumConstructorCall(irEnumConstructorCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitEnumConstructorCall(IrEnumConstructorCall irEnumConstructorCall) {
        IrElementVisitorVoid.DefaultImpls.visitEnumConstructorCall(this, irEnumConstructorCall);
    }

    public void visitEnumConstructorCall(IrEnumConstructorCall irEnumConstructorCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitEnumConstructorCall(this, irEnumConstructorCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitEnumEntry(IrEnumEntry irEnumEntry, Object obj) {
        visitEnumEntry(irEnumEntry, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitEnumEntry(IrEnumEntry irEnumEntry) {
        IrElementVisitorVoid.DefaultImpls.visitEnumEntry(this, irEnumEntry);
    }

    public void visitEnumEntry(IrEnumEntry irEnumEntry, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitEnumEntry(this, irEnumEntry, r2);
    }

    public /* bridge */ /* synthetic */ Object visitErrorCallExpression(IrErrorCallExpression irErrorCallExpression, Object obj) {
        visitErrorCallExpression(irErrorCallExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitErrorCallExpression(IrErrorCallExpression irErrorCallExpression) {
        IrElementVisitorVoid.DefaultImpls.visitErrorCallExpression(this, irErrorCallExpression);
    }

    public void visitErrorCallExpression(IrErrorCallExpression irErrorCallExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitErrorCallExpression(this, irErrorCallExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitErrorDeclaration(IrErrorDeclaration irErrorDeclaration, Object obj) {
        visitErrorDeclaration(irErrorDeclaration, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitErrorDeclaration(IrErrorDeclaration irErrorDeclaration) {
        IrElementVisitorVoid.DefaultImpls.visitErrorDeclaration(this, irErrorDeclaration);
    }

    public void visitErrorDeclaration(IrErrorDeclaration irErrorDeclaration, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitErrorDeclaration(this, irErrorDeclaration, r2);
    }

    public /* bridge */ /* synthetic */ Object visitErrorExpression(IrErrorExpression irErrorExpression, Object obj) {
        visitErrorExpression(irErrorExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitErrorExpression(IrErrorExpression irErrorExpression) {
        IrElementVisitorVoid.DefaultImpls.visitErrorExpression(this, irErrorExpression);
    }

    public void visitErrorExpression(IrErrorExpression irErrorExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitErrorExpression(this, irErrorExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitExpression(IrExpression irExpression, Object obj) {
        visitExpression(irExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitExpression(IrExpression irExpression) {
        IrElementVisitorVoid.DefaultImpls.visitExpression(this, irExpression);
    }

    public void visitExpression(IrExpression irExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitExpression(this, irExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitExpressionBody(IrExpressionBody irExpressionBody, Object obj) {
        visitExpressionBody(irExpressionBody, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitExpressionBody(IrExpressionBody irExpressionBody, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitExpressionBody(this, irExpressionBody, r2);
    }

    public /* bridge */ /* synthetic */ Object visitExternalPackageFragment(IrExternalPackageFragment irExternalPackageFragment, Object obj) {
        visitExternalPackageFragment(irExternalPackageFragment, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitExternalPackageFragment(IrExternalPackageFragment irExternalPackageFragment) {
        IrElementVisitorVoid.DefaultImpls.visitExternalPackageFragment(this, irExternalPackageFragment);
    }

    public void visitExternalPackageFragment(IrExternalPackageFragment irExternalPackageFragment, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitExternalPackageFragment(this, irExternalPackageFragment, r2);
    }

    public /* bridge */ /* synthetic */ Object visitField(IrField irField, Object obj) {
        visitField(irField, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitField(IrField irField, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitField(this, irField, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFieldAccess(IrFieldAccessExpression irFieldAccessExpression, Object obj) {
        visitFieldAccess(irFieldAccessExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFieldAccess(IrFieldAccessExpression irFieldAccessExpression) {
        IrElementVisitorVoid.DefaultImpls.visitFieldAccess(this, irFieldAccessExpression);
    }

    public void visitFieldAccess(IrFieldAccessExpression irFieldAccessExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFieldAccess(this, irFieldAccessExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFile(IrFile irFile, Object obj) {
        visitFile(irFile, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFile(IrFile irFile, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFile(this, irFile, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFunction(IrFunction irFunction, Object obj) {
        visitFunction(irFunction, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFunction(IrFunction irFunction, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFunction(this, irFunction, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFunctionAccess(IrFunctionAccessExpression irFunctionAccessExpression, Object obj) {
        visitFunctionAccess(irFunctionAccessExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFunctionAccess(IrFunctionAccessExpression irFunctionAccessExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFunctionAccess(this, irFunctionAccessExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFunctionExpression(IrFunctionExpression irFunctionExpression, Object obj) {
        visitFunctionExpression(irFunctionExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFunctionExpression(IrFunctionExpression irFunctionExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFunctionExpression(this, irFunctionExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitFunctionReference(IrFunctionReference irFunctionReference, Object obj) {
        visitFunctionReference(irFunctionReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitFunctionReference(IrFunctionReference irFunctionReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitFunctionReference(this, irFunctionReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitGetClass(IrGetClass irGetClass, Object obj) {
        visitGetClass(irGetClass, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitGetClass(IrGetClass irGetClass) {
        IrElementVisitorVoid.DefaultImpls.visitGetClass(this, irGetClass);
    }

    public void visitGetClass(IrGetClass irGetClass, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitGetClass(this, irGetClass, r2);
    }

    public /* bridge */ /* synthetic */ Object visitGetEnumValue(IrGetEnumValue irGetEnumValue, Object obj) {
        visitGetEnumValue(irGetEnumValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitGetEnumValue(IrGetEnumValue irGetEnumValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitGetEnumValue(this, irGetEnumValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitGetField(IrGetField irGetField, Object obj) {
        visitGetField(irGetField, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitGetField(IrGetField irGetField, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitGetField(this, irGetField, r2);
    }

    public /* bridge */ /* synthetic */ Object visitGetObjectValue(IrGetObjectValue irGetObjectValue, Object obj) {
        visitGetObjectValue(irGetObjectValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitGetObjectValue(IrGetObjectValue irGetObjectValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitGetObjectValue(this, irGetObjectValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitGetValue(IrGetValue irGetValue, Object obj) {
        visitGetValue(irGetValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitGetValue(IrGetValue irGetValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitGetValue(this, irGetValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitInstanceInitializerCall(IrInstanceInitializerCall irInstanceInitializerCall, Object obj) {
        visitInstanceInitializerCall(irInstanceInitializerCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitInstanceInitializerCall(IrInstanceInitializerCall irInstanceInitializerCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitInstanceInitializerCall(this, irInstanceInitializerCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty, Object obj) {
        visitLocalDelegatedProperty(irLocalDelegatedProperty, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitLocalDelegatedProperty(this, irLocalDelegatedProperty, r2);
    }

    public /* bridge */ /* synthetic */ Object visitLocalDelegatedPropertyReference(IrLocalDelegatedPropertyReference irLocalDelegatedPropertyReference, Object obj) {
        visitLocalDelegatedPropertyReference(irLocalDelegatedPropertyReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitLocalDelegatedPropertyReference(IrLocalDelegatedPropertyReference irLocalDelegatedPropertyReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitLocalDelegatedPropertyReference(this, irLocalDelegatedPropertyReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitLoop(IrLoop irLoop, Object obj) {
        visitLoop(irLoop, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitLoop(IrLoop irLoop, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitLoop(this, irLoop, r2);
    }

    public /* bridge */ /* synthetic */ Object visitMemberAccess(IrMemberAccessExpression irMemberAccessExpression, Object obj) {
        visitMemberAccess((IrMemberAccessExpression<?>) irMemberAccessExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitMemberAccess(IrMemberAccessExpression<?> irMemberAccessExpression) {
        IrElementVisitorVoid.DefaultImpls.visitMemberAccess(this, irMemberAccessExpression);
    }

    public void visitMemberAccess(IrMemberAccessExpression<?> irMemberAccessExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitMemberAccess(this, irMemberAccessExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitModuleFragment(IrModuleFragment irModuleFragment, Object obj) {
        visitModuleFragment(irModuleFragment, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitModuleFragment(IrModuleFragment irModuleFragment, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitModuleFragment(this, irModuleFragment, r2);
    }

    public /* bridge */ /* synthetic */ Object visitPackageFragment(IrPackageFragment irPackageFragment, Object obj) {
        visitPackageFragment(irPackageFragment, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitPackageFragment(IrPackageFragment irPackageFragment) {
        IrElementVisitorVoid.DefaultImpls.visitPackageFragment(this, irPackageFragment);
    }

    public void visitPackageFragment(IrPackageFragment irPackageFragment, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitPackageFragment(this, irPackageFragment, r2);
    }

    public /* bridge */ /* synthetic */ Object visitProperty(IrProperty irProperty, Object obj) {
        visitProperty(irProperty, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitProperty(IrProperty irProperty, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitProperty(this, irProperty, r2);
    }

    public /* bridge */ /* synthetic */ Object visitPropertyReference(IrPropertyReference irPropertyReference, Object obj) {
        visitPropertyReference(irPropertyReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitPropertyReference(IrPropertyReference irPropertyReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitPropertyReference(this, irPropertyReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitRawFunctionReference(IrRawFunctionReference irRawFunctionReference, Object obj) {
        visitRawFunctionReference(irRawFunctionReference, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitRawFunctionReference(IrRawFunctionReference irRawFunctionReference) {
        IrElementVisitorVoid.DefaultImpls.visitRawFunctionReference(this, irRawFunctionReference);
    }

    public void visitRawFunctionReference(IrRawFunctionReference irRawFunctionReference, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitRawFunctionReference(this, irRawFunctionReference, r2);
    }

    public /* bridge */ /* synthetic */ Object visitReturn(IrReturn irReturn, Object obj) {
        visitReturn(irReturn, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitReturn(IrReturn irReturn, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitReturn(this, irReturn, r2);
    }

    public /* bridge */ /* synthetic */ Object visitScript(IrScript irScript, Object obj) {
        visitScript(irScript, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitScript(IrScript irScript) {
        IrElementVisitorVoid.DefaultImpls.visitScript(this, irScript);
    }

    public void visitScript(IrScript irScript, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitScript(this, irScript, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSetField(IrSetField irSetField, Object obj) {
        visitSetField(irSetField, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSetField(IrSetField irSetField, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSetField(this, irSetField, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSetValue(IrSetValue irSetValue, Object obj) {
        visitSetValue(irSetValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSetValue(IrSetValue irSetValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSetValue(this, irSetValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSimpleFunction(IrSimpleFunction irSimpleFunction, Object obj) {
        visitSimpleFunction(irSimpleFunction, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSimpleFunction(IrSimpleFunction irSimpleFunction, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSimpleFunction(this, irSimpleFunction, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSingletonReference(IrGetSingletonValue irGetSingletonValue, Object obj) {
        visitSingletonReference(irGetSingletonValue, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSingletonReference(IrGetSingletonValue irGetSingletonValue) {
        IrElementVisitorVoid.DefaultImpls.visitSingletonReference(this, irGetSingletonValue);
    }

    public void visitSingletonReference(IrGetSingletonValue irGetSingletonValue, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSingletonReference(this, irGetSingletonValue, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSpreadElement(IrSpreadElement irSpreadElement, Object obj) {
        visitSpreadElement(irSpreadElement, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSpreadElement(IrSpreadElement irSpreadElement, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSpreadElement(this, irSpreadElement, r2);
    }

    public /* bridge */ /* synthetic */ Object visitStringConcatenation(IrStringConcatenation irStringConcatenation, Object obj) {
        visitStringConcatenation(irStringConcatenation, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitStringConcatenation(IrStringConcatenation irStringConcatenation, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitStringConcatenation(this, irStringConcatenation, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSuspendableExpression(IrSuspendableExpression irSuspendableExpression, Object obj) {
        visitSuspendableExpression(irSuspendableExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSuspendableExpression(IrSuspendableExpression irSuspendableExpression) {
        IrElementVisitorVoid.DefaultImpls.visitSuspendableExpression(this, irSuspendableExpression);
    }

    public void visitSuspendableExpression(IrSuspendableExpression irSuspendableExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSuspendableExpression(this, irSuspendableExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSuspensionPoint(IrSuspensionPoint irSuspensionPoint, Object obj) {
        visitSuspensionPoint(irSuspensionPoint, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSuspensionPoint(IrSuspensionPoint irSuspensionPoint) {
        IrElementVisitorVoid.DefaultImpls.visitSuspensionPoint(this, irSuspensionPoint);
    }

    public void visitSuspensionPoint(IrSuspensionPoint irSuspensionPoint, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSuspensionPoint(this, irSuspensionPoint, r2);
    }

    public /* bridge */ /* synthetic */ Object visitSyntheticBody(IrSyntheticBody irSyntheticBody, Object obj) {
        visitSyntheticBody(irSyntheticBody, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitSyntheticBody(IrSyntheticBody irSyntheticBody) {
        IrElementVisitorVoid.DefaultImpls.visitSyntheticBody(this, irSyntheticBody);
    }

    public void visitSyntheticBody(IrSyntheticBody irSyntheticBody, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitSyntheticBody(this, irSyntheticBody, r2);
    }

    public /* bridge */ /* synthetic */ Object visitThrow(IrThrow irThrow, Object obj) {
        visitThrow(irThrow, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitThrow(IrThrow irThrow, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitThrow(this, irThrow, r2);
    }

    public /* bridge */ /* synthetic */ Object visitTry(IrTry irTry, Object obj) {
        visitTry(irTry, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitTry(IrTry irTry, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitTry(this, irTry, r2);
    }

    public /* bridge */ /* synthetic */ Object visitTypeAlias(IrTypeAlias irTypeAlias, Object obj) {
        visitTypeAlias(irTypeAlias, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitTypeAlias(IrTypeAlias irTypeAlias, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitTypeAlias(this, irTypeAlias, r2);
    }

    public /* bridge */ /* synthetic */ Object visitTypeOperator(IrTypeOperatorCall irTypeOperatorCall, Object obj) {
        visitTypeOperator(irTypeOperatorCall, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitTypeOperator(IrTypeOperatorCall irTypeOperatorCall, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitTypeOperator(this, irTypeOperatorCall, r2);
    }

    public /* bridge */ /* synthetic */ Object visitTypeParameter(IrTypeParameter irTypeParameter, Object obj) {
        visitTypeParameter(irTypeParameter, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitTypeParameter(IrTypeParameter irTypeParameter, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitTypeParameter(this, irTypeParameter, r2);
    }

    public /* bridge */ /* synthetic */ Object visitValueAccess(IrValueAccessExpression irValueAccessExpression, Object obj) {
        visitValueAccess(irValueAccessExpression, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitValueAccess(IrValueAccessExpression irValueAccessExpression, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitValueAccess(this, irValueAccessExpression, r2);
    }

    public /* bridge */ /* synthetic */ Object visitValueParameter(IrValueParameter irValueParameter, Object obj) {
        visitValueParameter(irValueParameter, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitValueParameter(IrValueParameter irValueParameter, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitValueParameter(this, irValueParameter, r2);
    }

    public /* bridge */ /* synthetic */ Object visitVararg(IrVararg irVararg, Object obj) {
        visitVararg(irVararg, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitVararg(IrVararg irVararg, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitVararg(this, irVararg, r2);
    }

    public /* bridge */ /* synthetic */ Object visitVariable(IrVariable irVariable, Object obj) {
        visitVariable(irVariable, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitVariable(IrVariable irVariable, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitVariable(this, irVariable, r2);
    }

    public /* bridge */ /* synthetic */ Object visitWhen(IrWhen irWhen, Object obj) {
        visitWhen(irWhen, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitWhen(IrWhen irWhen, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitWhen(this, irWhen, r2);
    }

    public /* bridge */ /* synthetic */ Object visitWhileLoop(IrWhileLoop irWhileLoop, Object obj) {
        visitWhileLoop(irWhileLoop, (Void) obj);
        return Unit.INSTANCE;
    }

    public void visitWhileLoop(IrWhileLoop irWhileLoop, Void r2) {
        IrElementVisitorVoid.DefaultImpls.visitWhileLoop(this, irWhileLoop, r2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void print(IrElement irElement) {
        irElement.accept((IrElementVisitor) this, (Object) null);
    }

    private final Printer print(Object obj) {
        return this.printer.print(new Object[]{obj});
    }

    private final Printer println(Object obj) {
        return this.printer.println(new Object[]{obj});
    }

    private final Printer println() {
        return this.printer.println(new Object[0]);
    }

    public final String printType(IrType irType) {
        return renderSrc(irType);
    }

    private final void scoped(IrFunction irFunction, Function1<? super IrFunction, Unit> function1) {
        Scope scope = this.currentScope;
        this.currentScope = new Scope(irFunction, new HashSet(irFunction.getValueParameters()));
        function1.invoke(irFunction);
        this.currentScope = scope;
    }

    private final void indented(Function0<Unit> function0) {
        this.printer.pushIndent();
        function0.invoke();
        this.printer.popIndent();
    }

    private final void bracedBlock(Function0<Unit> function0) {
        println("{");
        this.printer.pushIndent();
        function0.invoke();
        this.printer.popIndent();
        println();
        println("}");
    }

    static /* synthetic */ void printJoin$default(IrSourcePrinterVisitor irSourcePrinterVisitor, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        irSourcePrinterVisitor.printJoin(list, str);
    }

    private final void printJoin(List<? extends IrElement> list, String str) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            print((IrElement) obj);
            if (i < list.size() - 1) {
                print(str);
            }
            i = i2;
        }
    }

    public void visitModuleFragment(IrModuleFragment irModuleFragment) {
        printJoin$default(this, irModuleFragment.getFiles(), null, 1, null);
    }

    public void visitFile(IrFile irFile) {
        try {
            printJoin(irFile.getDeclarations(), "\n");
        } catch (ProcessCanceledException e) {
            throw e;
        } catch (Exception e2) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e2);
        }
    }

    public void visitValueParameter(IrValueParameter irValueParameter) {
        if (irValueParameter.isCrossinline()) {
            print("crossinline ");
        }
        if (irValueParameter.isNoinline()) {
            print("noinline ");
        }
        printAnnotations$default(this, (IrAnnotationContainer) irValueParameter, false, 1, null);
        print(getNormalizedName((IrValueDeclaration) irValueParameter));
        print(": ");
        print(renderSrc(irValueParameter.getType()));
        IrExpressionBody defaultValue = irValueParameter.getDefaultValue();
        if (defaultValue != null) {
            print(" = ");
            print((IrElement) defaultValue);
        }
    }

    public void visitSimpleFunction(IrSimpleFunction irSimpleFunction) {
        if (Intrinsics.areEqual(irSimpleFunction.getOrigin(), IrDeclarationOrigin.FAKE_OVERRIDE.INSTANCE)) {
            return;
        }
        IrFunction irFunction = (IrFunction) irSimpleFunction;
        Scope scope = this.currentScope;
        this.currentScope = new Scope(irFunction, new HashSet(irFunction.getValueParameters()));
        printAnnotations((IrAnnotationContainer) irSimpleFunction, true);
        if (!irSimpleFunction.getOverriddenSymbols().isEmpty()) {
            print("override ");
        } else {
            if (!Intrinsics.areEqual(irSimpleFunction.getVisibility(), DescriptorVisibilities.PUBLIC) && !Intrinsics.areEqual(irSimpleFunction.getVisibility(), DescriptorVisibilities.LOCAL)) {
                String lowerCase = irSimpleFunction.getVisibility().toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                print(lowerCase);
                print(" ");
            }
            if (irSimpleFunction.getModality() != Modality.FINAL) {
                String lowerCase2 = irSimpleFunction.getModality().toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                print(lowerCase2);
                print(" ");
            }
        }
        if (irSimpleFunction.isSuspend()) {
            print("suspend ");
        }
        print("fun ");
        if (!irSimpleFunction.getTypeParameters().isEmpty()) {
            print("<");
            printJoin(irSimpleFunction.getTypeParameters(), ", ");
            print("> ");
        }
        IrValueParameter extensionReceiverParameter = irSimpleFunction.getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            print(renderSrc(extensionReceiverParameter.getType()));
            print(".");
        }
        print(irSimpleFunction.getName());
        print("(");
        printJoin(irSimpleFunction.getValueParameters(), ", ");
        print(")");
        if (!IrTypePredicatesKt.isUnit(irSimpleFunction.getReturnType())) {
            print(": ");
            print(renderSrc(irSimpleFunction.getReturnType()));
        }
        print(" ");
        printBody(irFunction);
        this.currentScope = scope;
    }

    public final void printBody(IrFunction irFunction) {
        IrBody body = irFunction.getBody();
        if (body == null) {
            return;
        }
        if (IrUtilsKt.getStatements(body).isEmpty()) {
            println("{ }");
            return;
        }
        println("{");
        this.printer.pushIndent();
        print((IrElement) body);
        this.printer.popIndent();
        println();
        println("}");
    }

    public void visitConstructor(IrConstructor irConstructor) {
        printAnnotations((IrAnnotationContainer) irConstructor, true);
        print("constructor");
        List<? extends IrElement> valueParameters = irConstructor.getValueParameters();
        if (true ^ valueParameters.isEmpty()) {
            print("(");
            printJoin(valueParameters, ", ");
            print(")");
        }
        printBody((IrFunction) irConstructor);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c8, code lost:
        if (r2.equals("next") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01fb, code lost:
        if (r2.equals("set") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x022a, code lost:
        if (r2.equals("get") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0281, code lost:
        if (r2.equals("ieee754equals") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0288, code lost:
        if (r2.equals("noWhenBranchMatchedException") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x028b, code lost:
        r20 = "noWhenBranchMatchedException";
        r21 = "ieee754equals";
        r3 = "equals";
        r18 = "invoke";
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0298, code lost:
        if (r2.equals("invoke") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02a6, code lost:
        r20 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0373, code lost:
        if (r7 == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0390, code lost:
        if (r2.equals("EQEQEQ") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x039a, code lost:
        if (r2.equals("getValue") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x03be, code lost:
        if (r2.equals("setValue") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x03c1, code lost:
        r1 = r24.getDispatchReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x03c5, code lost:
        if (r1 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03c7, code lost:
        r1 = r24.getExtensionReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x03cb, code lost:
        if (r1 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x03cd, code lost:
        print(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x03d2, code lost:
        print(".");
        print(r0);
        printArgumentList$default(r23, (org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression) r3, false, false, 3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x03f1, code lost:
        if (r2.equals("iterator") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03fe, code lost:
        if (r2.equals("unaryPlus") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x040b, code lost:
        if (r2.equals("hasNext") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0418, code lost:
        if (r2.equals("unaryMinus") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0425, code lost:
        if (r2.equals("greaterOrEqual") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0432, code lost:
        if (r2.equals("greater") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x043c, code lost:
        if (r2.equals("next") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0446, code lost:
        if (r2.equals("less") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0450, code lost:
        if (r2.equals("EQEQ") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0499, code lost:
        if (r2.equals("not") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x049d, code lost:
        print(r0);
        r0 = r24.getDispatchReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x04a4, code lost:
        if (r0 != null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x04a6, code lost:
        r0 = r24.getExtensionReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x04aa, code lost:
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x04ac, code lost:
        print(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x04b9, code lost:
        if (r2.equals("inc") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x04f9, code lost:
        if (r2.equals("dec") == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x04fd, code lost:
        r1 = r24.getDispatchReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0501, code lost:
        if (r1 != null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0503, code lost:
        r1 = r24.getExtensionReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0507, code lost:
        if (r1 == null) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0509, code lost:
        print(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x050e, code lost:
        print(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x051b, code lost:
        if (r2.equals(r21) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0526, code lost:
        if (r2.equals(r20) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0529, code lost:
        r1 = r24.getDispatchReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x052d, code lost:
        if (r1 != null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x052f, code lost:
        r1 = r24.getExtensionReceiver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0533, code lost:
        if (r1 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0535, code lost:
        print(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x053a, code lost:
        print(r11);
        print(r0);
        print("()");
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0577, code lost:
        if (r2.equals(r19) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x057d, code lost:
        r1 = r3.getValueArgument(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0582, code lost:
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0584, code lost:
        print(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0589, code lost:
        print(" " + r0 + " ");
        r0 = r3.getValueArgument(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x05a2, code lost:
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x05a4, code lost:
        print(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010a, code lost:
        if (r2.equals("getValue") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0132, code lost:
        if (r2.equals("setValue") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
        if (r2.equals("iterator") == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0157, code lost:
        if (r2.equals("hasNext") == false) goto L223;
     */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void visitCall(org.jetbrains.kotlin.ir.expressions.IrCall r24) {
        /*
            Method dump skipped, instructions count: 2004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor.visitCall(org.jetbrains.kotlin.ir.expressions.IrCall):void");
    }

    static /* synthetic */ void printAnnotations$default(IrSourcePrinterVisitor irSourcePrinterVisitor, IrAnnotationContainer irAnnotationContainer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        irSourcePrinterVisitor.printAnnotations(irAnnotationContainer, z);
    }

    private final void printAnnotations(IrAnnotationContainer irAnnotationContainer, boolean z) {
        if (!irAnnotationContainer.getAnnotations().isEmpty()) {
            printJoin(irAnnotationContainer.getAnnotations(), z ? "\n" : " ");
            if (z) {
                println();
            } else {
                print(" ");
            }
        }
    }

    static /* synthetic */ void printExplicitReceiver$default(IrSourcePrinterVisitor irSourcePrinterVisitor, IrMemberAccessExpression irMemberAccessExpression, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        irSourcePrinterVisitor.printExplicitReceiver(irMemberAccessExpression, str);
    }

    private final void printExplicitReceiver(IrMemberAccessExpression<?> irMemberAccessExpression, String str) {
        IrGetValue dispatchReceiver = irMemberAccessExpression.getDispatchReceiver();
        IrGetValue extensionReceiver = irMemberAccessExpression.getExtensionReceiver();
        boolean z = true;
        boolean z2 = (dispatchReceiver instanceof IrGetValue) && dispatchReceiver.getSymbol().getOwner().getName().isSpecial();
        if (!(extensionReceiver instanceof IrGetValue) || !extensionReceiver.getSymbol().getOwner().getName().isSpecial()) {
            z = false;
        }
        if (dispatchReceiver != null && !z2) {
            print((IrElement) dispatchReceiver);
            if (str != null) {
                print(str);
            }
        } else if (extensionReceiver == null || z) {
        } else {
            print((IrElement) extensionReceiver);
            if (str != null) {
                print(str);
            }
        }
    }

    static /* synthetic */ void printArgumentList$default(IrSourcePrinterVisitor irSourcePrinterVisitor, IrFunctionAccessExpression irFunctionAccessExpression, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        irSourcePrinterVisitor.printArgumentList(irFunctionAccessExpression, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r13.getOrigin(), org.jetbrains.kotlin.ir.expressions.IrStatementOrigin.ADAPTED_FUNCTION_REFERENCE.INSTANCE) == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void printArgumentList(org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor.printArgumentList(org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression, boolean, boolean):void");
    }

    public void visitFunctionExpression(IrFunctionExpression irFunctionExpression) {
        printAsLambda((IrFunction) irFunctionExpression.getFunction());
    }

    public void visitTypeOperator(IrTypeOperatorCall irTypeOperatorCall) {
        switch (WhenMappings.$EnumSwitchMapping$0[irTypeOperatorCall.getOperator().ordinal()]) {
            case 1:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            case 2:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            case 3:
            case 4:
            case 5:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            case 6:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            case 7:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            case 8:
                print((IrElement) irTypeOperatorCall.getArgument());
                return;
            default:
                IrTypeOperator operator = irTypeOperatorCall.getOperator();
                throw new IllegalStateException(("Unknown type operator: " + operator).toString());
        }
    }

    public void visitComposite(IrComposite irComposite) {
        printJoin(irComposite.getStatements(), "\n");
    }

    public void visitDoWhileLoop(IrDoWhileLoop irDoWhileLoop) {
        println("do {");
        this.printer.pushIndent();
        IrExpression body = irDoWhileLoop.getBody();
        if (body != null) {
            print((IrElement) body);
        }
        println();
        this.printer.popIndent();
        print("} while (");
        print((IrElement) irDoWhileLoop.getCondition());
        println(")");
    }

    public void visitConstructorCall(IrConstructorCall irConstructorCall) {
        IrClass constructedClass = AdditionalIrUtilsKt.getConstructedClass(irConstructorCall.getSymbol().getOwner());
        Name name = constructedClass.getName();
        boolean isAnnotationClass = IrUtilsKt.isAnnotationClass(constructedClass);
        if (isAnnotationClass) {
            print("@");
        }
        IrExpression dispatchReceiver = irConstructorCall.getDispatchReceiver();
        if (dispatchReceiver != null) {
            print((IrElement) dispatchReceiver);
            print(".");
        }
        print(name);
        boolean z = true;
        if (isAnnotationClass) {
            int valueArgumentsCount = irConstructorCall.getValueArgumentsCount();
            int i = 0;
            while (true) {
                if (i >= valueArgumentsCount) {
                    z = false;
                    break;
                } else if (irConstructorCall.getValueArgument(i) != null) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (z) {
            printArgumentList((IrFunctionAccessExpression) irConstructorCall, isAnnotationClass, isAnnotationClass);
        }
    }

    public void visitStringConcatenation(IrStringConcatenation irStringConcatenation) {
        List<IrConst> arguments = irStringConcatenation.getArguments();
        print("\"");
        for (IrConst irConst : arguments) {
            if (irConst instanceof IrConst) {
                IrConst irConst2 = irConst;
                if (Intrinsics.areEqual(irConst2.getKind(), IrConstKind.String.INSTANCE)) {
                    print(irConst2.getValue());
                }
            }
            if (irConst instanceof IrGetValue) {
                print("$");
                print((IrElement) irConst);
            } else {
                print("${");
                print((IrElement) irConst);
                print("}");
            }
        }
        print("\"");
    }

    public void visitVararg(IrVararg irVararg) {
        int i = 0;
        for (Object obj : irVararg.getElements()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IrSpreadElement irSpreadElement = (IrVarargElement) obj;
            if (irSpreadElement instanceof IrSpreadElement) {
                print("*");
                print((IrElement) irSpreadElement.getExpression());
            } else if (irSpreadElement instanceof IrExpression) {
                print((IrElement) irSpreadElement);
            }
            if (i < irVararg.getElements().size() - 1) {
                print(", ");
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void visitWhen(org.jetbrains.kotlin.ir.expressions.IrWhen r14) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor.visitWhen(org.jetbrains.kotlin.ir.expressions.IrWhen):void");
    }

    public void visitWhileLoop(IrWhileLoop irWhileLoop) {
        if (irWhileLoop.getLabel() != null) {
            print(irWhileLoop.getLabel());
            print("@");
        }
        print("while (");
        print((IrElement) irWhileLoop.getCondition());
        println(") {");
        this.printer.pushIndent();
        IrExpression body = irWhileLoop.getBody();
        if (body != null) {
            print((IrElement) body);
        }
        println();
        this.printer.popIndent();
        println("}");
    }

    private final boolean isLambda(IrFunction irFunction) {
        return Intrinsics.areEqual(irFunction.getName().asString(), "<anonymous>") || Intrinsics.areEqual(irFunction.getOrigin(), IrDeclarationOrigin.ADAPTER_FOR_CALLABLE_REFERENCE.INSTANCE);
    }

    private final boolean isDelegatedPropertySetter(IrFunction irFunction) {
        return AdditionalIrUtilsKt.isSetter((IrDeclaration) irFunction) && Intrinsics.areEqual(irFunction.getOrigin(), IrDeclarationOrigin.DELEGATED_PROPERTY_ACCESSOR.INSTANCE);
    }

    private final boolean isLastStatementIn(IrExpression irExpression, List<? extends IrStatement> list) {
        IrBlock irBlock = (IrStatement) CollectionsKt.lastOrNull((List<? extends Object>) list);
        if (irBlock == irExpression) {
            return true;
        }
        if (irBlock instanceof IrBlock) {
            return isLastStatementIn(irExpression, irBlock.getStatements());
        }
        return false;
    }

    private final boolean isLastStatementIn(IrExpression irExpression, IrFunction irFunction) {
        IrBody body = irFunction.getBody();
        if (body != null) {
            return isLastStatementIn(irExpression, IrUtilsKt.getStatements(body));
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (isLastStatementIn((org.jetbrains.kotlin.ir.expressions.IrExpression) r5, r2) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
        if (r5 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (isDelegatedPropertySetter(r2) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void visitReturn(org.jetbrains.kotlin.ir.expressions.IrReturn r5) {
        /*
            r4 = this;
            org.jetbrains.kotlin.ir.expressions.IrExpression r0 = r5.getValue()
            org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol r1 = r5.getReturnTargetSymbol()
            org.jetbrains.kotlin.ir.declarations.IrReturnTarget r1 = r1.getOwner()
            boolean r2 = r1 instanceof org.jetbrains.kotlin.ir.declarations.IrFunction
            if (r2 == 0) goto L2b
            r2 = r1
            org.jetbrains.kotlin.ir.declarations.IrFunction r2 = (org.jetbrains.kotlin.ir.declarations.IrFunction) r2
            boolean r3 = r4.isLambda(r2)
            if (r3 != 0) goto L23
            boolean r3 = r4.useFir
            if (r3 != 0) goto L2b
            boolean r3 = r4.isDelegatedPropertySetter(r2)
            if (r3 == 0) goto L2b
        L23:
            org.jetbrains.kotlin.ir.expressions.IrExpression r5 = (org.jetbrains.kotlin.ir.expressions.IrExpression) r5
            boolean r5 = r4.isLastStatementIn(r5, r2)
            if (r5 != 0) goto L70
        L2b:
            java.util.Map<org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol, org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression> r5 = r4.returnTargetToCall
            org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol r1 = r1.getSymbol()
            java.lang.Object r5 = r5.get(r1)
            org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression r5 = (org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression) r5
            if (r5 == 0) goto L57
            org.jetbrains.kotlin.ir.symbols.IrSymbol r5 = r5.getSymbol()
            org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol r5 = (org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol) r5
            org.jetbrains.kotlin.ir.declarations.IrFunction r5 = r5.getOwner()
            org.jetbrains.kotlin.name.Name r5 = r5.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "@"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            if (r5 != 0) goto L59
        L57:
            java.lang.String r5 = ""
        L59:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "return"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " "
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r4.print(r5)
        L70:
            org.jetbrains.kotlin.ir.types.IrType r5 = r0.getType()
            boolean r5 = org.jetbrains.kotlin.ir.types.IrTypePredicatesKt.isUnit(r5)
            if (r5 == 0) goto L7f
            boolean r5 = r0 instanceof org.jetbrains.kotlin.ir.expressions.IrGetObjectValue
            if (r5 == 0) goto L7f
            return
        L7f:
            org.jetbrains.kotlin.ir.IrElement r0 = (org.jetbrains.kotlin.ir.IrElement) r0
            r4.print(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor.visitReturn(org.jetbrains.kotlin.ir.expressions.IrReturn):void");
    }

    public void visitBlock(IrBlock irBlock) {
        IrStatementOrigin origin = irBlock.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.POSTFIX_INCR.INSTANCE)) {
            Object obj = irBlock.getStatements().get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrVariable");
            IrExpression initializer = ((IrVariable) obj).getInitializer();
            if (initializer == null) {
                throw new IllegalStateException("Expected initializer".toString());
            }
            print((IrElement) initializer);
            print("++");
        } else if (Intrinsics.areEqual(origin, IrStatementOrigin.POSTFIX_DECR.INSTANCE)) {
            Object obj2 = irBlock.getStatements().get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrVariable");
            IrExpression initializer2 = ((IrVariable) obj2).getInitializer();
            if (initializer2 == null) {
                throw new IllegalStateException("Expected initializer".toString());
            }
            print((IrElement) initializer2);
            print("--");
        } else {
            if (Intrinsics.areEqual(origin, IrStatementOrigin.LAMBDA.INSTANCE) ? true : Intrinsics.areEqual(origin, IrStatementOrigin.ADAPTED_FUNCTION_REFERENCE.INSTANCE)) {
                Object obj3 = irBlock.getStatements().get(0);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrFunction");
                printAsLambda((IrFunction) obj3);
            } else if (Intrinsics.areEqual(origin, IrStatementOrigin.OBJECT_LITERAL.INSTANCE)) {
                Object obj4 = irBlock.getStatements().get(0);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrClass");
                printAsObject((IrClass) obj4);
            } else if (Intrinsics.areEqual(origin, IrStatementOrigin.SAFE_CALL.INSTANCE)) {
                Object obj5 = irBlock.getStatements().get(0);
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrVariable");
                IrVariable irVariable = (IrVariable) obj5;
                IrStatement irStatement = (IrStatement) irBlock.getStatements().get(1);
                if (irStatement instanceof IrBlock) {
                    irStatement = (IrStatement) ((IrBlock) irStatement).getStatements().get(1);
                    if (irStatement instanceof IrVariable) {
                        irStatement = ((IrVariable) irStatement).getInitializer();
                    }
                }
                Intrinsics.checkNotNull(irStatement, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrWhen");
                IrCall result = ((IrBranch) CollectionsKt.last((List<? extends Object>) ((IrWhen) irStatement).getBranches())).getResult();
                IrCall irCall = result instanceof IrCall ? result : null;
                if (irCall == null) {
                    printJoin(irBlock.getStatements(), "\n");
                    return;
                }
                IrExpression initializer3 = irVariable.getInitializer();
                if (initializer3 != null) {
                    print((IrElement) initializer3);
                }
                print("?.");
                print(irCall.getSymbol().getOwner().getName());
                printArgumentList$default(this, (IrFunctionAccessExpression) irCall, false, false, 3, null);
            } else if (Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP.INSTANCE)) {
                printJoin(irBlock.getStatements(), "\n");
            } else {
                printJoin(irBlock.getStatements(), "\n");
            }
        }
    }

    public void visitVariable(IrVariable irVariable) {
        this.currentScope.getLocalValues().add(irVariable);
        if (irVariable.isLateinit()) {
            print("lateinit");
        }
        if (irVariable.isConst()) {
            print("const ");
        } else if (irVariable.isVar()) {
            print("var ");
        } else {
            print("val ");
        }
        print(getNormalizedName((IrValueDeclaration) irVariable));
        IrExpression initializer = irVariable.getInitializer();
        if (initializer != null) {
            print(" = ");
            print((IrElement) initializer);
        }
    }

    public void visitGetObjectValue(IrGetObjectValue irGetObjectValue) {
        print(irGetObjectValue.getSymbol().getOwner().getName());
    }

    public void visitGetValue(IrGetValue irGetValue) {
        IrValueDeclaration owner = irGetValue.getSymbol().getOwner();
        print(getNormalizedName(owner));
        if (Intrinsics.areEqual(owner.getParent(), this.currentScope.getOwner())) {
            return;
        }
        HashSet<IrValueDeclaration> localValues = this.currentScope.getLocalValues();
        boolean z = false;
        if (!(localValues instanceof Collection) || !localValues.isEmpty()) {
            Iterator<T> it = localValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.areEqual(((IrValueDeclaration) it.next()).getName(), owner.getName())) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            print("@");
            print(AdditionalIrUtilsKt.getKotlinFqName(owner.getParent()));
        }
    }

    public void visitField(IrField irField) {
        if (!Intrinsics.areEqual(irField.getVisibility(), DescriptorVisibilities.PUBLIC) && !Intrinsics.areEqual(irField.getVisibility(), DescriptorVisibilities.LOCAL)) {
            String lowerCase = irField.getVisibility().toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            print(lowerCase);
            print(" ");
        }
        if (irField.isStatic()) {
            print("static ");
        }
        if (irField.isFinal()) {
            print("val ");
        } else {
            print("var ");
        }
        print(irField.getSymbol().getOwner().getName());
        print(": ");
        print(renderSrc(irField.getType()));
        IrExpressionBody initializer = irField.getInitializer();
        if (initializer != null) {
            print(" = ");
            print((IrElement) initializer);
        }
    }

    public void visitGetField(IrGetField irGetField) {
        IrExpression receiver = irGetField.getReceiver();
        IrField owner = irGetField.getSymbol().getOwner();
        IrClass parent = owner.getParent();
        if (receiver != null) {
            IrExpression receiver2 = irGetField.getReceiver();
            if (receiver2 != null) {
                print((IrElement) receiver2);
            }
        } else if (owner.isStatic() && (parent instanceof IrClass)) {
            print(parent.getName());
        }
        print(".");
        print(owner.getName());
    }

    public void visitSetField(IrSetField irSetField) {
        IrExpression receiver = irSetField.getReceiver();
        if (receiver != null) {
            print((IrElement) receiver);
        }
        print(".");
        print(irSetField.getSymbol().getOwner().getName());
        print(" = ");
        print((IrElement) irSetField.getValue());
    }

    public void visitGetEnumValue(IrGetEnumValue irGetEnumValue) {
        IrClassSymbol classOrNull = IrTypesKt.getClassOrNull(irGetEnumValue.getType());
        if (classOrNull == null) {
            return;
        }
        print(classOrNull.getOwner().getName());
        print(".");
        print(irGetEnumValue.getSymbol().getOwner().getName());
    }

    public void visitSetValue(IrSetValue irSetValue) {
        print(getNormalizedName(irSetValue.getSymbol().getOwner()));
        print(" = ");
        print((IrElement) irSetValue.getValue());
    }

    public void visitExpressionBody(IrExpressionBody irExpressionBody) {
        irExpressionBody.getExpression().accept((IrElementVisitor) this, (Object) null);
    }

    public void visitProperty(IrProperty irProperty) {
        IrType returnType;
        IrExpressionBody initializer;
        printAnnotations((IrAnnotationContainer) irProperty, true);
        if (irProperty.isLateinit()) {
            print("lateinit");
        }
        if (irProperty.isConst()) {
            print("const ");
        } else if (irProperty.isVar()) {
            print("var ");
        } else {
            print("val ");
        }
        print(irProperty.getName());
        print(": ");
        IrField backingField = irProperty.getBackingField();
        if (backingField == null || (returnType = backingField.getType()) == null) {
            IrSimpleFunction getter = irProperty.getGetter();
            if (getter == null) {
                throw new IllegalStateException("Couldn't find return type".toString());
            }
            returnType = getter.getReturnType();
        }
        print(renderSrc(returnType));
        IrField backingField2 = irProperty.getBackingField();
        if (backingField2 != null && (initializer = backingField2.getInitializer()) != null) {
            print(" = ");
            print((IrElement) initializer);
        }
        this.printer.pushIndent();
        IrAnnotationContainer getter2 = irProperty.getGetter();
        if (getter2 != null) {
            IrAnnotationContainer irAnnotationContainer = (IrFunction) getter2;
            Scope scope = this.currentScope;
            this.currentScope = new Scope(irAnnotationContainer, new HashSet(irAnnotationContainer.getValueParameters()));
            if (!Intrinsics.areEqual(irAnnotationContainer.getOrigin(), IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE)) {
                println();
                printAnnotations$default(this, irAnnotationContainer, false, 1, null);
                println();
                println("get() {");
                this.printer.pushIndent();
                IrBody body = irAnnotationContainer.getBody();
                if (body != null) {
                    body.accept((IrElementVisitor) this, (Object) null);
                }
                this.printer.popIndent();
                println();
                println("}");
            }
            this.currentScope = scope;
        }
        IrAnnotationContainer setter = irProperty.getSetter();
        if (setter != null) {
            IrAnnotationContainer irAnnotationContainer2 = (IrFunction) setter;
            Scope scope2 = this.currentScope;
            this.currentScope = new Scope(irAnnotationContainer2, new HashSet(irAnnotationContainer2.getValueParameters()));
            if (!Intrinsics.areEqual(irAnnotationContainer2.getOrigin(), IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE)) {
                println();
                printAnnotations$default(this, irAnnotationContainer2, false, 1, null);
                println("set(value) {");
                this.printer.pushIndent();
                IrBody body2 = irAnnotationContainer2.getBody();
                if (body2 != null) {
                    body2.accept((IrElementVisitor) this, (Object) null);
                }
                this.printer.popIndent();
                println();
                println("}");
            }
            this.currentScope = scope2;
        }
        this.printer.popIndent();
    }

    public final <T> T withIntsAsBinaryLiterals(Function0<? extends T> function0) {
        boolean z = this.printIntsAsBinary;
        try {
            this.printIntsAsBinary = true;
            return function0.invoke();
        } finally {
            this.printIntsAsBinary = z;
        }
    }

    private final String intAsBinaryString(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = i >= 0 ? i : ~i;
        String str = "";
        while (true) {
            if (i2 == 0 && str.length() % 4 == 0) {
                break;
            }
            boolean z = (i2 & 1) != 0;
            i2 >>>= 1;
            str = (z ? "1" : "0") + str;
        }
        return "0b" + str + (i < 0 ? ".inv()" : "");
    }

    public void visitConst(IrConst<?> irConst) {
        String str;
        IrConstKind kind = irConst.getKind();
        if (kind instanceof IrConstKind.Null) {
            str = String.valueOf(irConst.getValue());
        } else if (kind instanceof IrConstKind.Boolean) {
            str = String.valueOf(irConst.getValue());
        } else if (kind instanceof IrConstKind.Char) {
            str = "'" + irConst.getValue() + "'";
        } else if (kind instanceof IrConstKind.Byte) {
            str = String.valueOf(irConst.getValue());
        } else if (kind instanceof IrConstKind.Short) {
            str = String.valueOf(irConst.getValue());
        } else if (kind instanceof IrConstKind.Int) {
            if (this.printIntsAsBinary) {
                Object value = irConst.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                str = intAsBinaryString(((Integer) value).intValue());
            } else {
                str = String.valueOf(irConst.getValue());
            }
        } else if (kind instanceof IrConstKind.Long) {
            str = irConst.getValue() + "L";
        } else if (kind instanceof IrConstKind.Float) {
            str = irConst.getValue() + "f";
        } else if (kind instanceof IrConstKind.Double) {
            str = String.valueOf(irConst.getValue());
        } else if (!(kind instanceof IrConstKind.String)) {
            throw new NoWhenBranchMatchedException();
        } else {
            str = "\"" + irConst.getValue() + "\"";
        }
        print(str);
    }

    public void visitBlockBody(IrBlockBody irBlockBody) {
        printJoin(irBlockBody.getStatements(), "\n");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final IrProperty correspondingProperty(IrClass irClass, IrValueParameter irValueParameter) {
        IrProperty irProperty;
        boolean z;
        IrExpressionBody initializer;
        ArrayList arrayList = new ArrayList();
        Iterator it = irClass.getDeclarations().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IrDeclaration irDeclaration = (IrDeclaration) it.next();
            irProperty = irDeclaration instanceof IrProperty ? (IrProperty) irDeclaration : null;
            if (irProperty != null) {
                arrayList.add(irProperty);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            IrProperty irProperty2 = (IrProperty) next;
            if (Intrinsics.areEqual(irProperty2.getName(), irValueParameter.getName())) {
                IrField backingField = irProperty2.getBackingField();
                IrExpression expression = (backingField == null || (initializer = backingField.getInitializer()) == null) ? null : initializer.getExpression();
                IrGetValue irGetValue = expression instanceof IrGetValue ? (IrGetValue) expression : null;
                z = Intrinsics.areEqual(irGetValue != null ? irGetValue.getOrigin() : null, IrStatementOrigin.INITIALIZE_PROPERTY_FROM_PARAMETER.INSTANCE);
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                irProperty = next;
                break;
            }
        }
        return irProperty;
    }

    public void visitClass(IrClass irClass) {
        boolean z;
        IrConstructor primaryConstructor = IrUtilsKt.getPrimaryConstructor(irClass);
        printAnnotations((IrAnnotationContainer) irClass, true);
        if (!Intrinsics.areEqual(irClass.getVisibility(), DescriptorVisibilities.PUBLIC) && !Intrinsics.areEqual(irClass.getVisibility(), DescriptorVisibilities.LOCAL)) {
            String lowerCase = irClass.getVisibility().toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            print(lowerCase);
            print(" ");
        }
        if (irClass.isInner()) {
            print("inner ");
        }
        if (irClass.isData()) {
            print("data ");
        }
        if (IrUtilsKt.isInterface(irClass)) {
            print("interface ");
        } else if (IrUtilsKt.isObject(irClass)) {
            print("object ");
        } else {
            if (irClass.getModality() != Modality.FINAL) {
                String lowerCase2 = irClass.getModality().toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                print(lowerCase2);
                print(" ");
            }
            if (IrUtilsKt.isAnnotationClass(irClass)) {
                print("annotation ");
            }
            print("class ");
        }
        print(irClass.getName());
        if (!irClass.getTypeParameters().isEmpty()) {
            print("<");
            printJoin(irClass.getTypeParameters(), ", ");
            print("> ");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (primaryConstructor != null && (!primaryConstructor.getValueParameters().isEmpty())) {
            print("(");
            int i = 0;
            for (Object obj : primaryConstructor.getValueParameters()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IrValueParameter irValueParameter = (IrValueParameter) obj;
                IrProperty correspondingProperty = correspondingProperty(irClass, irValueParameter);
                if (correspondingProperty != null) {
                    linkedHashSet.add(correspondingProperty);
                    print(correspondingProperty.isVar() ? "var " : "val ");
                }
                print((IrElement) irValueParameter);
                if (i < primaryConstructor.getValueParameters().size() - 1) {
                    print(", ");
                }
                i = i2;
            }
            print(")");
        }
        print(" ");
        List<IrType> superTypes = irClass.getSuperTypes();
        if (!(superTypes instanceof Collection) || !superTypes.isEmpty()) {
            for (IrType irType : superTypes) {
                if (!IrTypePredicatesKt.isAny(irType)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            print(": ");
            print(CollectionsKt.joinToString$default(irClass.getSuperTypes(), ", ", null, null, 0, null, new Function1<IrType, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$visitClass$3
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(IrType irType2) {
                    String renderSrc;
                    renderSrc = IrSourcePrinterVisitor.this.renderSrc(irType2);
                    return renderSrc;
                }
            }, 30, null));
            print(" ");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : irClass.getDeclarations()) {
            IrDeclaration irDeclaration = (IrDeclaration) obj2;
            if ((Intrinsics.areEqual(irDeclaration, primaryConstructor) || CollectionsKt.contains(linkedHashSet, irDeclaration)) ? false : true) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!Intrinsics.areEqual(((IrDeclaration) obj3).getOrigin(), IrDeclarationOrigin.FAKE_OVERRIDE.INSTANCE)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (!(!arrayList3.isEmpty())) {
            println();
            return;
        }
        println("{");
        this.printer.pushIndent();
        printJoin(arrayList3, "\n");
        this.printer.popIndent();
        println();
        println("}");
    }

    public final void printAsObject(IrClass irClass) {
        print("object ");
        if (!irClass.getName().isSpecial()) {
            print(irClass.getName());
            print(" ");
        }
        List superTypes = irClass.getSuperTypes();
        boolean z = false;
        if (!(superTypes instanceof Collection) || !superTypes.isEmpty()) {
            Iterator it = superTypes.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!IrTypePredicatesKt.isAny((IrType) it.next())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            print(": ");
            print(CollectionsKt.joinToString$default(irClass.getSuperTypes(), ", ", null, null, 0, null, new Function1<IrType, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$printAsObject$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(IrType irType) {
                    String renderSrc;
                    renderSrc = IrSourcePrinterVisitor.this.renderSrc(irType);
                    return renderSrc;
                }
            }, 30, null));
            print(" ");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : irClass.getDeclarations()) {
            if (!(((IrDeclaration) obj) instanceof IrConstructor)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!Intrinsics.areEqual(((IrDeclaration) obj2).getOrigin(), IrDeclarationOrigin.FAKE_OVERRIDE.INSTANCE)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (!(!arrayList3.isEmpty())) {
            println();
            return;
        }
        println("{");
        this.printer.pushIndent();
        printJoin(arrayList3, "\n");
        this.printer.popIndent();
        println();
        println("}");
    }

    public void visitBreak(IrBreak irBreak) {
        print("break");
        if (irBreak.getLabel() != null) {
            print("@");
            print(irBreak.getLabel());
        }
    }

    public void visitContinue(IrContinue irContinue) {
        print("continue");
        if (irContinue.getLabel() != null) {
            print("@");
            print(irContinue.getLabel());
        }
    }

    public void visitTypeParameter(IrTypeParameter irTypeParameter) {
        print(irTypeParameter.getName());
        boolean z = true;
        if (!(!irTypeParameter.getSuperTypes().isEmpty()) || IrTypePredicatesKt.isNullableAny((IrType) irTypeParameter.getSuperTypes().get(0))) {
            z = false;
        }
        if (z) {
            print(": ");
            print(CollectionsKt.joinToString$default(irTypeParameter.getSuperTypes(), ", ", null, null, 0, null, new Function1<IrType, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$visitTypeParameter$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(IrType irType) {
                    String renderSrc;
                    renderSrc = IrSourcePrinterVisitor.this.renderSrc(irType);
                    return renderSrc;
                }
            }, 30, null));
        }
    }

    public void visitThrow(IrThrow irThrow) {
        print("throw ");
        print((IrElement) irThrow.getValue());
    }

    public void visitClassReference(IrClassReference irClassReference) {
        print(renderSrc(irClassReference.getClassType()));
        print("::class");
    }

    public void visitFunctionAccess(IrFunctionAccessExpression irFunctionAccessExpression) {
        IrElementVisitorVoid.DefaultImpls.visitFunctionAccess(this, irFunctionAccessExpression);
    }

    public void visitBranch(IrBranch irBranch) {
        print("<<BRANCH>>");
    }

    public void visitBreakContinue(IrBreakContinue irBreakContinue) {
        print("<<BREAKCONTINUE>>");
    }

    public void visitCatch(IrCatch irCatch) {
        print("<<CATCH>>");
    }

    public void visitContainerExpression(IrContainerExpression irContainerExpression) {
        print("<<CONTAINEREXPR>>");
    }

    public void visitDelegatingConstructorCall(IrDelegatingConstructorCall irDelegatingConstructorCall) {
        Name name = AdditionalIrUtilsKt.getConstructedClass(irDelegatingConstructorCall.getSymbol().getOwner()).getName();
        print("ctor<");
        print(name);
        print(">");
        printArgumentList$default(this, (IrFunctionAccessExpression) irDelegatingConstructorCall, false, false, 3, null);
    }

    public void visitElseBranch(IrElseBranch irElseBranch) {
        print("<<ELSE>>");
    }

    public void visitFunction(IrFunction irFunction) {
        print("<<FUNCTION>>");
    }

    public void visitFunctionReference(IrFunctionReference irFunctionReference) {
        IrPropertySymbol correspondingPropertySymbol;
        IrSimpleFunction owner = irFunctionReference.getSymbol().getOwner();
        printExplicitReceiver((IrMemberAccessExpression) irFunctionReference, "::");
        IrProperty irProperty = null;
        IrSimpleFunction irSimpleFunction = owner instanceof IrSimpleFunction ? owner : null;
        if (irSimpleFunction != null && (correspondingPropertySymbol = irSimpleFunction.getCorrespondingPropertySymbol()) != null) {
            irProperty = (IrProperty) correspondingPropertySymbol.getOwner();
        }
        if (irProperty != null) {
            print(irProperty.getName().asString());
            if (Intrinsics.areEqual(owner, irProperty.getSetter())) {
                print("::set");
                return;
            } else if (Intrinsics.areEqual(owner, irProperty.getGetter())) {
                print("::get");
                return;
            } else {
                return;
            }
        }
        print(owner.getName().asString());
    }

    public void visitInstanceInitializerCall(IrInstanceInitializerCall irInstanceInitializerCall) {
        Name name = irInstanceInitializerCall.getClassSymbol().getOwner().getName();
        print("init<" + name + ">()");
    }

    public void visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty) {
        printAnnotations((IrAnnotationContainer) irLocalDelegatedProperty, true);
        print(irLocalDelegatedProperty.isVar() ? "var " : "val ");
        print(irLocalDelegatedProperty.getName());
        print(" by ");
        println("{");
        this.printer.pushIndent();
        IrVisitorsKt.acceptVoid(irLocalDelegatedProperty.getDelegate(), this);
        IrFunction getter = irLocalDelegatedProperty.getGetter();
        Scope scope = this.currentScope;
        this.currentScope = new Scope(getter, new HashSet(getter.getValueParameters()));
        printPropertyAccessor$default(this, getter, false, 1, null);
        this.currentScope = scope;
        IrSimpleFunction setter = irLocalDelegatedProperty.getSetter();
        if (setter != null) {
            IrFunction irFunction = (IrFunction) setter;
            Scope scope2 = this.currentScope;
            this.currentScope = new Scope(irFunction, new HashSet(irFunction.getValueParameters()));
            printPropertyAccessor(irFunction, true);
            this.currentScope = scope2;
        }
        this.printer.popIndent();
        println();
        println("}");
    }

    static /* synthetic */ void printPropertyAccessor$default(IrSourcePrinterVisitor irSourcePrinterVisitor, IrFunction irFunction, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = AdditionalIrUtilsKt.isSetter((IrDeclaration) irFunction);
        }
        irSourcePrinterVisitor.printPropertyAccessor(irFunction, z);
    }

    private final void printPropertyAccessor(IrFunction irFunction, boolean z) {
        if (Intrinsics.areEqual(irFunction.getOrigin(), IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE)) {
            return;
        }
        println();
        printAnnotations$default(this, (IrAnnotationContainer) irFunction, false, 1, null);
        println();
        print(z ? "set" : "get");
        print("(");
        printJoin(irFunction.getValueParameters(), ", ");
        print(") ");
        println("{");
        this.printer.pushIndent();
        IrElement body = irFunction.getBody();
        if (body != null) {
            IrVisitorsKt.acceptVoid(body, this);
        }
        this.printer.popIndent();
        println();
        println("}");
    }

    public void visitLocalDelegatedPropertyReference(IrLocalDelegatedPropertyReference irLocalDelegatedPropertyReference) {
        print("::");
        print(irLocalDelegatedPropertyReference.getDelegate().getOwner().getName());
    }

    public void visitLoop(IrLoop irLoop) {
        print("<<LOOP>>");
    }

    public void visitPropertyReference(IrPropertyReference irPropertyReference) {
        printExplicitReceiver$default(this, (IrMemberAccessExpression) irPropertyReference, null, 1, null);
        print("::");
        print(irPropertyReference.getSymbol().getOwner().getName());
    }

    public void visitSpreadElement(IrSpreadElement irSpreadElement) {
        print("<<SPREAD>>");
    }

    public void visitValueAccess(IrValueAccessExpression irValueAccessExpression) {
        print("<<VARACCESS>>");
    }

    public void visitTry(IrTry irTry) {
        println("try {");
        this.printer.pushIndent();
        print((IrElement) irTry.getTryResult());
        this.printer.popIndent();
        println();
        if (!irTry.getCatches().isEmpty()) {
            for (IrCatch irCatch : irTry.getCatches()) {
                println("} catch() {");
                this.printer.pushIndent();
                print((IrElement) irCatch);
                this.printer.popIndent();
                println();
            }
        }
        IrExpression finallyExpression = irTry.getFinallyExpression();
        if (finallyExpression != null) {
            println("} finally {");
            this.printer.pushIndent();
            print((IrElement) finallyExpression);
            this.printer.popIndent();
            println();
        }
        println("}");
    }

    public void visitTypeAlias(IrTypeAlias irTypeAlias) {
        print("<<TYPEALIAS>>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String renderSrc(IrType irType) {
        String renderTypeAnnotations = renderTypeAnnotations(irType.getAnnotations());
        String renderTypeInner = renderTypeInner(irType);
        return renderTypeAnnotations + renderTypeInner;
    }

    private final String renderTypeInner(IrType irType) {
        if (irType instanceof IrDynamicType) {
            return "dynamic";
        }
        if (irType instanceof IrErrorType) {
            return "IrErrorType";
        }
        if (!(irType instanceof IrSimpleType)) {
            String simpleName = irType.getClass().getSimpleName();
            return "{" + simpleName + " " + irType + "}";
        }
        StringBuilder sb = new StringBuilder();
        IrSimpleType irSimpleType = (IrSimpleType) irType;
        IrDeclarationWithName owner = irSimpleType.getClassifier().getOwner();
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName");
        sb.append(owner.getName());
        if (!irSimpleType.getArguments().isEmpty()) {
            sb.append(CollectionsKt.joinToString$default(irSimpleType.getArguments(), ", ", "<", ">", 0, null, new Function1<IrTypeArgument, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$renderTypeInner$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(IrTypeArgument irTypeArgument) {
                    String renderTypeArgument;
                    renderTypeArgument = IrSourcePrinterVisitor.this.renderTypeArgument(irTypeArgument);
                    return renderTypeArgument;
                }
            }, 24, null));
        }
        if (IrTypePredicatesKt.isMarkedNullable(irSimpleType)) {
            sb.append('?');
        }
        IrTypeAbbreviation abbreviation = irSimpleType.getAbbreviation();
        if (abbreviation != null) {
            sb.append(renderTypeAbbreviation(abbreviation));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return StringsKt.trimEnd((CharSequence) sb2).toString();
    }

    private final String buildTrimEnd(Function1<? super StringBuilder, Unit> function1) {
        StringBuilder sb = new StringBuilder();
        function1.invoke(sb);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return StringsKt.trimEnd((CharSequence) sb2).toString();
    }

    private final String renderTypeAbbreviation(IrTypeAbbreviation irTypeAbbreviation) {
        StringBuilder sb = new StringBuilder("{ ");
        sb.append(renderTypeAnnotations(irTypeAbbreviation.getAnnotations()));
        sb.append(renderTypeAliasFqn(irTypeAbbreviation.getTypeAlias()));
        if (!irTypeAbbreviation.getArguments().isEmpty()) {
            sb.append(CollectionsKt.joinToString$default(irTypeAbbreviation.getArguments(), ", ", "<", ">", 0, null, new Function1<IrTypeArgument, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$renderTypeAbbreviation$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(IrTypeArgument irTypeArgument) {
                    String renderTypeArgument;
                    renderTypeArgument = IrSourcePrinterVisitor.this.renderTypeArgument(irTypeArgument);
                    return renderTypeArgument;
                }
            }, 24, null));
        }
        if (irTypeAbbreviation.getHasQuestionMark()) {
            sb.append('?');
        }
        sb.append(" }");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String renderTypeArgument(IrTypeArgument irTypeArgument) {
        if (irTypeArgument instanceof IrStarProjection) {
            return "*";
        }
        if (!(irTypeArgument instanceof IrTypeProjection)) {
            return "IrTypeArgument[" + irTypeArgument + "]";
        }
        StringBuilder sb = new StringBuilder();
        IrTypeProjection irTypeProjection = (IrTypeProjection) irTypeArgument;
        sb.append(irTypeProjection.getVariance().getLabel());
        if (irTypeProjection.getVariance() != Variance.INVARIANT) {
            sb.append(' ');
        }
        sb.append(renderSrc(irTypeProjection.getType()));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return StringsKt.trimEnd((CharSequence) sb2).toString();
    }

    private final String renderTypeAnnotations(List<? extends IrConstructorCall> list) {
        return list.isEmpty() ? "" : CollectionsKt.joinToString$default(list, " ", "", " ", 0, null, new Function1<IrConstructorCall, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor$renderTypeAnnotations$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(IrConstructorCall irConstructorCall) {
                String renderAsAnnotation;
                renderAsAnnotation = IrSourcePrinterVisitor.this.renderAsAnnotation(irConstructorCall);
                return "@[" + renderAsAnnotation + "]";
            }
        }, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String renderAsAnnotation(IrConstructorCall irConstructorCall) {
        StringBuilder sb = new StringBuilder();
        renderAsAnnotation(sb, irConstructorCall);
        return sb.toString();
    }

    private final void renderAsAnnotation(StringBuilder sb, IrConstructorCall irConstructorCall) {
        String str;
        try {
            str = IrUtilsKt.getParentAsClass(irConstructorCall.getSymbol().getOwner()).getName().asString();
        } catch (Exception unused) {
            str = "<unbound>";
        }
        sb.append(str);
        if (irConstructorCall.getValueArgumentsCount() == 0) {
            return;
        }
        List<String> valueParameterNamesForDebug = getValueParameterNamesForDebug((IrMemberAccessExpression) irConstructorCall);
        sb.append("(");
        int valueArgumentsCount = irConstructorCall.getValueArgumentsCount();
        boolean z = true;
        for (int i = 0; i < valueArgumentsCount; i++) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(valueParameterNamesForDebug.get(i));
            sb.append(" = ");
            renderAsAnnotationArgument(sb, (IrElement) irConstructorCall.getValueArgument(i));
        }
        sb.append(")");
    }

    private final String renderTypeAliasFqn(IrTypeAliasSymbol irTypeAliasSymbol) {
        if (irTypeAliasSymbol.isBound()) {
            StringBuilder sb = new StringBuilder();
            renderDeclarationFqn((IrDeclaration) irTypeAliasSymbol.getOwner(), sb);
            return sb.toString();
        }
        DeclarationDescriptor descriptor = irTypeAliasSymbol.getDescriptor();
        return "<unbound " + irTypeAliasSymbol + ": " + descriptor + ">";
    }

    private final void renderDeclarationFqn(IrDeclaration irDeclaration, StringBuilder sb) {
        renderDeclarationParentFqn(irDeclaration, sb);
        sb.append('.');
        if (irDeclaration instanceof IrDeclarationWithName) {
            sb.append(((IrDeclarationWithName) irDeclaration).getName().asString());
        } else {
            sb.append(irDeclaration);
        }
    }

    private final void renderDeclarationParentFqn(IrDeclaration irDeclaration, StringBuilder sb) {
        try {
            IrPackageFragment parent = irDeclaration.getParent();
            if (parent instanceof IrDeclaration) {
                renderDeclarationFqn((IrDeclaration) parent, sb);
            } else if (parent instanceof IrPackageFragment) {
                sb.append(parent.getFqName().toString());
            }
        } catch (UninitializedPropertyAccessException unused) {
            sb.append("<uninitialized parent>");
        }
    }

    private final List<String> getValueParameterNamesForDebug(IrMemberAccessExpression<?> irMemberAccessExpression) {
        String valueOf;
        int valueArgumentsCount = irMemberAccessExpression.getValueArgumentsCount();
        if (irMemberAccessExpression.getSymbol().isBound()) {
            IrFunction owner = irMemberAccessExpression.getSymbol().getOwner();
            if (owner instanceof IrFunction) {
                IntRange until = RangesKt.until(0, valueArgumentsCount);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
                Iterator<Integer> it = until.iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    IrFunction irFunction = owner;
                    if (nextInt < irFunction.getValueParameters().size()) {
                        valueOf = getNormalizedName((IrValueDeclaration) irFunction.getValueParameters().get(nextInt));
                    } else {
                        valueOf = String.valueOf(nextInt + 1);
                    }
                    arrayList.add(valueOf);
                }
                return arrayList;
            }
            return getPlaceholderParameterNames(valueArgumentsCount);
        }
        return getPlaceholderParameterNames(valueArgumentsCount);
    }

    private final List<String> getPlaceholderParameterNames(int i) {
        IntRange intRange = new IntRange(1, i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    private final void renderAsAnnotationArgument(StringBuilder sb, IrElement irElement) {
        if (irElement == null) {
            sb.append("<null>");
        } else if (irElement instanceof IrConstructorCall) {
            renderAsAnnotation(sb, (IrConstructorCall) irElement);
        } else if (irElement instanceof IrConst) {
            sb.append('\'');
            sb.append(String.valueOf(((IrConst) irElement).getValue()));
            sb.append('\'');
        } else if (irElement instanceof IrVararg) {
            List elements = ((IrVararg) irElement).getElements();
            sb.append("[");
            boolean z = true;
            for (Object obj : elements) {
                if (!z) {
                    sb.append(", ");
                }
                renderAsAnnotationArgument(sb, (IrElement) ((IrVarargElement) obj));
                z = false;
            }
            sb.append("]");
        } else {
            irElement.accept((IrElementVisitor) this, (Object) null);
            sb.append(Unit.INSTANCE);
        }
    }

    private final String getNormalizedName(IrValueDeclaration irValueDeclaration) {
        return Intrinsics.areEqual(irValueDeclaration.getOrigin(), IrDeclarationOrigin.FOR_LOOP_ITERATOR.INSTANCE) ? "<iterator>" : (this.useFir || !Intrinsics.areEqual(irValueDeclaration.getOrigin(), IrDeclarationOrigin.UNDERSCORE_PARAMETER.INSTANCE)) ? (this.useFir || !StringsKt.endsWith$default(irValueDeclaration.getName().asString(), "_elvis_lhs", false, 2, (Object) null)) ? (this.useFir || !Intrinsics.areEqual(irValueDeclaration.getName().asString(), "$this$null")) ? irValueDeclaration.getName().asString() : "<this>" : "<elvis>" : "<unused var>";
    }

    public void visitElement(IrElement irElement) {
        String simpleName = irElement.getClass().getSimpleName();
        print("<<" + simpleName + ">>");
    }

    public final void printAsLambda(IrFunction irFunction) {
        Scope scope = this.currentScope;
        this.currentScope = new Scope(irFunction, new HashSet(irFunction.getValueParameters()));
        print("{");
        List<? extends IrElement> valueParameters = irFunction.getValueParameters();
        if (!valueParameters.isEmpty()) {
            print(" ");
            printJoin(valueParameters, ", ");
            println(" ->");
        } else {
            println();
        }
        this.printer.pushIndent();
        IrBody body = irFunction.getBody();
        if (body != null) {
            print((IrElement) body);
        }
        this.printer.popIndent();
        println();
        println("}");
        this.currentScope = scope;
    }
}
