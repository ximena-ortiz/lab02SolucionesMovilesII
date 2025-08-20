package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.compose.compiler.plugins.kotlin.FunctionMetrics;
import androidx.compose.compiler.plugins.kotlin.KtxNameConventions;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.WeakBindingTraceKt;
import androidx.compose.compiler.plugins.kotlin.analysis.ComposeWritableSlices;
import androidx.compose.compiler.plugins.kotlin.analysis.KnownStableConstructs;
import androidx.compose.compiler.plugins.kotlin.analysis.Stability;
import androidx.compose.compiler.plugins.kotlin.analysis.StabilityKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.InlineClassRepresentation;
import org.jetbrains.kotlin.descriptors.VariableDescriptor;
import org.jetbrains.kotlin.ir.IrBuiltIns;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.builders.declarations.IrFieldBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrFunctionBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrPropertyBuilder;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFactory;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrTypeParameter;
import org.jetbrains.kotlin.ir.declarations.IrTypeParametersContainer;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.declarations.impl.IrExternalPackageFragmentImpl;
import org.jetbrains.kotlin.ir.declarations.impl.IrVariableImpl;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstKind;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression;
import org.jetbrains.kotlin.ir.expressions.IrGetEnumValue;
import org.jetbrains.kotlin.ir.expressions.IrGetField;
import org.jetbrains.kotlin.ir.expressions.IrGetObjectValue;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrMemberAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrReturn;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.IrVarargElement;
import org.jetbrains.kotlin.ir.expressions.impl.IrBlockImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCompositeImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrElseBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrFunctionExpressionImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrGetFieldImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrGetValueImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrIfThenElseImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrReturnImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrSetValueImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrWhenImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrWhileLoopImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol;
import org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrValueSymbol;
import org.jetbrains.kotlin.ir.symbols.impl.IrVariableSymbolImpl;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypePredicatesKt;
import org.jetbrains.kotlin.ir.types.IrTypeUtilsKt;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.types.impl.IrSimpleTypeImpl;
import org.jetbrains.kotlin.ir.types.impl.IrStarProjectionImpl;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoid;
import org.jetbrains.kotlin.load.kotlin.MethodSignatureMappingKt;
import org.jetbrains.kotlin.name.CallableId;
import org.jetbrains.kotlin.name.ClassId;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.name.SpecialNames;
import org.jetbrains.kotlin.platform.jvm.JvmPlatformKt;
import org.jetbrains.kotlin.types.Variance;
import org.jetbrains.kotlin.util.OperatorNameConventions;
import org.jetbrains.kotlin.utils.DFS;
/* compiled from: AbstractComposeLowering.kt */
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010$\u001a\u00020%2\n\u0010&\u001a\u00020'\"\u00020(H\u0004J\u001e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0004J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u000206J\u000e\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u0004\u0018\u00010\u001d2\u0006\u00109\u001a\u00020:J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0=2\u0006\u00109\u001a\u00020:J\u000e\u0010>\u001a\u00020?2\u0006\u00109\u001a\u00020:J\u0018\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\u0018\u0010C\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J,\u0010D\u001a\u00020,2\b\b\u0002\u0010E\u001a\u00020.2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0=H\u0004J\u0018\u0010J\u001a\u00020*2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\u0018\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020,H\u0004JM\u0010O\u001a\u00020*2\u0006\u0010P\u001a\u00020?2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010,2\u0012\u0010S\u001a\n\u0012\u0006\b\u0001\u0012\u00020,0T\"\u00020,H\u0004¢\u0006\u0002\u0010UJ,\u0010V\u001a\u00020,2\b\b\u0002\u0010E\u001a\u00020.2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0=H\u0004J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020(0X2\u0006\u0010Y\u001a\u00020(H\u0004J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020%0Z2\u0006\u0010Y\u001a\u00020%H\u0004J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020[0Z2\u0006\u0010Y\u001a\u00020[H\u0004J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020\\0Z2\u0006\u0010Y\u001a\u00020\\H\u0004J$\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020,2\b\b\u0002\u0010`\u001a\u00020%2\b\b\u0002\u0010a\u001a\u00020%H\u0004J\u0018\u0010b\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J,\u0010c\u001a\u00020I2\u0006\u0010d\u001a\u00020.2\u0006\u0010e\u001a\u00020,2\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020,0gH\u0004J\u0010\u0010i\u001a\u00020,2\u0006\u0010j\u001a\u00020hH\u0004J\u0018\u0010i\u001a\u00020,2\u0006\u0010E\u001a\u00020.2\u0006\u0010P\u001a\u00020kH\u0004J\u0018\u0010l\u001a\u00020,2\u0006\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020%H\u0004J\u0018\u0010p\u001a\u00020*2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\u0018\u0010q\u001a\u00020,2\u0006\u0010M\u001a\u00020,2\u0006\u0010r\u001a\u00020,H\u0004J>\u0010s\u001a\u00020t2\b\b\u0002\u0010E\u001a\u00020.2\u0006\u0010M\u001a\u00020,2\u0006\u0010u\u001a\u00020,2\u0006\u0010v\u001a\u00020,2\b\b\u0002\u0010`\u001a\u00020%2\b\b\u0002\u0010a\u001a\u00020%H\u0004J4\u0010w\u001a\u00020,2\u0006\u0010`\u001a\u00020%2\u0006\u0010a\u001a\u00020%2\u0006\u0010x\u001a\u00020.2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020z0gH\u0004J\u0010\u0010{\u001a\u00020,2\u0006\u0010Y\u001a\u00020,H\u0004J\u0018\u0010|\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\u0010\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0XH\u0004J\u0018\u0010\u007f\u001a\u00020*2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\u0019\u0010\u0080\u0001\u001a\u00020,2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J%\u0010\u0081\u0001\u001a\u00020,2\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0006\u0010Y\u001a\u00020,2\b\b\u0002\u0010E\u001a\u00020.H\u0004J\u0019\u0010\u0084\u0001\u001a\u00020,2\u0006\u0010j\u001a\u00020h2\u0006\u0010Y\u001a\u00020,H\u0004J;\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010Y\u001a\u00020,2\u0006\u00102\u001a\u00020\\2\t\b\u0002\u0010\u0087\u0001\u001a\u00020.2\t\b\u0002\u0010\u0088\u0001\u001a\u00020(2\t\b\u0002\u0010F\u001a\u00030\u0089\u0001H\u0004J/\u0010\u008a\u0001\u001a\u00030\u008b\u00012\b\b\u0002\u0010E\u001a\u00020.2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020L0=H\u0004J\u0019\u0010\u008d\u0001\u001a\u00020*2\u0006\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0004J\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\n\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0004J\u0012\u0010\u0092\u0001\u001a\u00030\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010P\u001a\u00030\u0097\u0001J\u000f\u0010\u0098\u0001\u001a\u00020?2\u0006\u0010P\u001a\u00020?J\u000f\u0010\u0099\u0001\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020\u001dJ\u0012\u0010\u009a\u0001\u001a\u00020(*\u0007\u0012\u0002\b\u00030\u009b\u0001H\u0002J\u001e\u0010\u009c\u0001\u001a\u00020?*\u00020.2\u0006\u00102\u001a\u0002012\u0007\u0010\u009d\u0001\u001a\u00020.H\u0004J\u000b\u0010\u009e\u0001\u001a\u00020**\u00020,J\u0016\u0010\u009f\u0001\u001a\u00020(*\u00020%2\u0006\u0010o\u001a\u00020%H\u0084\u0002J\f\u0010 \u0001\u001a\u00020(*\u00030¡\u0001J\f\u0010¢\u0001\u001a\u00020(*\u00030£\u0001J(\u0010¤\u0001\u001a\u0004\u0018\u00010,*\u00030¥\u00012\u0018\b\u0002\u0010¦\u0001\u001a\u0011\u0012\u0005\u0012\u00030§\u0001\u0012\u0006\u0012\u0004\u0018\u00010,0gJ\f\u0010¨\u0001\u001a\u00020(*\u00030©\u0001J\f\u0010ª\u0001\u001a\u00020(*\u00030\u0095\u0001J\f\u0010«\u0001\u001a\u00020(*\u00030©\u0001J\u000b\u0010¬\u0001\u001a\u00020(*\u00020\u000bJ\f\u0010\u00ad\u0001\u001a\u00020(*\u00030©\u0001J\f\u0010®\u0001\u001a\u00020(*\u00030©\u0001J\u000e\u0010¯\u0001\u001a\u00020(*\u00030©\u0001H\u0002J\u000e\u0010¯\u0001\u001a\u00020(*\u00030°\u0001H\u0002J\u000b\u0010¯\u0001\u001a\u00020(*\u00020,J\f\u0010±\u0001\u001a\u00020(*\u00030©\u0001J\u000b\u0010²\u0001\u001a\u00020.*\u00020.J\u000b\u0010³\u0001\u001a\u00020%*\u00020yJ\u000b\u0010´\u0001\u001a\u00020.*\u00020.J\r\u0010µ\u0001\u001a\u0004\u0018\u00010.*\u00020.J\r\u0010¶\u0001\u001a\u00020,*\u00020,H\u0004J\u001d\u0010·\u0001\u001a\u00020%*\u00020%2\u0006\u0010o\u001a\u00020%2\u0006\u0010Y\u001a\u00020(H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006¸\u0001"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Lorg/jetbrains/kotlin/ir/visitors/IrElementTransformerVoid;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "_composableIrClass", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "_composerIrClass", "builtIns", "Lorg/jetbrains/kotlin/ir/IrBuiltIns;", "getBuiltIns", "()Lorg/jetbrains/kotlin/ir/IrBuiltIns;", "composableIrClass", "getComposableIrClass", "()Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "composerIrClass", "getComposerIrClass", "getContext", "()Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "getMetrics", "()Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "getSymbolRemapper", "()Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "unsafeCoerceIntrinsic", "Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "getUnsafeCoerceIntrinsic$annotations", "()V", "getUnsafeCoerceIntrinsic", "()Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "unsafeCoerceIntrinsic$delegate", "Lkotlin/Lazy;", "bitMask", "", "values", "", "", "coerceInlineClasses", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrCallImpl;", "argument", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "from", "Lorg/jetbrains/kotlin/ir/types/IrType;", TypedValues.TransitionType.S_TO, "dexSafeName", "Lorg/jetbrains/kotlin/name/Name;", "name", "getTopLevelClass", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "classId", "Lorg/jetbrains/kotlin/name/ClassId;", "getTopLevelClassOrNull", "getTopLevelFunction", "callableId", "Lorg/jetbrains/kotlin/name/CallableId;", "getTopLevelFunctionOrNull", "getTopLevelFunctions", "", "getTopLevelPropertyGetter", "Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;", "irAnd", "lhs", "rhs", "irAndAnd", "irBlock", "type", "origin", "Lorg/jetbrains/kotlin/ir/expressions/IrStatementOrigin;", "statements", "Lorg/jetbrains/kotlin/ir/IrStatement;", "irBooleanOr", "irBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrBranch;", "condition", "result", "irCall", SentryStackFrame.JsonKeys.SYMBOL, "dispatchReceiver", "extensionReceiver", "args", "", "(Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;Lorg/jetbrains/kotlin/ir/expressions/IrStatementOrigin;Lorg/jetbrains/kotlin/ir/expressions/IrExpression;Lorg/jetbrains/kotlin/ir/expressions/IrExpression;[Lorg/jetbrains/kotlin/ir/expressions/IrExpression;)Lorg/jetbrains/kotlin/ir/expressions/impl/IrCallImpl;", "irComposite", "irConst", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrConstImpl;", "value", "Lorg/jetbrains/kotlin/ir/expressions/IrConst;", "", "", "irElseBranch", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrElseBranchImpl;", "expression", "startOffset", "endOffset", "irEqual", "irForLoop", "elementType", "subject", "loopBody", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/ir/declarations/IrValueDeclaration;", "irGet", "variable", "Lorg/jetbrains/kotlin/ir/symbols/IrValueSymbol;", "irGetBit", "param", "Landroidx/compose/compiler/plugins/kotlin/lower/IrDefaultBitMaskValue;", FirebaseAnalytics.Param.INDEX, "irGreater", "irIf", TtmlNode.TAG_BODY, "irIfThenElse", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrIfThenElseImpl;", "thenPart", "elsePart", "irLambdaExpression", "returnType", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "", "irNot", "irNotEqual", "irNull", "", "irOr", "irOrOr", "irReturn", TypedValues.AttributesType.S_TARGET, "Lorg/jetbrains/kotlin/ir/symbols/IrReturnTargetSymbol;", "irSet", "irTemporary", "Lorg/jetbrains/kotlin/ir/declarations/impl/IrVariableImpl;", "irType", "isVar", "Lorg/jetbrains/kotlin/ir/declarations/IrDeclarationOrigin;", "irWhen", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrWhenImpl;", "branches", "irXor", "makeStabilityField", "Lorg/jetbrains/kotlin/ir/declarations/IrField;", "makeStabilityProp", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "metricsFor", "Landroidx/compose/compiler/plugins/kotlin/FunctionMetrics;", SentryStackFrame.JsonKeys.FUNCTION, "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "referenceConstructor", "Lorg/jetbrains/kotlin/ir/symbols/IrConstructorSymbol;", "referenceFunction", "referenceSimpleFunction", "areAllArgumentsStatic", "Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;", "binaryOperator", "paramType", "coerceToUnboxed", "get", "hasComposableAnnotation", "Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;", "hasDefaultValueSafe", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "irStableExpression", "Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "resolve", "Lorg/jetbrains/kotlin/ir/declarations/IrTypeParameter;", "isComposableCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "isComposableDelegatedAccessor", "isComposableLambdaInvoke", "isComposableSingletonClass", "isComposableSingletonGetter", "isInvoke", "isStatic", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "isSyntheticComposableCall", "replaceArgumentsWithStarProjections", "sourceKey", "unboxInlineClass", "unboxType", "unboxValueIfInline", "withBit", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class AbstractComposeLowering extends IrElementTransformerVoid implements ModuleLoweringPass {
    private final IrClass _composableIrClass;
    private final IrClass _composerIrClass;
    private final IrBuiltIns builtIns;
    private final IrPluginContext context;
    private final ModuleMetrics metrics;
    private final DeepCopySymbolRemapper symbolRemapper;
    private final Lazy unsafeCoerceIntrinsic$delegate;

    private static /* synthetic */ void getUnsafeCoerceIntrinsic$annotations() {
    }

    private final int withBit(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : i & (~(1 << i2));
    }

    protected final boolean get(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    public final IrPluginContext getContext() {
        return this.context;
    }

    public final DeepCopySymbolRemapper getSymbolRemapper() {
        return this.symbolRemapper;
    }

    public final ModuleMetrics getMetrics() {
        return this.metrics;
    }

    public AbstractComposeLowering(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics) {
        IrClass owner;
        IrClass owner2;
        this.context = irPluginContext;
        this.symbolRemapper = deepCopySymbolRemapper;
        this.metrics = moduleMetrics;
        this.builtIns = irPluginContext.getIrBuiltIns();
        IrClassSymbol referenceClass = irPluginContext.referenceClass(ComposeClassIds.INSTANCE.getComposer());
        if (referenceClass == null || (owner = referenceClass.getOwner()) == null) {
            throw new IllegalStateException("Cannot find the Composer class in the classpath".toString());
        }
        this._composerIrClass = owner;
        IrClassSymbol referenceClass2 = irPluginContext.referenceClass(ComposeClassIds.INSTANCE.getComposable());
        if (referenceClass2 == null || (owner2 = referenceClass2.getOwner()) == null) {
            throw new IllegalStateException("Cannot find the Composable annotation class in the classpath".toString());
        }
        this._composableIrClass = owner2;
        this.unsafeCoerceIntrinsic$delegate = LazyKt.lazy(new Function0<IrSimpleFunctionSymbol>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering$unsafeCoerceIntrinsic$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrSimpleFunctionSymbol invoke() {
                if (JvmPlatformKt.isJvm(AbstractComposeLowering.this.getContext().getPlatform())) {
                    IrFactory irFactory = AbstractComposeLowering.this.getContext().getIrFactory();
                    IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
                    irFunctionBuilder.setName(Name.special("<unsafe-coerce>"));
                    irFunctionBuilder.setOrigin(IrDeclarationOrigin.IR_BUILTINS_STUB.INSTANCE);
                    IrFunction buildFunction = DeclarationBuildersKt.buildFunction(irFactory, irFunctionBuilder);
                    AbstractComposeLowering abstractComposeLowering = AbstractComposeLowering.this;
                    buildFunction.setParent(IrExternalPackageFragmentImpl.Companion.createEmptyExternalPackageFragment(abstractComposeLowering.getContext().getModuleDescriptor(), new FqName("kotlin.jvm.internal")));
                    IrTypeParametersContainer irTypeParametersContainer = (IrTypeParametersContainer) buildFunction;
                    IrTypeParameter addTypeParameter$default = DeclarationBuildersKt.addTypeParameter$default(irTypeParametersContainer, ExifInterface.GPS_DIRECTION_TRUE, abstractComposeLowering.getContext().getIrBuiltIns().getAnyNType(), (Variance) null, 4, (Object) null);
                    IrTypeParameter addTypeParameter$default2 = DeclarationBuildersKt.addTypeParameter$default(irTypeParametersContainer, "R", abstractComposeLowering.getContext().getIrBuiltIns().getAnyNType(), (Variance) null, 4, (Object) null);
                    DeclarationBuildersKt.addValueParameter$default(buildFunction, "v", IrTypesKt.getDefaultType(addTypeParameter$default), (IrDeclarationOrigin) null, 4, (Object) null);
                    buildFunction.setReturnType(IrTypesKt.getDefaultType(addTypeParameter$default2));
                    return buildFunction.getSymbol();
                }
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrBuiltIns getBuiltIns() {
        return this.builtIns;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrClass getComposerIrClass() {
        return this.symbolRemapper.getReferencedClass(this._composerIrClass.getSymbol()).getOwner();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrClass getComposableIrClass() {
        return this.symbolRemapper.getReferencedClass(this._composableIrClass.getSymbol()).getOwner();
    }

    public final IrFunctionSymbol referenceFunction(IrFunctionSymbol irFunctionSymbol) {
        return this.symbolRemapper.getReferencedFunction(irFunctionSymbol);
    }

    public final IrSimpleFunctionSymbol referenceSimpleFunction(IrSimpleFunctionSymbol irSimpleFunctionSymbol) {
        return this.symbolRemapper.getReferencedSimpleFunction(irSimpleFunctionSymbol);
    }

    public final IrConstructorSymbol referenceConstructor(IrConstructorSymbol irConstructorSymbol) {
        return this.symbolRemapper.getReferencedConstructor(irConstructorSymbol);
    }

    public final IrClassSymbol getTopLevelClass(ClassId classId) {
        IrClassSymbol topLevelClassOrNull = getTopLevelClassOrNull(classId);
        if (topLevelClassOrNull != null) {
            return topLevelClassOrNull;
        }
        FqName asSingleFqName = classId.asSingleFqName();
        throw new IllegalStateException(("Class not found in the classpath: " + asSingleFqName).toString());
    }

    public final IrClassSymbol getTopLevelClassOrNull(ClassId classId) {
        return this.context.referenceClass(classId);
    }

    public final IrSimpleFunctionSymbol getTopLevelFunction(CallableId callableId) {
        IrSimpleFunctionSymbol topLevelFunctionOrNull = getTopLevelFunctionOrNull(callableId);
        if (topLevelFunctionOrNull != null) {
            return topLevelFunctionOrNull;
        }
        FqName asSingleFqName = callableId.asSingleFqName();
        throw new IllegalStateException(("Function not found in the classpath: " + asSingleFqName).toString());
    }

    public final IrSimpleFunctionSymbol getTopLevelFunctionOrNull(CallableId callableId) {
        return (IrSimpleFunctionSymbol) CollectionsKt.firstOrNull(this.context.referenceFunctions(callableId));
    }

    public final List<IrSimpleFunctionSymbol> getTopLevelFunctions(CallableId callableId) {
        return CollectionsKt.toList(this.context.referenceFunctions(callableId));
    }

    public final IrFunctionSymbol getTopLevelPropertyGetter(CallableId callableId) {
        IrPropertySymbol irPropertySymbol = (IrPropertySymbol) CollectionsKt.firstOrNull(this.context.referenceProperties(callableId));
        if (irPropertySymbol == null) {
            FqName asSingleFqName = callableId.asSingleFqName();
            throw new IllegalStateException(("Property was not found " + asSingleFqName).toString());
        }
        DeepCopySymbolRemapper deepCopySymbolRemapper = this.symbolRemapper;
        IrSimpleFunction getter = irPropertySymbol.getOwner().getGetter();
        Intrinsics.checkNotNull(getter);
        return deepCopySymbolRemapper.getReferencedFunction(getter.getSymbol());
    }

    public final FunctionMetrics metricsFor(IrFunction irFunction) {
        IrAttributeContainer irAttributeContainer = irFunction instanceof IrAttributeContainer ? (IrAttributeContainer) irFunction : null;
        if (irAttributeContainer != null) {
            FunctionMetrics functionMetrics = (FunctionMetrics) WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getFUNCTION_METRICS(), irAttributeContainer);
            if (functionMetrics == null) {
                functionMetrics = this.metrics.makeFunctionMetrics(irFunction);
                WeakBindingTraceKt.getIrTrace(this.context).record(ComposeWritableSlices.INSTANCE.getFUNCTION_METRICS(), irAttributeContainer, functionMetrics);
            }
            if (functionMetrics != null) {
                return functionMetrics;
            }
        }
        return this.metrics.makeFunctionMetrics(irFunction);
    }

    public final IrType unboxInlineClass(IrType irType) {
        IrType unboxType = unboxType(irType);
        return unboxType == null ? irType : unboxType;
    }

    public final IrType replaceArgumentsWithStarProjections(IrType irType) {
        if (irType instanceof IrSimpleType) {
            IrSimpleType irSimpleType = (IrSimpleType) irType;
            IrClassifierSymbol classifier = irSimpleType.getClassifier();
            boolean isMarkedNullable = IrTypePredicatesKt.isMarkedNullable(irSimpleType);
            int size = irSimpleType.getArguments().size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(IrStarProjectionImpl.INSTANCE);
            }
            return new IrSimpleTypeImpl(classifier, isMarkedNullable, arrayList, irType.getAnnotations(), irSimpleType.getAbbreviation());
        }
        return irType;
    }

    public final boolean hasDefaultValueSafe(IrValueParameter irValueParameter) {
        return DFS.ifAny(CollectionsKt.listOf(irValueParameter), new DFS.Neighbors() { // from class: androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering$$ExternalSyntheticLambda0
            public final Iterable getNeighbors(Object obj) {
                Iterable hasDefaultValueSafe$lambda$5;
                hasDefaultValueSafe$lambda$5 = AbstractComposeLowering.hasDefaultValueSafe$lambda$5((IrValueParameter) obj);
                return hasDefaultValueSafe$lambda$5;
            }
        }, new Function1<IrValueParameter, Boolean>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering$hasDefaultValueSafe$2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(IrValueParameter irValueParameter2) {
                return Boolean.valueOf(irValueParameter2.getDefaultValue() != null);
            }
        }).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable hasDefaultValueSafe$lambda$5(IrValueParameter irValueParameter) {
        List overriddenSymbols;
        IrSimpleFunction parent = irValueParameter.getParent();
        IrSimpleFunction irSimpleFunction = parent instanceof IrSimpleFunction ? parent : null;
        if (irSimpleFunction == null || (overriddenSymbols = irSimpleFunction.getOverriddenSymbols()) == null) {
            return CollectionsKt.emptyList();
        }
        List<IrSimpleFunctionSymbol> list = overriddenSymbols;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : list) {
            IrValueParameter irValueParameter2 = (IrValueParameter) irSimpleFunctionSymbol.getOwner().getValueParameters().get(irValueParameter.getIndex());
            irValueParameter2.setParent(irSimpleFunctionSymbol.getOwner());
            arrayList.add(irValueParameter2);
        }
        return arrayList;
    }

    public final IrType unboxType(IrType irType) {
        IrClass owner;
        InlineClassRepresentation inlineClassRepresentation;
        IrClassSymbol classOrNull = IrTypesKt.getClassOrNull(irType);
        if (classOrNull == null || (owner = classOrNull.getOwner()) == null || (inlineClassRepresentation = IrDeclarationsKt.getInlineClassRepresentation(owner)) == null || !JvmIrTypeUtilsKt.isInlineClassType(irType)) {
            return null;
        }
        IrType unboxInlineClass = unboxInlineClass((IrType) inlineClassRepresentation.getUnderlyingType());
        if (IrTypeUtilsKt.isNullable(irType)) {
            if (!IrTypeUtilsKt.isNullable(unboxInlineClass) && !IrTypePredicatesKt.isPrimitiveType$default(unboxInlineClass, false, 1, (Object) null)) {
                return IrTypesKt.makeNullable(unboxInlineClass);
            }
            return null;
        }
        return unboxInlineClass;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression unboxValueIfInline(IrExpression irExpression) {
        IrClassSymbol classOrNull;
        boolean z;
        boolean z2;
        List valueParameters;
        if (IrTypeUtilsKt.isNullable(irExpression.getType()) || (classOrNull = IrTypesKt.getClassOrNull(irExpression.getType())) == null) {
            return irExpression;
        }
        IrDeclarationContainer irDeclarationContainer = (IrClass) classOrNull.getOwner();
        if (JvmIrTypeUtilsKt.isInlineClassType(irExpression.getType())) {
            if (JvmPlatformKt.isJvm(this.context.getPlatform())) {
                return unboxValueIfInline((IrExpression) coerceInlineClasses(irExpression, irExpression.getType(), unboxInlineClass(irExpression.getType())));
            }
            IrConstructor primaryConstructor = IrUtilsKt.getPrimaryConstructor(irDeclarationContainer);
            IrValueParameter irValueParameter = (primaryConstructor == null || (valueParameters = primaryConstructor.getValueParameters()) == null) ? null : (IrValueParameter) valueParameters.get(0);
            boolean z3 = true;
            if (irValueParameter != null) {
                Iterator it = IrUtilsKt.getProperties(irDeclarationContainer).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    IrProperty irProperty = (IrProperty) it.next();
                    if (!Intrinsics.areEqual(irProperty.getName(), irValueParameter.getName()) || irProperty.getGetter() == null) {
                        z2 = false;
                        continue;
                    } else {
                        z2 = true;
                        continue;
                    }
                    if (z2) {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    z3 = false;
                }
            }
            if (z3) {
                return irExpression;
            }
            Intrinsics.checkNotNull(irValueParameter);
            IrFunctionSymbol propertyGetter = AdditionalIrUtilsKt.getPropertyGetter(irDeclarationContainer, irValueParameter.getName().getIdentifier());
            if (propertyGetter == null) {
                throw new IllegalStateException("Expected a getter".toString());
            }
            return unboxValueIfInline((IrExpression) irCall$default(this, propertyGetter, null, irExpression, null, new IrExpression[0], 10, null));
        }
        return irExpression;
    }

    public final boolean hasComposableAnnotation(IrAnnotationContainer irAnnotationContainer) {
        return IrUtilsKt.hasAnnotation(irAnnotationContainer, ComposeFqNames.INSTANCE.getComposable());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInvoke(org.jetbrains.kotlin.ir.expressions.IrCall r4) {
        /*
            r3 = this;
            org.jetbrains.kotlin.ir.expressions.IrStatementOrigin r0 = r4.getOrigin()
            org.jetbrains.kotlin.ir.expressions.IrStatementOrigin$INVOKE r1 = org.jetbrains.kotlin.ir.expressions.IrStatementOrigin.INVOKE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 1
            if (r0 == 0) goto Le
            return r1
        Le:
            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r4 = r4.getSymbol()
            org.jetbrains.kotlin.ir.declarations.IrFunction r4 = r4.getOwner()
            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r4 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r4
            org.jetbrains.kotlin.name.Name r0 = r4.getName()
            org.jetbrains.kotlin.name.Name r2 = org.jetbrains.kotlin.util.OperatorNameConventions.INVOKE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r2 = 0
            if (r0 == 0) goto L47
            org.jetbrains.kotlin.ir.declarations.IrDeclaration r4 = (org.jetbrains.kotlin.ir.declarations.IrDeclaration) r4
            org.jetbrains.kotlin.ir.declarations.IrClass r4 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getParentClassOrNull(r4)
            if (r4 == 0) goto L43
            org.jetbrains.kotlin.ir.types.IrSimpleType r4 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getDefaultType(r4)
            if (r4 == 0) goto L43
            org.jetbrains.kotlin.ir.types.IrType r4 = (org.jetbrains.kotlin.ir.types.IrType) r4
            boolean r0 = org.jetbrains.kotlin.ir.util.IrTypeUtilsKt.isFunction(r4)
            if (r0 != 0) goto L41
            boolean r4 = androidx.compose.compiler.plugins.kotlin.lower.IrInlineReferenceLocatorKt.isSyntheticComposableFunction(r4)
            if (r4 == 0) goto L43
        L41:
            r4 = r1
            goto L44
        L43:
            r4 = r2
        L44:
            if (r4 == 0) goto L47
            goto L48
        L47:
            r1 = r2
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering.isInvoke(org.jetbrains.kotlin.ir.expressions.IrCall):boolean");
    }

    public final boolean isComposableCall(IrCall irCall) {
        return hasComposableAnnotation((IrAnnotationContainer) irCall.getSymbol().getOwner()) || isComposableLambdaInvoke(irCall);
    }

    public final boolean isSyntheticComposableCall(IrCall irCall) {
        return Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getIS_SYNTHETIC_COMPOSABLE_CALL(), (IrAttributeContainer) irCall), (Object) true);
    }

    public final boolean isComposableLambdaInvoke(IrCall irCall) {
        IrType type;
        if (isInvoke(irCall)) {
            IrExpression dispatchReceiver = irCall.getDispatchReceiver();
            if (dispatchReceiver != null) {
                IrAttributeContainer attributeOwnerId = dispatchReceiver.getAttributeOwnerId();
                r0 = attributeOwnerId instanceof IrExpression ? (IrExpression) attributeOwnerId : null;
                if (r0 != null) {
                    dispatchReceiver = r0;
                }
                r0 = dispatchReceiver;
            }
            if (r0 == null || (type = r0.getType()) == null) {
                return false;
            }
            return hasComposableAnnotation((IrAnnotationContainer) type) || IrInlineReferenceLocatorKt.isSyntheticComposableFunction(type);
        }
        return false;
    }

    public final boolean isComposableSingletonGetter(IrCall irCall) {
        return Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getIS_COMPOSABLE_SINGLETON(), (IrAttributeContainer) irCall), (Object) true);
    }

    public final boolean isComposableSingletonClass(IrClass irClass) {
        return Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getIS_COMPOSABLE_SINGLETON_CLASS(), (IrAttributeContainer) irClass), (Object) true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IrExpression irStableExpression$default(AbstractComposeLowering abstractComposeLowering, Stability stability, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function1 = new Function1() { // from class: androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering$irStableExpression$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Void invoke(IrTypeParameter irTypeParameter) {
                        return null;
                    }
                };
            }
            return abstractComposeLowering.irStableExpression(stability, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irStableExpression");
    }

    public final IrExpression irStableExpression(Stability stability, Function1<? super IrTypeParameter, ? extends IrExpression> function1) {
        if (stability instanceof Stability.Combined) {
            Stability.Combined combined = (Stability.Combined) stability;
            ArrayList arrayList = new ArrayList();
            for (Stability stability2 : combined.getElements()) {
                IrExpression irStableExpression = irStableExpression(stability2, function1);
                if (irStableExpression != null) {
                    arrayList.add(irStableExpression);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() != combined.getElements().size()) {
                return null;
            }
            if (arrayList2.isEmpty()) {
                return irConst(StabilityBits.STABLE.bitsForSlot(0));
            }
            if (arrayList2.size() == 1) {
                return (IrExpression) CollectionsKt.first((List<? extends Object>) arrayList2);
            }
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object obj = it.next();
            while (it.hasNext()) {
                obj = (IrExpression) irOr((IrExpression) obj, (IrExpression) it.next());
            }
            return (IrExpression) obj;
        } else if (stability instanceof Stability.Certain) {
            return (IrExpression) (((Stability.Certain) stability).getStable() ? irConst(StabilityBits.STABLE.bitsForSlot(0)) : null);
        } else if (stability instanceof Stability.Parameter) {
            return function1.invoke(((Stability.Parameter) stability).getParameter());
        } else {
            if (stability instanceof Stability.Runtime) {
                IrField makeStabilityField = makeStabilityField();
                makeStabilityField.setParent(((Stability.Runtime) stability).getDeclaration());
                return new IrGetFieldImpl(-1, -1, makeStabilityField.getSymbol(), makeStabilityField.getType(), (IrStatementOrigin) null, (IrClassSymbol) null, 48, (DefaultConstructorMarker) null);
            } else if (stability instanceof Stability.Unknown) {
                return null;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irGetBit(IrDefaultBitMaskValue irDefaultBitMaskValue, int i) {
        return irNotEqual(irDefaultBitMaskValue.irIsolateBitAtIndex(i), (IrExpression) irConst(0));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irSet(IrValueDeclaration irValueDeclaration, IrExpression irExpression) {
        return new IrSetValueImpl(-1, -1, this.context.getIrBuiltIns().getUnitType(), irValueDeclaration.getSymbol(), irExpression, (IrStatementOrigin) null);
    }

    public static /* synthetic */ IrCallImpl irCall$default(AbstractComposeLowering abstractComposeLowering, IrFunctionSymbol irFunctionSymbol, IrStatementOrigin irStatementOrigin, IrExpression irExpression, IrExpression irExpression2, IrExpression[] irExpressionArr, int i, Object obj) {
        if (obj == null) {
            return abstractComposeLowering.irCall(irFunctionSymbol, (i & 2) != 0 ? null : irStatementOrigin, (i & 4) != 0 ? null : irExpression, (i & 8) != 0 ? null : irExpression2, irExpressionArr);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irCall");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irCall(IrFunctionSymbol irFunctionSymbol, IrStatementOrigin irStatementOrigin, IrExpression irExpression, IrExpression irExpression2, IrExpression... irExpressionArr) {
        IrType returnType = irFunctionSymbol.getOwner().getReturnType();
        Intrinsics.checkNotNull(irFunctionSymbol, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol");
        IrSimpleFunctionSymbol irSimpleFunctionSymbol = (IrSimpleFunctionSymbol) irFunctionSymbol;
        IrCallImpl irCallImpl = new IrCallImpl(-1, -1, returnType, irSimpleFunctionSymbol, irSimpleFunctionSymbol.getOwner().getTypeParameters().size(), irSimpleFunctionSymbol.getOwner().getValueParameters().size(), irStatementOrigin, (IrClassSymbol) null, 128, (DefaultConstructorMarker) null);
        if (irExpression != null) {
            irCallImpl.setDispatchReceiver(irExpression);
        }
        if (irExpression2 != null) {
            irCallImpl.setExtensionReceiver(irExpression2);
        }
        int length = irExpressionArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            irCallImpl.putValueArgument(i2, irExpressionArr[i]);
            i++;
            i2++;
        }
        return irCallImpl;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrFunctionSymbol binaryOperator(IrType irType, Name name, IrType irType2) {
        return this.context.getSymbols().getBinaryOperator(name, irType, irType2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irAnd(IrExpression irExpression, IrExpression irExpression2) {
        return irCall(binaryOperator(irExpression.getType(), OperatorNameConventions.AND, irExpression2.getType()), null, irExpression, null, irExpression2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irOr(IrExpression irExpression, IrExpression irExpression2) {
        IrType intType = this.context.getIrBuiltIns().getIntType();
        return irCall(binaryOperator(intType, OperatorNameConventions.OR, intType), null, irExpression, null, irExpression2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irBooleanOr(IrExpression irExpression, IrExpression irExpression2) {
        IrType booleanType = this.context.getIrBuiltIns().getBooleanType();
        return irCall(binaryOperator(booleanType, OperatorNameConventions.OR, booleanType), null, irExpression, null, irExpression2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irOrOr(IrExpression irExpression, IrExpression irExpression2) {
        return new IrWhenImpl(-1, -1, this.context.getIrBuiltIns().getBooleanType(), IrStatementOrigin.OROR.INSTANCE, CollectionsKt.listOf((Object[]) new IrBranch[]{new IrBranchImpl(-1, -1, irExpression, irConst(true)), new IrElseBranchImpl(-1, -1, irConst(true), irExpression2)}));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irAndAnd(IrExpression irExpression, IrExpression irExpression2) {
        return new IrWhenImpl(-1, -1, this.context.getIrBuiltIns().getBooleanType(), IrStatementOrigin.ANDAND.INSTANCE, CollectionsKt.listOf((Object[]) new IrBranch[]{new IrBranchImpl(-1, -1, irExpression, irExpression2), new IrElseBranchImpl(-1, -1, irConst(true), irConst(false))}));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irXor(IrExpression irExpression, IrExpression irExpression2) {
        IrType intType = this.context.getIrBuiltIns().getIntType();
        return irCall(binaryOperator(intType, OperatorNameConventions.XOR, intType), null, irExpression, null, irExpression2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrCallImpl irGreater(IrExpression irExpression, IrExpression irExpression2) {
        IrSimpleFunctionSymbol irSimpleFunctionSymbol = (IrSimpleFunctionSymbol) this.context.getIrBuiltIns().getGreaterFunByOperandType().get(IrTypesKt.getClassifierOrFail(this.context.getIrBuiltIns().getIntType()));
        Intrinsics.checkNotNull(irSimpleFunctionSymbol);
        return irCall((IrFunctionSymbol) irSimpleFunctionSymbol, (IrStatementOrigin) IrStatementOrigin.GT.INSTANCE, null, null, irExpression, irExpression2);
    }

    public static /* synthetic */ IrExpression irReturn$default(AbstractComposeLowering abstractComposeLowering, IrReturnTargetSymbol irReturnTargetSymbol, IrExpression irExpression, IrType irType, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                irType = irExpression.getType();
            }
            return abstractComposeLowering.irReturn(irReturnTargetSymbol, irExpression, irType);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irReturn");
    }

    protected final IrExpression irReturn(IrReturnTargetSymbol irReturnTargetSymbol, IrExpression irExpression, IrType irType) {
        return new IrReturnImpl(-1, -1, irType, irReturnTargetSymbol, irExpression);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irEqual(IrExpression irExpression, IrExpression irExpression2) {
        return irCall((IrFunctionSymbol) this.context.getIrBuiltIns().getEqeqeqSymbol(), null, null, null, irExpression, irExpression2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irNot(IrExpression irExpression) {
        return irCall$default(this, this.context.getIrBuiltIns().getBooleanNotSymbol(), null, irExpression, null, new IrExpression[0], 10, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irNotEqual(IrExpression irExpression, IrExpression irExpression2) {
        return irNot(irEqual(irExpression, irExpression2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrConst<Integer> irConst(int i) {
        return new IrConstImpl<>(-1, -1, this.context.getIrBuiltIns().getIntType(), IrConstKind.Int.INSTANCE, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrConst<Long> irConst(long j) {
        return new IrConstImpl<>(-1, -1, this.context.getIrBuiltIns().getLongType(), IrConstKind.Long.INSTANCE, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrConst<String> irConst(String str) {
        return new IrConstImpl<>(-1, -1, this.context.getIrBuiltIns().getStringType(), IrConstKind.String.INSTANCE, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrConstImpl<Boolean> irConst(boolean z) {
        return new IrConstImpl<>(-1, -1, this.context.getIrBuiltIns().getBooleanType(), IrConstKind.Boolean.INSTANCE, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrConstImpl irNull() {
        return new IrConstImpl(-1, -1, this.context.getIrBuiltIns().getAnyNType(), IrConstKind.Null.INSTANCE, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public final IrStatement irForLoop(IrType irType, IrExpression irExpression, Function1<? super IrValueDeclaration, ? extends IrExpression> function1) {
        IrType defaultType;
        IrClassSymbol classOrNull = IrTypesKt.getClassOrNull(irExpression.getType());
        Intrinsics.checkNotNull(classOrNull);
        IrSimpleFunction irSimpleFunction = null;
        Object obj = null;
        boolean z = false;
        for (Object obj2 : IrUtilsKt.getFunctions(classOrNull.getOwner())) {
            if (Intrinsics.areEqual(((IrSimpleFunction) obj2).getName().asString(), "iterator")) {
                if (z) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                obj = obj2;
                z = true;
            }
        }
        if (z) {
            IrSimpleFunction irSimpleFunction2 = (IrSimpleFunction) obj;
            IrClassifierSymbol classOrNull2 = IrTypesKt.getClassOrNull(irSimpleFunction2.getReturnType());
            Intrinsics.checkNotNull(classOrNull2);
            if (!classOrNull2.getOwner().getTypeParameters().isEmpty()) {
                defaultType = (IrType) IrTypesKt.typeWith(classOrNull2, new IrType[]{irType});
            } else {
                defaultType = IrTypesKt.getDefaultType(classOrNull2);
            }
            Object obj3 = null;
            boolean z2 = false;
            for (Object obj4 : IrUtilsKt.getFunctions(classOrNull2.getOwner())) {
                if (Intrinsics.areEqual(((IrSimpleFunction) obj4).getName().asString(), "next")) {
                    if (z2) {
                        throw new IllegalArgumentException("Sequence contains more than one matching element.");
                    }
                    z2 = true;
                    obj3 = obj4;
                }
            }
            if (z2) {
                IrSimpleFunction irSimpleFunction3 = (IrSimpleFunction) obj3;
                boolean z3 = false;
                for (Object obj5 : IrUtilsKt.getFunctions(classOrNull2.getOwner())) {
                    if (Intrinsics.areEqual(((IrSimpleFunction) obj5).getName().asString(), "hasNext")) {
                        if (z3) {
                            throw new IllegalArgumentException("Sequence contains more than one matching element.");
                        }
                        z3 = true;
                        irSimpleFunction = obj5;
                    }
                }
                if (z3) {
                    IrCallImpl irCallImpl = new IrCallImpl(-1, -1, defaultType, irSimpleFunction2.getSymbol(), irSimpleFunction2.getSymbol().getOwner().getTypeParameters().size(), irSimpleFunction2.getSymbol().getOwner().getValueParameters().size(), IrStatementOrigin.FOR_LOOP_ITERATOR.INSTANCE, (IrClassSymbol) null, 128, (DefaultConstructorMarker) null);
                    irCallImpl.setDispatchReceiver(irExpression);
                    IrElement irTemporary = irTemporary((IrExpression) irCallImpl, "tmp0_iterator", defaultType, false, (IrDeclarationOrigin) IrDeclarationOrigin.FOR_LOOP_ITERATOR.INSTANCE);
                    IrType unitType = this.builtIns.getUnitType();
                    IrStatementOrigin irStatementOrigin = (IrStatementOrigin) IrStatementOrigin.FOR_LOOP.INSTANCE;
                    IrWhileLoopImpl irWhileLoopImpl = new IrWhileLoopImpl(-1, -1, this.builtIns.getUnitType(), IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE);
                    IrCallImpl irCallImpl2 = new IrCallImpl(-1, -1, irType, irSimpleFunction3.getSymbol(), irSimpleFunction3.getSymbol().getOwner().getTypeParameters().size(), irSimpleFunction3.getSymbol().getOwner().getValueParameters().size(), IrStatementOrigin.FOR_LOOP_NEXT.INSTANCE, (IrClassSymbol) null, 128, (DefaultConstructorMarker) null);
                    IrValueDeclaration irValueDeclaration = (IrValueDeclaration) irTemporary;
                    irCallImpl2.setDispatchReceiver(irGet(irValueDeclaration));
                    IrElement irTemporary2 = irTemporary((IrExpression) irCallImpl2, "value", irType, false, (IrDeclarationOrigin) IrDeclarationOrigin.FOR_LOOP_VARIABLE.INSTANCE);
                    irWhileLoopImpl.setCondition(irCall$default(this, irSimpleFunction.getSymbol(), IrStatementOrigin.FOR_LOOP_HAS_NEXT.INSTANCE, irGet(irValueDeclaration), null, new IrExpression[0], 8, null));
                    irWhileLoopImpl.setBody(irBlock(this.builtIns.getUnitType(), (IrStatementOrigin) IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE, CollectionsKt.listOf((Object[]) new IrElement[]{irTemporary2, function1.invoke(irTemporary2)})));
                    Unit unit = Unit.INSTANCE;
                    return irBlock(unitType, irStatementOrigin, CollectionsKt.listOf((Object[]) new IrElement[]{irTemporary, irWhileLoopImpl}));
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static /* synthetic */ IrVariableImpl irTemporary$default(AbstractComposeLowering abstractComposeLowering, IrExpression irExpression, String str, IrType irType, boolean z, IrDeclarationOrigin irDeclarationOrigin, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                irType = irExpression.getType();
            }
            IrType irType2 = irType;
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                irDeclarationOrigin = (IrDeclarationOrigin) IrDeclarationOrigin.IR_TEMPORARY_VARIABLE.INSTANCE;
            }
            return abstractComposeLowering.irTemporary(irExpression, str, irType2, z2, irDeclarationOrigin);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irTemporary");
    }

    protected final IrVariableImpl irTemporary(IrExpression irExpression, String str, IrType irType, boolean z, IrDeclarationOrigin irDeclarationOrigin) {
        IrVariableImpl irVariableImpl = new IrVariableImpl(irExpression.getStartOffset(), irExpression.getEndOffset(), irDeclarationOrigin, new IrVariableSymbolImpl((VariableDescriptor) null, 1, (DefaultConstructorMarker) null), Name.identifier(str), irType, z, false, false);
        irVariableImpl.setInitializer(irExpression);
        return irVariableImpl;
    }

    protected final IrExpression irGet(IrType irType, IrValueSymbol irValueSymbol) {
        return new IrGetValueImpl(-1, -1, irType, irValueSymbol, (IrStatementOrigin) null, 16, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irGet(IrValueDeclaration irValueDeclaration) {
        return irGet(irValueDeclaration.getType(), irValueDeclaration.getSymbol());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irIf(IrExpression irExpression, IrExpression irExpression2) {
        IrExpression irIfThenElseImpl = new IrIfThenElseImpl(-1, -1, this.context.getIrBuiltIns().getUnitType(), IrStatementOrigin.IF.INSTANCE);
        irIfThenElseImpl.getBranches().add(new IrBranchImpl(irExpression, irExpression2));
        return irIfThenElseImpl;
    }

    public static /* synthetic */ IrIfThenElseImpl irIfThenElse$default(AbstractComposeLowering abstractComposeLowering, IrType irType, IrExpression irExpression, IrExpression irExpression2, IrExpression irExpression3, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 1) != 0) {
                irType = abstractComposeLowering.context.getIrBuiltIns().getUnitType();
            }
            return abstractComposeLowering.irIfThenElse(irType, irExpression, irExpression2, irExpression3, (i3 & 16) != 0 ? -1 : i, (i3 & 32) != 0 ? -1 : i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irIfThenElse");
    }

    protected final IrIfThenElseImpl irIfThenElse(IrType irType, IrExpression irExpression, IrExpression irExpression2, IrExpression irExpression3, int i, int i2) {
        IrIfThenElseImpl irIfThenElseImpl = new IrIfThenElseImpl(i, i2, irType, IrStatementOrigin.IF.INSTANCE);
        irIfThenElseImpl.getBranches().add(new IrBranchImpl(i, i2, irExpression, irExpression2));
        irIfThenElseImpl.getBranches().add(irElseBranch(irExpression3, i, i2));
        return irIfThenElseImpl;
    }

    public static /* synthetic */ IrWhenImpl irWhen$default(AbstractComposeLowering abstractComposeLowering, IrType irType, IrStatementOrigin irStatementOrigin, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                irType = abstractComposeLowering.context.getIrBuiltIns().getUnitType();
            }
            if ((i & 2) != 0) {
                irStatementOrigin = null;
            }
            return abstractComposeLowering.irWhen(irType, irStatementOrigin, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irWhen");
    }

    protected final IrWhenImpl irWhen(IrType irType, IrStatementOrigin irStatementOrigin, List<? extends IrBranch> list) {
        return new IrWhenImpl(-1, -1, irType, irStatementOrigin, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrBranch irBranch(IrExpression irExpression, IrExpression irExpression2) {
        return new IrBranchImpl(irExpression, irExpression2);
    }

    public static /* synthetic */ IrElseBranchImpl irElseBranch$default(AbstractComposeLowering abstractComposeLowering, IrExpression irExpression, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = -1;
            }
            if ((i3 & 4) != 0) {
                i2 = -1;
            }
            return abstractComposeLowering.irElseBranch(irExpression, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irElseBranch");
    }

    protected final IrElseBranchImpl irElseBranch(IrExpression irExpression, int i, int i2) {
        return new IrElseBranchImpl(i, i2, irConst(true), irExpression);
    }

    public static /* synthetic */ IrExpression irBlock$default(AbstractComposeLowering abstractComposeLowering, IrType irType, IrStatementOrigin irStatementOrigin, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                irType = abstractComposeLowering.context.getIrBuiltIns().getUnitType();
            }
            if ((i & 2) != 0) {
                irStatementOrigin = null;
            }
            return abstractComposeLowering.irBlock(irType, irStatementOrigin, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irBlock");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irBlock(IrType irType, IrStatementOrigin irStatementOrigin, List<? extends IrStatement> list) {
        return new IrBlockImpl(-1, -1, irType, irStatementOrigin, list);
    }

    public static /* synthetic */ IrExpression irComposite$default(AbstractComposeLowering abstractComposeLowering, IrType irType, IrStatementOrigin irStatementOrigin, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                irType = abstractComposeLowering.context.getIrBuiltIns().getUnitType();
            }
            if ((i & 2) != 0) {
                irStatementOrigin = null;
            }
            return abstractComposeLowering.irComposite(irType, irStatementOrigin, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: irComposite");
    }

    protected final IrExpression irComposite(IrType irType, IrStatementOrigin irStatementOrigin, List<? extends IrStatement> list) {
        return new IrCompositeImpl(-1, -1, irType, irStatementOrigin, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrExpression irLambdaExpression(int i, int i2, IrType irType, Function1<? super IrSimpleFunction, Unit> function1) {
        IrFactory irFactory = this.context.getIrFactory();
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        irFunctionBuilder.setStartOffset(-2);
        irFunctionBuilder.setEndOffset(-2);
        irFunctionBuilder.setReturnType(irType);
        irFunctionBuilder.setOrigin(IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA.INSTANCE);
        irFunctionBuilder.setName(SpecialNames.ANONYMOUS);
        irFunctionBuilder.setVisibility(DescriptorVisibilities.LOCAL);
        IrSimpleFunction buildFunction = DeclarationBuildersKt.buildFunction(irFactory, irFunctionBuilder);
        function1.invoke(buildFunction);
        IrClassifierSymbol function = AbstractComposeLoweringKt.function(this.context, buildFunction.getValueParameters().size());
        List<IrValueParameter> valueParameters = buildFunction.getValueParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueParameters, 10));
        for (IrValueParameter irValueParameter : valueParameters) {
            arrayList.add(irValueParameter.getType());
        }
        return new IrFunctionExpressionImpl(i, i2, IrTypesKt.typeWith(function, CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOf(buildFunction.getReturnType()))), buildFunction, IrStatementOrigin.LAMBDA.INSTANCE);
    }

    public final IrField makeStabilityField() {
        IrFactory irFactory = this.context.getIrFactory();
        IrFieldBuilder irFieldBuilder = new IrFieldBuilder();
        irFieldBuilder.setStartOffset(-2);
        irFieldBuilder.setEndOffset(-2);
        irFieldBuilder.setName(KtxNameConventions.INSTANCE.getSTABILITY_FLAG());
        irFieldBuilder.setStatic(JvmPlatformKt.isJvm(this.context.getPlatform()));
        irFieldBuilder.setFinal(true);
        irFieldBuilder.setType(this.context.getIrBuiltIns().getIntType());
        irFieldBuilder.setVisibility(DescriptorVisibilities.PUBLIC);
        return DeclarationBuildersKt.buildField(irFactory, irFieldBuilder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final IrProperty makeStabilityProp() {
        IrFactory irFactory = this.context.getIrFactory();
        IrPropertyBuilder irPropertyBuilder = new IrPropertyBuilder();
        irPropertyBuilder.setStartOffset(-2);
        irPropertyBuilder.setEndOffset(-2);
        irPropertyBuilder.setName(KtxNameConventions.INSTANCE.getSTABILITY_PROP_FLAG());
        irPropertyBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
        return DeclarationBuildersKt.buildProperty(irFactory, irPropertyBuilder);
    }

    public final boolean isStatic(IrExpression irExpression) {
        IrPropertySymbol correspondingPropertySymbol;
        IrProperty owner;
        if ((irExpression instanceof IrConst) || (irExpression instanceof IrGetEnumValue)) {
            return true;
        }
        if (irExpression instanceof IrGetObjectValue) {
            if (((IrGetObjectValue) irExpression).getSymbol().getOwner().isCompanion()) {
                return true;
            }
            return StabilityKt.knownStable(StabilityKt.stabilityOf(irExpression.getType()));
        } else if (irExpression instanceof IrConstructorCall) {
            return isStatic((IrConstructorCall) irExpression);
        } else {
            if (irExpression instanceof IrCall) {
                return isStatic((IrCall) irExpression);
            }
            if (irExpression instanceof IrGetValue) {
                IrVariable owner2 = ((IrGetValue) irExpression).getSymbol().getOwner();
                if (owner2 instanceof IrVariable) {
                    IrVariable irVariable = owner2;
                    if (!irVariable.isVar()) {
                        IrExpression initializer = irVariable.getInitializer();
                        if (initializer != null && isStatic(initializer)) {
                            return true;
                        }
                    }
                }
            } else if (irExpression instanceof IrFunctionExpression) {
                Boolean bool = (Boolean) WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getIS_STATIC_FUNCTION_EXPRESSION(), (IrAttributeContainer) irExpression);
                if (bool != null) {
                    return bool.booleanValue();
                }
            } else if ((irExpression instanceof IrGetField) && (correspondingPropertySymbol = ((IrGetField) irExpression).getSymbol().getOwner().getCorrespondingPropertySymbol()) != null && (owner = correspondingPropertySymbol.getOwner()) != null && owner.isConst()) {
                return true;
            }
            return false;
        }
    }

    private final boolean isStatic(IrConstructorCall irConstructorCall) {
        if (JvmIrTypeUtilsKt.isInlineClassType(irConstructorCall.getType())) {
            if (StabilityKt.knownStable(StabilityKt.stabilityOf(unboxInlineClass(irConstructorCall.getType())))) {
                IrExpression valueArgument = irConstructorCall.getValueArgument(0);
                return valueArgument != null && isStatic(valueArgument);
            }
            return false;
        } else if (AbstractComposeLoweringKt.hasAnnotationSafe(IrUtilsKt.getParentAsClass(irConstructorCall.getSymbol().getOwner()), ComposeFqNames.INSTANCE.getImmutable())) {
            return areAllArgumentsStatic((IrMemberAccessExpression) irConstructorCall);
        } else {
            return false;
        }
    }

    private final boolean isStatic(IrCall irCall) {
        IrPropertySymbol correspondingPropertySymbol;
        IrAnnotationContainer irAnnotationContainer;
        IrSimpleFunction owner = irCall.getSymbol().getOwner();
        FqName kotlinFqName = AdditionalIrUtilsKt.getKotlinFqName((IrDeclarationParent) owner);
        IrStatementOrigin origin = irCall.getOrigin();
        if (origin instanceof IrStatementOrigin.GET_PROPERTY) {
            IrSimpleFunction irSimpleFunction = owner instanceof IrSimpleFunction ? owner : null;
            if (irSimpleFunction == null || (correspondingPropertySymbol = irSimpleFunction.getCorrespondingPropertySymbol()) == null || (irAnnotationContainer = (IrProperty) correspondingPropertySymbol.getOwner()) == null) {
                return false;
            }
            if (irAnnotationContainer.isConst()) {
                return true;
            }
            boolean knownStable = StabilityKt.knownStable(StabilityKt.stabilityOf(irCall.getType()));
            IrExpression dispatchReceiver = irCall.getDispatchReceiver();
            boolean z = !((dispatchReceiver == null || isStatic(dispatchReceiver)) ? false : true);
            IrExpression extensionReceiver = irCall.getExtensionReceiver();
            boolean z2 = !((extensionReceiver == null || isStatic(extensionReceiver)) ? false : true);
            if (!irAnnotationContainer.isVar()) {
                IrSimpleFunction getter = irAnnotationContainer.getGetter();
                if (Intrinsics.areEqual(getter != null ? getter.getOrigin() : null, IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE) && knownStable && z && z2) {
                    return true;
                }
            }
            return (IrUtilsKt.hasAnnotation(irAnnotationContainer, ComposeFqNames.INSTANCE.getStable()) || IrUtilsKt.hasAnnotation((IrAnnotationContainer) owner, ComposeFqNames.INSTANCE.getStable())) && knownStable && z && z2;
        }
        if (origin instanceof IrStatementOrigin.PLUS ? true : origin instanceof IrStatementOrigin.MUL ? true : origin instanceof IrStatementOrigin.MINUS ? true : origin instanceof IrStatementOrigin.ANDAND ? true : origin instanceof IrStatementOrigin.OROR ? true : origin instanceof IrStatementOrigin.DIV ? true : origin instanceof IrStatementOrigin.EQ ? true : origin instanceof IrStatementOrigin.EQEQ ? true : origin instanceof IrStatementOrigin.EQEQEQ ? true : origin instanceof IrStatementOrigin.GT ? true : origin instanceof IrStatementOrigin.GTEQ ? true : origin instanceof IrStatementOrigin.LT ? true : origin instanceof IrStatementOrigin.LTEQ) {
            boolean z3 = Intrinsics.areEqual(AbstractComposeLoweringKt.topLevelName(kotlinFqName), "kotlin") || IrUtilsKt.hasAnnotation((IrAnnotationContainer) owner, ComposeFqNames.INSTANCE.getStable());
            if (StabilityKt.knownStable(StabilityKt.stabilityOf(irCall.getType())) && z3) {
                List<Pair> argumentsWithIr = IrUtilsKt.getArgumentsWithIr((IrMemberAccessExpression) irCall);
                if (!(argumentsWithIr instanceof Collection) || !argumentsWithIr.isEmpty()) {
                    for (Pair pair : argumentsWithIr) {
                        if (!isStatic((IrExpression) pair.getSecond())) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        } else if (origin == null) {
            if (Intrinsics.areEqual(kotlinFqName, ComposeFqNames.INSTANCE.getRemember())) {
                if (irCall.getValueArgumentsCount() == 3 && StabilityKt.knownStable(StabilityKt.stabilityOf(irCall.getType()))) {
                    return true;
                }
            } else if (Intrinsics.areEqual(kotlinFqName, ComposeFqNames.INSTANCE.getCache())) {
                if (irCall.getValueArgumentsCount() == 2) {
                    IrExpression valueArgument = irCall.getValueArgument(0);
                    return (valueArgument != null && IrUtilsKt.isFalseConst(valueArgument)) && StabilityKt.knownStable(StabilityKt.stabilityOf(irCall.getType()));
                }
                return false;
            } else if (Intrinsics.areEqual(kotlinFqName, ComposeFqNames.INSTANCE.getComposableLambda())) {
                return true;
            }
            if (Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getIS_COMPOSABLE_SINGLETON(), (IrAttributeContainer) irCall), (Object) true)) {
                return true;
            }
            if (KnownStableConstructs.INSTANCE.getStableFunctions().containsKey(kotlinFqName.asString()) || (IrUtilsKt.hasAnnotation(irCall.getSymbol().getOwner(), ComposeFqNames.INSTANCE.getStable()) && StabilityKt.knownStable(StabilityKt.stabilityOf(irCall.getType())))) {
                return areAllArgumentsStatic((IrMemberAccessExpression) irCall);
            }
            return false;
        } else {
            return false;
        }
    }

    private final boolean areAllArgumentsStatic(IrMemberAccessExpression<?> irMemberAccessExpression) {
        boolean isStatic;
        boolean z;
        List<Pair> argumentsWithIr = IrUtilsKt.getArgumentsWithIr(irMemberAccessExpression);
        if ((argumentsWithIr instanceof Collection) && argumentsWithIr.isEmpty()) {
            return true;
        }
        for (Pair pair : argumentsWithIr) {
            IrVararg irVararg = (IrExpression) pair.component2();
            if (!(irVararg instanceof IrVararg)) {
                isStatic = isStatic((IrExpression) irVararg);
                continue;
            } else {
                List<IrVarargElement> elements = irVararg.getElements();
                if (!(elements instanceof Collection) || !elements.isEmpty()) {
                    for (IrVarargElement irVarargElement : elements) {
                        IrExpression irExpression = irVarargElement instanceof IrExpression ? (IrExpression) irVarargElement : null;
                        if (irExpression != null) {
                            z = isStatic(irExpression);
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (!z) {
                            isStatic = false;
                            continue;
                            break;
                        }
                    }
                }
                isStatic = true;
                continue;
            }
            if (!isStatic) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Name dexSafeName(Name name) {
        Regex regex;
        Regex regex2;
        if (!name.isSpecial()) {
            regex2 = AbstractComposeLoweringKt.unsafeSymbolsRegex;
            if (!regex2.containsMatchIn(name.asString())) {
                return name;
            }
        }
        regex = AbstractComposeLoweringKt.unsafeSymbolsRegex;
        return Name.identifier(regex.replace(name.asString(), "\\$"));
    }

    public final IrCallImpl coerceInlineClasses(IrExpression irExpression, IrType irType, IrType irType2) {
        IrCallImpl.Companion companion = IrCallImpl.Companion;
        IrSimpleFunctionSymbol unsafeCoerceIntrinsic = getUnsafeCoerceIntrinsic();
        Intrinsics.checkNotNull(unsafeCoerceIntrinsic);
        IrCallImpl fromSymbolOwner$default = IrCallImpl.Companion.fromSymbolOwner$default(companion, -1, -1, irType2, unsafeCoerceIntrinsic, 0, 0, (IrStatementOrigin) null, (IrClassSymbol) null, (int) PsExtractor.VIDEO_STREAM_MASK, (Object) null);
        fromSymbolOwner$default.putTypeArgument(0, irType);
        fromSymbolOwner$default.putTypeArgument(1, irType2);
        fromSymbolOwner$default.putValueArgument(0, irExpression);
        return fromSymbolOwner$default;
    }

    public final IrCallImpl coerceToUnboxed(IrExpression irExpression) {
        return coerceInlineClasses(irExpression, irExpression.getType(), unboxInlineClass(irExpression.getType()));
    }

    private final IrSimpleFunctionSymbol getUnsafeCoerceIntrinsic() {
        return (IrSimpleFunctionSymbol) this.unsafeCoerceIntrinsic$delegate.getValue();
    }

    public final int sourceKey(IrSimpleFunction irSimpleFunction) {
        KeyInfo keyInfo = (KeyInfo) WeakBindingTraceKt.getIrTrace(this.context).get(ComposeWritableSlices.INSTANCE.getDURABLE_FUNCTION_KEY(), (IrAttributeContainer) irSimpleFunction);
        if (keyInfo != null) {
            keyInfo.setUsed(true);
            return keyInfo.getKey();
        }
        String computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default(irSimpleFunction.getSymbol().getDescriptor(), false, false, 1, (Object) null);
        FqName fqNameForIrSerialization = AdditionalIrUtilsKt.getFqNameForIrSerialization((IrDeclarationParent) irSimpleFunction);
        return (fqNameForIrSerialization + computeJvmDescriptor$default).hashCode();
    }

    public final boolean isComposableDelegatedAccessor(IrFunction irFunction) {
        boolean z;
        IrSimpleFunctionSymbol symbol;
        if (Intrinsics.areEqual(irFunction.getOrigin(), IrDeclarationOrigin.DELEGATED_PROPERTY_ACCESSOR.INSTANCE)) {
            IrBody body = irFunction.getBody();
            if (body != null) {
                Object singleOrNull = CollectionsKt.singleOrNull((List<? extends Object>) IrUtilsKt.getStatements(body));
                IrReturn irReturn = singleOrNull instanceof IrReturn ? (IrReturn) singleOrNull : null;
                IrExpression value = irReturn != null ? irReturn.getValue() : null;
                IrCall irCall = value instanceof IrCall ? (IrCall) value : null;
                IrSimpleFunction irSimpleFunction = (irCall == null || (symbol = irCall.getSymbol()) == null) ? null : (IrSimpleFunction) symbol.getOwner();
                z = Intrinsics.areEqual((Object) (irSimpleFunction != null ? Boolean.valueOf(hasComposableAnnotation((IrAnnotationContainer) irSimpleFunction)) : null), (Object) true);
            } else {
                z = false;
            }
            return z;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int bitMask(boolean... zArr) {
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            i2 = withBit(i2, i3, zArr[i]);
            i++;
            i3++;
        }
        return i2;
    }
}
