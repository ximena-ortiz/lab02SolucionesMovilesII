package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeCallableIds;
import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.compose.compiler.plugins.kotlin.FunctionMetrics;
import androidx.compose.compiler.plugins.kotlin.KtxNameConventions;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.WeakBindingTraceKt;
import androidx.compose.compiler.plugins.kotlin.analysis.ComposeWritableSlices;
import androidx.compose.compiler.plugins.kotlin.analysis.Stability;
import androidx.compose.compiler.plugins.kotlin.analysis.StabilityKt;
import androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyFqNames;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.amplitude.api.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jacoco.core.internal.instr.InstrSupport;
import org.jetbrains.kotlin.backend.common.FileLoweringPass;
import org.jetbrains.kotlin.backend.common.UtilsKt;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder;
import org.jetbrains.kotlin.backend.jvm.JvmLoweredDeclarationOrigin;
import org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt;
import org.jetbrains.kotlin.builtins.PrimitiveType;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.VariableDescriptor;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrFileEntry;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.builders.ExpressionHelpersKt;
import org.jetbrains.kotlin.ir.builders.IrBlockBodyBuilder;
import org.jetbrains.kotlin.ir.builders.IrBuilderWithScope;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrAnonymousInitializer;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationBase;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrEnumEntry;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrLocalDelegatedProperty;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrPackageFragment;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrTypeAlias;
import org.jetbrains.kotlin.ir.declarations.IrTypeParameter;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.declarations.impl.IrVariableImpl;
import org.jetbrains.kotlin.ir.expressions.IrBlock;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrBreakContinue;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrContainerExpression;
import org.jetbrains.kotlin.ir.expressions.IrContinue;
import org.jetbrains.kotlin.ir.expressions.IrDoWhileLoop;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody;
import org.jetbrains.kotlin.ir.expressions.IrFunctionAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrLoop;
import org.jetbrains.kotlin.ir.expressions.IrReturn;
import org.jetbrains.kotlin.ir.expressions.IrSpreadElement;
import org.jetbrains.kotlin.ir.expressions.IrStatementContainer;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.IrWhileLoop;
import org.jetbrains.kotlin.ir.expressions.impl.IrBlockBodyImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrBlockImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCompositeImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrGetValueImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrReturnImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrSpreadElementImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrVarargImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol;
import org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrVariableSymbol;
import org.jetbrains.kotlin.ir.symbols.impl.IrVariableSymbolImpl;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.IrTypePredicatesKt;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrTypeUtilsKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.util.PatchDeclarationParentsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformer;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoid;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.util.OperatorNameConventions;
/* compiled from: ComposableFunctionBodyTransformer.kt */
@Metadata(d1 = {"\u0000²\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\fÛ\u0002Ü\u0002Ý\u0002Þ\u0002ß\u0002à\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ\n\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0002J\u001a\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u000e\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010tH\u0002JH\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010t2\u000e\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010t2\u000e\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010t2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008e\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002Jc\u0010\u0094\u0001\u001a\u00020\u000b2\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u000b2\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u00012\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0002J\t\u0010£\u0001\u001a\u00020\u000bH\u0002J\n\u0010¤\u0001\u001a\u00030\u008a\u0001H\u0002J6\u0010¥\u0001\u001a\u00030\u008a\u00012\b\u0010¦\u0001\u001a\u00030\u0082\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010¨\u00012\u000f\u0010©\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010¨\u0001H\u0002J\u001c\u0010ª\u0001\u001a\u00030\u008a\u00012\u0007\u0010«\u0001\u001a\u00020\u000b2\u0007\u0010¬\u0001\u001a\u00020\u000bH\u0002J,\u0010\u00ad\u0001\u001a\u00030\u008a\u00012\b\u0010®\u0001\u001a\u00030¯\u00012\u0016\u0010°\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0005\u0012\u00030\u008a\u00010±\u0001H\u0002J,\u0010²\u0001\u001a\u00030\u008a\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0016\u0010°\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0005\u0012\u00030\u008a\u00010±\u0001H\u0002J\u001d\u0010µ\u0001\u001a\u00020\u000b2\b\u0010¶\u0001\u001a\u00030\u008e\u00012\b\u0010·\u0001\u001a\u00030¸\u0001H\u0002J\n\u0010¹\u0001\u001a\u00030º\u0001H\u0002J\u0014\u0010»\u0001\u001a\u00030\u008c\u00012\b\u0010¼\u0001\u001a\u00030½\u0001H\u0002J2\u0010¾\u0001\u001a\u0003H¿\u0001\"\u0005\b\u0000\u0010¿\u00012\u0007\u0010\u009b\u0001\u001a\u00020'2\u000f\u0010À\u0001\u001a\n\u0012\u0005\u0012\u0003H¿\u00010¨\u0001H\u0082\b¢\u0006\u0003\u0010Á\u0001J\u001e\u0010Â\u0001\u001a\u00030\u008c\u00012\b\u0010Ã\u0001\u001a\u00030º\u00012\b\u0010Ä\u0001\u001a\u00030º\u0001H\u0002J;\u0010Å\u0001\u001a\u00030\u008c\u00012\b\u0010Æ\u0001\u001a\u00030º\u00012\b\u0010Ç\u0001\u001a\u00030º\u00012\u0007\u0010È\u0001\u001a\u00020v2\b\u0010É\u0001\u001a\u00030\u008c\u00012\b\u0010Ê\u0001\u001a\u00030\u008c\u0001H\u0002J+\u0010Ë\u0001\u001a\u00030Ì\u00012\u0007\u0010Í\u0001\u001a\u00020z2\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u0001H\u0002J\u0014\u0010Î\u0001\u001a\u00030\u008c\u00012\b\u0010Ï\u0001\u001a\u00030\u008c\u0001H\u0002J\u0016\u0010Ð\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010Ñ\u0001\u001a\u00030\u008c\u0001H\u0002J.\u0010Ò\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ó\u0001\u001a\u00030Ô\u0001H\u0002J\u0012\u0010Õ\u0001\u001a\u00030Ì\u00012\b\u0010Ó\u0001\u001a\u00030Ô\u0001J\n\u0010Ö\u0001\u001a\u00030Ì\u0001H\u0002J\n\u0010×\u0001\u001a\u00030\u008c\u0001H\u0002J\u0014\u0010Ø\u0001\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J,\u0010Ù\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u0014\u0010Ú\u0001\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J3\u0010Û\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u00012\b\u0010Ü\u0001\u001a\u00030º\u0001H\u0002J\u001e\u0010Ý\u0001\u001a\u00030\u008c\u00012\b\u0010Þ\u0001\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u0011\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030º\u00010à\u0001H\u0002J\u0016\u0010á\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010â\u0001\u001a\u00030\u008c\u0001H\u0002J\u001e\u0010ã\u0001\u001a\u00030\u008c\u00012\b\u0010ä\u0001\u001a\u00030 \u00012\b\u0010Ä\u0001\u001a\u00030º\u0001H\u0002J\n\u0010å\u0001\u001a\u00030Ì\u0001H\u0002J\f\u0010æ\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0002J\u001e\u0010ç\u0001\u001a\u00030\u008c\u00012\b\u0010è\u0001\u001a\u00030\u009d\u00012\b\u0010Ä\u0001\u001a\u00030º\u0001H\u0002J\u001a\u0010é\u0001\u001a\u00030\u008c\u00012\u000e\u0010ê\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010tH\u0002J5\u0010ë\u0001\u001a\u00030Ì\u00012\b\u0010ì\u0001\u001a\u00030\u008c\u00012\u0007\u0010Í\u0001\u001a\u00020z2\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u0001H\u0002J<\u0010í\u0001\u001a\u00030\u008c\u00012\b\u0010ì\u0001\u001a\u00030\u008c\u00012\b\u0010³\u0001\u001a\u00030î\u00012\u0016\u0010ï\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008c\u00010ð\u0001\"\u00030\u008c\u0001H\u0002¢\u0006\u0003\u0010ñ\u0001J\u001e\u0010ò\u0001\u001a\u00030\u008c\u00012\b\u0010Æ\u0001\u001a\u00030º\u00012\b\u0010Ç\u0001\u001a\u00030º\u0001H\u0002J\u0014\u0010ó\u0001\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u001e\u0010ô\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J*\u0010ö\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010÷\u0001\u001a\u00030\u008c\u0001H\u0002J\u0014\u0010ø\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u0001H\u0002J(\u0010ù\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u00012\b\u0010ú\u0001\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002JB\u0010û\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010÷\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u0001H\u0002J*\u0010ü\u0001\u001a\u00030\u008c\u00012\b\u0010õ\u0001\u001a\u00030\u0096\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u00012\n\b\u0002\u0010÷\u0001\u001a\u00030\u008c\u0001H\u0002JA\u0010ý\u0001\u001a\u00030þ\u00012\b\u0010Ï\u0001\u001a\u00030\u008c\u00012\f\b\u0002\u0010ÿ\u0001\u001a\u0005\u0018\u00010\u0086\u00012\t\b\u0002\u0010\u0080\u0002\u001a\u00020v2\t\b\u0002\u0010\u0081\u0002\u001a\u00020\u000b2\t\b\u0002\u0010\u0082\u0002\u001a\u00020\u000bJ\f\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u008c\u0001H\u0002J\u001f\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010÷\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001eH\u0002J\u0016\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010·\u0001\u001a\u00030\u0086\u0002H\u0002J\u001e\u0010\u0087\u0002\u001a\u00030\u008c\u00012\b\u0010\u0088\u0002\u001a\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u0014\u0010\u0089\u0002\u001a\u00030\u008a\u00012\b\u0010\u008a\u0002\u001a\u00030\u008b\u0002H\u0016J\u0014\u0010\u0089\u0002\u001a\u00030\u008a\u00012\b\u0010\u008c\u0002\u001a\u00030\u008d\u0002H\u0016J'\u0010\u008e\u0002\u001a\u00020\u000b2\u0007\u0010\u009a\u0001\u001a\u00020\u000b2\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002J\u001b\u0010\u008f\u0002\u001a\u00020\u000b2\u0007\u0010\u009a\u0001\u001a\u00020\u000b2\u0007\u0010\u009b\u0001\u001a\u00020\u001eH\u0002J\n\u0010\u0090\u0002\u001a\u00030\u0091\u0002H\u0002J\n\u0010\u0092\u0002\u001a\u00030Ô\u0001H\u0002J\u001d\u0010\u0093\u0002\u001a\u00030\u008e\u00012\b\u0010Ñ\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u0094\u0002\u001a\u00020\u000bH\u0002J\u001e\u0010\u0095\u0002\u001a\u00030\u008a\u00012\b\u0010Ñ\u0001\u001a\u00030\u008c\u00012\b\u0010¶\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010\u0096\u0002\u001a\u00030\u0086\u0001H\u0002J\u0014\u0010\u0097\u0002\u001a\u00030\u008a\u00012\b\u0010\u0098\u0002\u001a\u00030\u0096\u0001H\u0002J(\u0010\u0099\u0002\u001a\u00030\u008a\u00012\b\u0010\u0098\u0002\u001a\u00030Ì\u00012\b\u0010\u009a\u0002\u001a\u00030º\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u0013\u0010\u009b\u0002\u001a\u00030¢\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001eH\u0002J\u0014\u0010\u009c\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030\u009e\u0002H\u0016J\u0014\u0010\u009f\u0002\u001a\u00030\u008c\u00012\b\u0010®\u0001\u001a\u00030¯\u0001H\u0016J\u0014\u0010 \u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030Ì\u0001H\u0016J\u0014\u0010¡\u0002\u001a\u00030¢\u00022\b\u0010£\u0002\u001a\u00030¤\u0002H\u0016J\u0014\u0010¥\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030Ì\u0001H\u0002J&\u0010¦\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020z2\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0002J\u0014\u0010§\u0002\u001a\u00030¢\u00022\b\u0010£\u0002\u001a\u00030¨\u0002H\u0016J\u0014\u0010©\u0002\u001a\u00030\u008c\u00012\b\u0010¼\u0001\u001a\u00030ª\u0002H\u0016J\u0014\u0010«\u0002\u001a\u00030¢\u00022\b\u0010£\u0002\u001a\u00030¬\u0002H\u0016J\u0014\u0010\u00ad\u0002\u001a\u00030\u008b\u00022\b\u0010£\u0002\u001a\u00030\u008b\u0002H\u0016J\u0013\u0010®\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020zH\u0016J\u0013\u0010¯\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020zH\u0002J\u0014\u0010°\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030±\u0002H\u0016J\u0014\u0010²\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030Ì\u0001H\u0002J2\u0010³\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020z2\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002J\u0014\u0010´\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030Ì\u0001H\u0002J\u0013\u0010µ\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020\"H\u0016J\u0014\u0010¶\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030Ì\u0001H\u0002J2\u0010·\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020z2\u0007\u0010\u009b\u0001\u001a\u00020\u001e2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002J\u0014\u0010¸\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030¹\u0002H\u0016J\u0014\u0010º\u0002\u001a\u00030\u008c\u00012\b\u0010\u009d\u0002\u001a\u00030»\u0002H\u0016J\u0014\u0010¼\u0002\u001a\u00030\u008c\u00012\b\u0010¼\u0001\u001a\u00030½\u0002H\u0016J7\u0010¾\u0002\u001a\u0003H¿\u0002\"\t\b\u0000\u0010¿\u0002*\u00020'2\b\u0010\u009b\u0001\u001a\u0003H¿\u00022\u000f\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010¨\u0001H\u0082\b¢\u0006\u0003\u0010À\u0002J,\u0010Á\u0002\u001a\u0013\u0012\u0005\u0012\u00030\u0091\u0002\u0012\u0007\u0012\u0005\u0018\u00010Ã\u00020Â\u0002*\u00030Ä\u00022\u000b\b\u0002\u0010Å\u0002\u001a\u0004\u0018\u00010zH\u0002J\u0019\u0010Æ\u0002\u001a\u00030\u008c\u0001*\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u0019\u0010Ç\u0002\u001a\u00030\u008c\u0001*\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J\u000e\u0010È\u0002\u001a\u00020\u000b*\u00030\u008c\u0001H\u0002J:\u0010É\u0002\u001a\u00030\u008a\u0001*\u00020'2)\b\u0004\u0010À\u0001\u001a\"\u0012\u0016\u0012\u00140'¢\u0006\u000f\bÊ\u0002\u0012\n\bË\u0002\u0012\u0005\b\b(\u009b\u0001\u0012\u0005\u0012\u00030\u008a\u00010±\u0001H\u0082\bJ'\u0010Ò\u0001\u001a\u00030\u008c\u0001*\u00030\u0082\u00012\n\b\u0002\u0010Æ\u0001\u001a\u00030º\u00012\n\b\u0002\u0010Ç\u0001\u001a\u00030º\u0001H\u0002J\u0016\u0010Ì\u0002\u001a\n\u0012\u0005\u0012\u00030º\u00010à\u0001*\u00030\u0096\u0001H\u0002J\r\u0010Í\u0002\u001a\u00020\u000b*\u00020zH\u0002J\u000f\u0010Î\u0002\u001a\u00030º\u0001*\u00030\u0096\u0001H\u0002J\u000f\u0010Ï\u0002\u001a\u0004\u0018\u00010\u0018*\u00020vH\u0002J8\u0010Ð\u0002\u001a\u0011\u0012\u0005\u0012\u0003H¿\u0002\u0012\u0005\u0012\u00030\u008c\u00010Â\u0002\"\t\b\u0000\u0010¿\u0002*\u00020'*\u00030\u008c\u00012\b\u0010\u009b\u0001\u001a\u0003H¿\u0002H\u0002¢\u0006\u0003\u0010Ñ\u0002J\u0019\u0010Ò\u0002\u001a\u00030Ó\u0002*\u00030\u008c\u00012\b\u0010Ô\u0002\u001a\u00030Ã\u0002H\u0002J\u0019\u0010Õ\u0002\u001a\u00030\u008c\u0001*\u00030\u009e\u00022\b\u0010\u009b\u0001\u001a\u00030\u0082\u0001H\u0002J<\u0010Ö\u0002\u001a\u00030\u008c\u0001*\u00030¢\u00022\u0007\u0010×\u0002\u001a\u00020v2\u0010\b\u0002\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010t2\u0010\b\u0002\u0010Ù\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010tH\u0002J3\u0010Ö\u0002\u001a\u00030\u008c\u0001*\u00030\u008c\u00012\u0010\b\u0002\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010t2\u0010\b\u0002\u0010Ù\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010tH\u0002J\"\u0010Ú\u0002\u001a\u00030\u008a\u0001*\u00030\u0091\u00022\b\u0010÷\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001eH\u0002R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010!\u001a\u0004\u0018\u00010\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b#\u0010$R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0013\u001a\u0004\b)\u0010$R\u001b\u0010+\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0013\u001a\u0004\b,\u0010\u0011R\u001b\u0010.\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b/\u0010\u0011R\u001b\u00101\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0013\u001a\u0004\b2\u0010\u0011R\u001b\u00104\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0013\u001a\u0004\b5\u0010\u0011R\u001d\u00107\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0013\u001a\u0004\b8\u0010\u0011R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001b\u0010>\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u0013\u001a\u0004\b>\u0010$R\u001d\u0010@\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\u0013\u001a\u0004\b@\u0010\u0011R\u001b\u0010B\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u0013\u001a\u0004\bC\u0010\u0011R\u0014\u0010E\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010=R\u001b\u0010G\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u0013\u001a\u0004\bH\u0010\u0011R\u001b\u0010J\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0013\u001a\u0004\bK\u0010\u0011R\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020O0NX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0013\u001a\u0004\bQ\u0010\u0011R\u001b\u0010S\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u0013\u001a\u0004\bT\u0010\u0011R\u001b\u0010V\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u0013\u001a\u0004\bW\u0010\u0011R\u001b\u0010Y\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u0013\u001a\u0004\bZ\u0010\u0011R\u001b\u0010\\\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\u0013\u001a\u0004\b]\u0010\u0011R\u001b\u0010_\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\u0013\u001a\u0004\b`\u0010\u0011R\u001b\u0010b\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\u0013\u001a\u0004\bc\u0010\u0011R\u001d\u0010e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010\u0013\u001a\u0004\bf\u0010\u0011R\u0014\u0010h\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010=R\u001d\u0010j\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\u0013\u001a\u0004\bk\u0010\u0011R\u001d\u0010m\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\u0013\u001a\u0004\bn\u0010\u0011R\u001b\u0010p\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010\u0013\u001a\u0004\bq\u0010\u0011R\u001e\u0010s\u001a\b\u0012\u0004\u0012\u00020u0t*\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0018\u0010y\u001a\u00020\u000b*\u00020z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0018\u0010}\u001a\u00020\u000b*\u00020z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010|R\u0019\u0010\u007f\u001a\u00020\u000b*\u00020z8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010|R\u001c\u0010\u0081\u0001\u001a\u00020\u000b*\u00030\u0082\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001f\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001*\u00030\u0082\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006á\u0002"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Lorg/jetbrains/kotlin/backend/common/FileLoweringPass;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "sourceInformationEnabled", "", "intrinsicRememberEnabled", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;ZZ)V", "cacheFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "getCacheFunction", "()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "cacheFunction$delegate", "Landroidx/compose/compiler/plugins/kotlin/lower/GuardedLazy;", "changedFunction", "changedInstanceFunction", "changedPrimitiveFunctions", "", "Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "getChangedPrimitiveFunctions", "()Ljava/util/Map;", "changedPrimitiveFunctions$delegate", "collectSourceInformation", "currentFunctionScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "getCurrentFunctionScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "currentMarkerProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "getCurrentMarkerProperty", "()Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "currentMarkerProperty$delegate", "currentScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "defaultsInvalidFunction", "getDefaultsInvalidFunction", "defaultsInvalidFunction$delegate", "endDefaultsFunction", "getEndDefaultsFunction", "endDefaultsFunction$delegate", "endMovableFunction", "getEndMovableFunction", "endMovableFunction$delegate", "endReplaceableFunction", "getEndReplaceableFunction", "endReplaceableFunction$delegate", "endRestartGroupFunction", "getEndRestartGroupFunction", "endRestartGroupFunction$delegate", "endToMarkerFunction", "getEndToMarkerFunction", "endToMarkerFunction$delegate", "inlineLambdaInfo", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposeInlineLambdaLocator;", "isInComposableScope", "()Z", "isSkippingFunction", "isSkippingFunction$delegate", "isTraceInProgressFunction", "isTraceInProgressFunction$delegate", "joinKeyFunction", "getJoinKeyFunction", "joinKeyFunction$delegate", "rollbackGroupMarkerEnabled", "getRollbackGroupMarkerEnabled", "skipCurrentGroupFunction", "getSkipCurrentGroupFunction", "skipCurrentGroupFunction$delegate", "skipToGroupEndFunction", "getSkipToGroupEndFunction", "skipToGroupEndFunction$delegate", "sourceFixups", "", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$SourceInfoFixup;", "sourceInformationFunction", "getSourceInformationFunction", "sourceInformationFunction$delegate", "sourceInformationMarkerEndFunction", "getSourceInformationMarkerEndFunction", "sourceInformationMarkerEndFunction$delegate", "sourceInformationMarkerStartFunction", "getSourceInformationMarkerStartFunction", "sourceInformationMarkerStartFunction$delegate", "startDefaultsFunction", "getStartDefaultsFunction", "startDefaultsFunction$delegate", "startMovableFunction", "getStartMovableFunction", "startMovableFunction$delegate", "startReplaceableFunction", "getStartReplaceableFunction", "startReplaceableFunction$delegate", "startRestartGroupFunction", "getStartRestartGroupFunction", "startRestartGroupFunction$delegate", "traceEventEndFunction", "getTraceEventEndFunction", "traceEventEndFunction$delegate", "traceEventMarkersEnabled", "getTraceEventMarkersEnabled", "traceEventStartFunction", "getTraceEventStartFunction", "traceEventStartFunction$delegate", "updateChangedFlagsFunction", "getUpdateChangedFlagsFunction", "updateChangedFlagsFunction$delegate", "updateScopeFunction", "getUpdateScopeFunction", "updateScopeFunction$delegate", "arguments", "", "Lorg/jetbrains/kotlin/ir/types/IrTypeArgument;", "Lorg/jetbrains/kotlin/ir/types/IrType;", "getArguments", "(Lorg/jetbrains/kotlin/ir/types/IrType;)Ljava/util/List;", "hasExplicitGroups", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "getHasExplicitGroups", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)Z", "hasNonRestartableAnnotation", "getHasNonRestartableAnnotation", "hasReadOnlyAnnotation", "getHasReadOnlyAnnotation", "hasSourceInformation", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "getHasSourceInformation", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;)Z", "sourceInformation", "", "getSourceInformation", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;)Ljava/lang/String;", "applySourceFixups", "", "buildChangedParamForCall", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", Message.JsonKeys.PARAMS, "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$ParamMeta;", "buildChangedParamsForCall", "contextParams", "valueParams", "extensionParam", "dispatchParam", "buildPreambleStatementsAndReturnIfSkippingPossible", "sourceElement", "Lorg/jetbrains/kotlin/ir/IrElement;", "skipPreamble", "Lorg/jetbrains/kotlin/ir/expressions/IrStatementContainer;", "bodyPreamble", "isSkippableDeclaration", "scope", "dirty", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", "changedParam", "defaultParam", "Landroidx/compose/compiler/plugins/kotlin/lower/IrDefaultBitMaskValue;", "defaultScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ParametersScope;", "canElideRememberGroup", "encounteredCapturedComposableCall", "encounteredCoalescableGroup", "coalescableScope", "realizeGroup", "Lkotlin/Function0;", "makeEnd", "encounteredComposableCall", "withGroups", "isCached", "encounteredJump", "jump", "Lorg/jetbrains/kotlin/ir/expressions/IrBreakContinue;", "extraEndLocation", "Lkotlin/Function1;", "encounteredReturn", SentryStackFrame.JsonKeys.SYMBOL, "Lorg/jetbrains/kotlin/ir/symbols/IrReturnTargetSymbol;", "extractParamMetaFromScopes", Mechanism.JsonKeys.META, "param", "Lorg/jetbrains/kotlin/ir/declarations/IrValueDeclaration;", "functionSourceKey", "", "handleLoop", "loop", "Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "inScope", "R", "block", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "irBitsForSlot", "bits", "slot", "irCache", "startOffset", "endOffset", "returnType", "invalid", "calculation", "irCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", SentryStackFrame.JsonKeys.FUNCTION, "irChanged", "value", "irChangedOrInferredChanged", "arg", "irCurrentComposer", "composerParameter", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "irCurrentMarker", "irDefaultsInvalid", "irEndDefaults", "irEndMovableGroup", "irEndReplaceableGroup", "irEndRestartGroup", "irEndRestartGroupAndUpdateScope", "numRealValueParameters", "irEndToMarker", "marker", "irFunctionSourceKey", "Lorg/jetbrains/kotlin/ir/expressions/IrConst;", "irIfTraceInProgress", TtmlNode.TAG_BODY, "irIsProvided", "default", "irIsSkipping", "irIsTraceInProgress", "irIsUncertainAndStable", "changed", "irJoinKeyChain", "keyExprs", "irMethodCall", TypedValues.AttributesType.S_TARGET, "irSafeCall", "Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;", "args", "", "(Lorg/jetbrains/kotlin/ir/expressions/IrExpression;Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;[Lorg/jetbrains/kotlin/ir/expressions/IrExpression;)Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "irSkipToGroupEnd", "irSourceInformation", "irSourceInformationMarkerEnd", "element", "irSourceInformationMarkerStart", "key", "irStartDefaults", "irStartMovableGroup", "joinedData", "irStartReplaceableGroup", "irStartRestartGroup", "irTemporary", "Lorg/jetbrains/kotlin/ir/declarations/impl/IrVariableImpl;", "nameHint", "irType", "isVar", "exactName", "irTraceEventEnd", "irTraceEventStart", "irTypeParameterStability", "Lorg/jetbrains/kotlin/ir/declarations/IrTypeParameter;", "irWithSourceInformation", "startGroup", "lower", "irFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "mightUseDefaultGroup", "mightUseVarArgsGroup", "mutableStatementContainer", "Lorg/jetbrains/kotlin/ir/expressions/IrContainerExpression;", "nearestComposer", "paramMetaOf", "isProvided", "populateParamMeta", "printScopeStack", "recordCallInSource", NotificationCompat.CATEGORY_CALL, "recordSourceParameter", FirebaseAnalytics.Param.INDEX, "transformDefaults", "visitBlock", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrBlock;", "visitBreakContinue", "visitCall", "visitClass", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "visitComposableCall", "visitComposableLambda", "visitDeclaration", "Lorg/jetbrains/kotlin/ir/declarations/IrDeclarationBase;", "visitDoWhileLoop", "Lorg/jetbrains/kotlin/ir/expressions/IrDoWhileLoop;", "visitField", "Lorg/jetbrains/kotlin/ir/declarations/IrField;", "visitFile", "visitFunction", "visitFunctionInScope", "visitGetValue", "Lorg/jetbrains/kotlin/ir/expressions/IrGetValue;", "visitKeyCall", "visitNonRestartableComposableFunction", "visitNormalComposableCall", "visitProperty", "visitRememberCall", "visitRestartableComposableFunction", "visitReturn", "Lorg/jetbrains/kotlin/ir/expressions/IrReturn;", "visitWhen", "Lorg/jetbrains/kotlin/ir/expressions/IrWhen;", "visitWhileLoop", "Lorg/jetbrains/kotlin/ir/expressions/IrWhileLoop;", "withScope", ExifInterface.GPS_DIRECTION_TRUE, "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;Lkotlin/jvm/functions/Function0;)Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "asBodyAndResultVar", "Lkotlin/Pair;", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "Lorg/jetbrains/kotlin/ir/expressions/IrBody;", "expectedTarget", "asCoalescableGroup", "asReplaceableGroup", "endsWithReturnOrJump", "forEach", "Lkotlin/ParameterName;", "name", "irSourceKey", "shouldBeRestartable", "sourceKey", "toPrimitiveType", "transformWithScope", "(Lorg/jetbrains/kotlin/ir/expressions/IrExpression;Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;)Lkotlin/Pair;", "variablePrefix", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrBlockImpl;", "variable", "withReplaceableGroupStatements", "wrap", "type", TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_AFTER, "wrapWithTraceEvents", "IrChangedBitMaskValueImpl", "IrChangedBitMaskVariableImpl", "IrDefaultBitMaskValueImpl", "ParamMeta", "Scope", "SourceInfoFixup", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposableFunctionBodyTransformer extends AbstractComposeLowering implements FileLoweringPass, ModuleLoweringPass {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "changedPrimitiveFunctions", "getChangedPrimitiveFunctions()Ljava/util/Map;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "skipToGroupEndFunction", "getSkipToGroupEndFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "skipCurrentGroupFunction", "getSkipCurrentGroupFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "startReplaceableFunction", "getStartReplaceableFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "endReplaceableFunction", "getEndReplaceableFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "startDefaultsFunction", "getStartDefaultsFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "endDefaultsFunction", "getEndDefaultsFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "startMovableFunction", "getStartMovableFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "endMovableFunction", "getEndMovableFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "startRestartGroupFunction", "getStartRestartGroupFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "currentMarkerProperty", "getCurrentMarkerProperty()Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "endToMarkerFunction", "getEndToMarkerFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "endRestartGroupFunction", "getEndRestartGroupFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "sourceInformationFunction", "getSourceInformationFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "sourceInformationMarkerStartFunction", "getSourceInformationMarkerStartFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "updateChangedFlagsFunction", "getUpdateChangedFlagsFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "isTraceInProgressFunction", "isTraceInProgressFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "traceEventStartFunction", "getTraceEventStartFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "traceEventEndFunction", "getTraceEventEndFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "sourceInformationMarkerEndFunction", "getSourceInformationMarkerEndFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "updateScopeFunction", "getUpdateScopeFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "isSkippingFunction", "isSkippingFunction()Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "defaultsInvalidFunction", "getDefaultsInvalidFunction()Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "joinKeyFunction", "getJoinKeyFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0)), Reflection.property1(new PropertyReference1Impl(ComposableFunctionBodyTransformer.class, "cacheFunction", "getCacheFunction()Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", 0))};
    private final GuardedLazy cacheFunction$delegate;
    private final IrSimpleFunction changedFunction;
    private final IrSimpleFunction changedInstanceFunction;
    private final GuardedLazy changedPrimitiveFunctions$delegate;
    private final boolean collectSourceInformation;
    private final GuardedLazy currentMarkerProperty$delegate;
    private Scope currentScope;
    private final GuardedLazy defaultsInvalidFunction$delegate;
    private final GuardedLazy endDefaultsFunction$delegate;
    private final GuardedLazy endMovableFunction$delegate;
    private final GuardedLazy endReplaceableFunction$delegate;
    private final GuardedLazy endRestartGroupFunction$delegate;
    private final GuardedLazy endToMarkerFunction$delegate;
    private ComposeInlineLambdaLocator inlineLambdaInfo;
    private final boolean intrinsicRememberEnabled;
    private final GuardedLazy isSkippingFunction$delegate;
    private final GuardedLazy isTraceInProgressFunction$delegate;
    private final GuardedLazy joinKeyFunction$delegate;
    private final GuardedLazy skipCurrentGroupFunction$delegate;
    private final GuardedLazy skipToGroupEndFunction$delegate;
    private final List<SourceInfoFixup> sourceFixups;
    private final GuardedLazy sourceInformationFunction$delegate;
    private final GuardedLazy sourceInformationMarkerEndFunction$delegate;
    private final GuardedLazy sourceInformationMarkerStartFunction$delegate;
    private final GuardedLazy startDefaultsFunction$delegate;
    private final GuardedLazy startMovableFunction$delegate;
    private final GuardedLazy startReplaceableFunction$delegate;
    private final GuardedLazy startRestartGroupFunction$delegate;
    private final GuardedLazy traceEventEndFunction$delegate;
    private final GuardedLazy traceEventStartFunction$delegate;
    private final GuardedLazy updateChangedFlagsFunction$delegate;
    private final GuardedLazy updateScopeFunction$delegate;

    public ComposableFunctionBodyTransformer(final IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics, boolean z, boolean z2) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        boolean z3;
        Object obj;
        GuardedLazy guardedLazy;
        GuardedLazy guardedLazy2;
        GuardedLazy guardedLazy3;
        GuardedLazy guardedLazy4;
        GuardedLazy guardedLazy5;
        GuardedLazy guardedLazy6;
        GuardedLazy guardedLazy7;
        GuardedLazy guardedLazy8;
        GuardedLazy guardedLazy9;
        GuardedLazy guardedLazy10;
        GuardedLazy guardedLazy11;
        GuardedLazy guardedLazy12;
        GuardedLazy guardedLazy13;
        GuardedLazy guardedLazy14;
        GuardedLazy guardedLazy15;
        GuardedLazy guardedLazy16;
        GuardedLazy guardedLazy17;
        GuardedLazy guardedLazy18;
        GuardedLazy guardedLazy19;
        GuardedLazy guardedLazy20;
        GuardedLazy guardedLazy21;
        GuardedLazy guardedLazy22;
        GuardedLazy guardedLazy23;
        GuardedLazy guardedLazy24;
        GuardedLazy guardedLazy25;
        boolean z4;
        this.intrinsicRememberEnabled = z2;
        this.inlineLambdaInfo = new ComposeInlineLambdaLocator(irPluginContext);
        for (IrSimpleFunction irSimpleFunction : IrUtilsKt.getFunctions(getComposerIrClass())) {
            if (Intrinsics.areEqual(irSimpleFunction.getName().getIdentifier(), "changed") && IrTypePredicatesKt.isNullableAny(((IrValueParameter) CollectionsKt.first((List<? extends Object>) irSimpleFunction.getValueParameters())).getType())) {
                z3 = true;
                continue;
            } else {
                z3 = false;
                continue;
            }
            if (z3) {
                this.changedFunction = irSimpleFunction;
                Iterator it = IrUtilsKt.getFunctions(getComposerIrClass()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    IrSimpleFunction irSimpleFunction2 = (IrSimpleFunction) obj;
                    if (Intrinsics.areEqual(irSimpleFunction2.getName().getIdentifier(), "changedInstance") && IrTypePredicatesKt.isNullableAny(((IrValueParameter) CollectionsKt.first((List<? extends Object>) irSimpleFunction2.getValueParameters())).getType())) {
                        z4 = true;
                        continue;
                    } else {
                        z4 = false;
                        continue;
                    }
                    if (z4) {
                        break;
                    }
                }
                IrSimpleFunction irSimpleFunction3 = (IrSimpleFunction) obj;
                this.changedInstanceFunction = irSimpleFunction3 == null ? this.changedFunction : irSimpleFunction3;
                guardedLazy = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<Map<PrimitiveType, ? extends IrSimpleFunction>>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$changedPrimitiveFunctions$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Map<PrimitiveType, ? extends IrSimpleFunction> invoke() {
                        Sequence filter = SequencesKt.filter(IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass()), new Function1<IrSimpleFunction, Boolean>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$changedPrimitiveFunctions$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(IrSimpleFunction irSimpleFunction4) {
                                return Boolean.valueOf(Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "changed"));
                            }
                        });
                        final ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
                        return MapsKt.toMap(SequencesKt.mapNotNull(filter, new Function1<IrSimpleFunction, Pair<? extends PrimitiveType, ? extends IrSimpleFunction>>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$changedPrimitiveFunctions$2.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Pair<PrimitiveType, IrSimpleFunction> invoke(IrSimpleFunction irSimpleFunction4) {
                                PrimitiveType primitiveType;
                                primitiveType = ComposableFunctionBodyTransformer.this.toPrimitiveType(((IrValueParameter) CollectionsKt.first((List<? extends Object>) irSimpleFunction4.getValueParameters())).getType());
                                if (primitiveType != null) {
                                    return TuplesKt.to(primitiveType, irSimpleFunction4);
                                }
                                return null;
                            }
                        }));
                    }
                });
                this.changedPrimitiveFunctions$delegate = guardedLazy;
                guardedLazy2 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$skipToGroupEndFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "skipToGroupEnd") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.skipToGroupEndFunction$delegate = guardedLazy2;
                guardedLazy3 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$skipCurrentGroupFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "skipCurrentGroup") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.skipCurrentGroupFunction$delegate = guardedLazy3;
                guardedLazy4 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startReplaceableFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r4 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            org.jetbrains.kotlin.ir.declarations.IrClass r0 = r0.getComposerIrClass()
                            kotlin.sequences.Sequence r0 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getFunctions(r0)
                            java.util.Iterator r0 = r0.iterator()
                        Le:
                            boolean r1 = r0.hasNext()
                            if (r1 == 0) goto L3b
                            java.lang.Object r1 = r0.next()
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r1 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r1
                            org.jetbrains.kotlin.name.Name r2 = r1.getName()
                            java.lang.String r2 = r2.getIdentifier()
                            java.lang.String r3 = "startReplaceableGroup"
                            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                            if (r2 == 0) goto L37
                            java.util.List r2 = r1.getValueParameters()
                            int r2 = r2.size()
                            r3 = 1
                            if (r2 != r3) goto L37
                            goto L38
                        L37:
                            r3 = 0
                        L38:
                            if (r3 == 0) goto Le
                            return r1
                        L3b:
                            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                            java.lang.String r1 = "Sequence contains no element matching the predicate."
                            r0.<init>(r1)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startReplaceableFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.startReplaceableFunction$delegate = guardedLazy4;
                guardedLazy5 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endReplaceableFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "endReplaceableGroup") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.endReplaceableFunction$delegate = guardedLazy5;
                guardedLazy6 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startDefaultsFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "startDefaults") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.startDefaultsFunction$delegate = guardedLazy6;
                guardedLazy7 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endDefaultsFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "endDefaults") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.endDefaultsFunction$delegate = guardedLazy7;
                guardedLazy8 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startMovableFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "startMovableGroup") && irSimpleFunction4.getValueParameters().size() == 2) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.startMovableFunction$delegate = guardedLazy8;
                guardedLazy9 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endMovableFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName().getIdentifier(), "endMovableGroup") && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.endMovableFunction$delegate = guardedLazy9;
                guardedLazy10 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startRestartGroupFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r4 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            org.jetbrains.kotlin.ir.declarations.IrClass r0 = r0.getComposerIrClass()
                            kotlin.sequences.Sequence r0 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getFunctions(r0)
                            java.util.Iterator r0 = r0.iterator()
                        Le:
                            boolean r1 = r0.hasNext()
                            if (r1 == 0) goto L3a
                            java.lang.Object r1 = r0.next()
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r1 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r1
                            org.jetbrains.kotlin.name.Name r2 = r1.getName()
                            androidx.compose.compiler.plugins.kotlin.KtxNameConventions r3 = androidx.compose.compiler.plugins.kotlin.KtxNameConventions.INSTANCE
                            org.jetbrains.kotlin.name.Name r3 = r3.getSTARTRESTARTGROUP()
                            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                            if (r2 == 0) goto L36
                            java.util.List r2 = r1.getValueParameters()
                            int r2 = r2.size()
                            r3 = 1
                            if (r2 != r3) goto L36
                            goto L37
                        L36:
                            r3 = 0
                        L37:
                            if (r3 == 0) goto Le
                            return r1
                        L3a:
                            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                            java.lang.String r1 = "Sequence contains no element matching the predicate."
                            r0.<init>(r1)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$startRestartGroupFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.startRestartGroupFunction$delegate = guardedLazy10;
                guardedLazy11 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrProperty>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$currentMarkerProperty$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrProperty invoke() {
                        Object obj2;
                        Iterator it2 = IrUtilsKt.getProperties(ComposableFunctionBodyTransformer.this.getComposerIrClass()).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            if (Intrinsics.areEqual(((IrProperty) obj2).getName(), KtxNameConventions.INSTANCE.getCURRENTMARKER())) {
                                break;
                            }
                        }
                        return (IrProperty) obj2;
                    }
                });
                this.currentMarkerProperty$delegate = guardedLazy11;
                guardedLazy12 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endToMarkerFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[EDGE_INSN: B:17:0x003c->B:14:0x003c ?: BREAK  , SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r5 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            org.jetbrains.kotlin.ir.declarations.IrClass r0 = r0.getComposerIrClass()
                            kotlin.sequences.Sequence r0 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getFunctions(r0)
                            java.util.Iterator r0 = r0.iterator()
                        Le:
                            boolean r1 = r0.hasNext()
                            if (r1 == 0) goto L3b
                            java.lang.Object r1 = r0.next()
                            r2 = r1
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r2 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r2
                            org.jetbrains.kotlin.name.Name r3 = r2.getName()
                            androidx.compose.compiler.plugins.kotlin.KtxNameConventions r4 = androidx.compose.compiler.plugins.kotlin.KtxNameConventions.INSTANCE
                            org.jetbrains.kotlin.name.Name r4 = r4.getENDTOMARKER()
                            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                            if (r3 == 0) goto L37
                            java.util.List r2 = r2.getValueParameters()
                            int r2 = r2.size()
                            r3 = 1
                            if (r2 != r3) goto L37
                            goto L38
                        L37:
                            r3 = 0
                        L38:
                            if (r3 == 0) goto Le
                            goto L3c
                        L3b:
                            r1 = 0
                        L3c:
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r1 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r1
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endToMarkerFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.endToMarkerFunction$delegate = guardedLazy12;
                guardedLazy13 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$endRestartGroupFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName(), KtxNameConventions.INSTANCE.getENDRESTARTGROUP()) && irSimpleFunction4.getValueParameters().size() == 0) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.endRestartGroupFunction$delegate = guardedLazy13;
                guardedLazy14 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$sourceInformationFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        return ComposableFunctionBodyTransformer.this.getTopLevelFunction(ComposeCallableIds.INSTANCE.getSourceInformation()).getOwner();
                    }
                });
                this.sourceInformationFunction$delegate = guardedLazy14;
                guardedLazy15 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$sourceInformationMarkerStartFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        return ComposableFunctionBodyTransformer.this.getTopLevelFunction(ComposeCallableIds.INSTANCE.getSourceInformationMarkerStart()).getOwner();
                    }
                });
                this.sourceInformationMarkerStartFunction$delegate = guardedLazy15;
                guardedLazy16 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$updateChangedFlagsFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        IrSimpleFunctionSymbol topLevelFunctionOrNull = ComposableFunctionBodyTransformer.this.getTopLevelFunctionOrNull(ComposeCallableIds.INSTANCE.getUpdateChangedFlags());
                        if (topLevelFunctionOrNull != null) {
                            IrSimpleFunction owner = topLevelFunctionOrNull.getOwner();
                            if (owner.getValueParameters().size() == 1) {
                                return owner;
                            }
                            return null;
                        }
                        return null;
                    }
                });
                this.updateChangedFlagsFunction$delegate = guardedLazy16;
                guardedLazy17 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$isTraceInProgressFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
                        if (r2 == false) goto L12;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
                        r3 = null;
                     */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r6 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            androidx.compose.compiler.plugins.kotlin.ComposeCallableIds r1 = androidx.compose.compiler.plugins.kotlin.ComposeCallableIds.INSTANCE
                            org.jetbrains.kotlin.name.CallableId r1 = r1.isTraceInProgress()
                            java.util.List r0 = r0.getTopLevelFunctions(r1)
                            java.lang.Iterable r0 = (java.lang.Iterable) r0
                            java.util.Iterator r0 = r0.iterator()
                            r1 = 0
                            r2 = 0
                            r3 = r1
                        L15:
                            boolean r4 = r0.hasNext()
                            if (r4 == 0) goto L38
                            java.lang.Object r4 = r0.next()
                            r5 = r4
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r5 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r5
                            org.jetbrains.kotlin.ir.declarations.IrFunction r5 = r5.getOwner()
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r5 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r5
                            java.util.List r5 = r5.getValueParameters()
                            boolean r5 = r5.isEmpty()
                            if (r5 == 0) goto L15
                            if (r2 == 0) goto L35
                            goto L3a
                        L35:
                            r2 = 1
                            r3 = r4
                            goto L15
                        L38:
                            if (r2 != 0) goto L3b
                        L3a:
                            r3 = r1
                        L3b:
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r3 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r3
                            if (r3 == 0) goto L46
                            org.jetbrains.kotlin.ir.declarations.IrFunction r0 = r3.getOwner()
                            r1 = r0
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r1 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r1
                        L46:
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$isTraceInProgressFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.isTraceInProgressFunction$delegate = guardedLazy17;
                guardedLazy18 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$traceEventStartFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:14:0x0096, code lost:
                        if (r4 == false) goto L17;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0098, code lost:
                        r5 = null;
                     */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r12 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            androidx.compose.compiler.plugins.kotlin.ComposeCallableIds r1 = androidx.compose.compiler.plugins.kotlin.ComposeCallableIds.INSTANCE
                            org.jetbrains.kotlin.name.CallableId r1 = r1.getTraceEventStart()
                            java.util.List r0 = r0.getTopLevelFunctions(r1)
                            java.lang.Iterable r0 = (java.lang.Iterable) r0
                            org.jetbrains.kotlin.backend.common.extensions.IrPluginContext r1 = r2
                            java.util.Iterator r0 = r0.iterator()
                            r2 = 0
                            r3 = 0
                            r5 = r2
                            r4 = r3
                        L18:
                            boolean r6 = r0.hasNext()
                            if (r6 == 0) goto L96
                            java.lang.Object r6 = r0.next()
                            r7 = r6
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r7 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r7
                            org.jetbrains.kotlin.ir.declarations.IrFunction r7 = r7.getOwner()
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r7 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r7
                            java.util.List r7 = r7.getValueParameters()
                            java.lang.Iterable r7 = (java.lang.Iterable) r7
                            java.util.ArrayList r8 = new java.util.ArrayList
                            r9 = 10
                            int r9 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r9)
                            r8.<init>(r9)
                            java.util.Collection r8 = (java.util.Collection) r8
                            java.util.Iterator r7 = r7.iterator()
                        L42:
                            boolean r9 = r7.hasNext()
                            if (r9 == 0) goto L56
                            java.lang.Object r9 = r7.next()
                            org.jetbrains.kotlin.ir.declarations.IrValueParameter r9 = (org.jetbrains.kotlin.ir.declarations.IrValueParameter) r9
                            org.jetbrains.kotlin.ir.types.IrType r9 = r9.getType()
                            r8.add(r9)
                            goto L42
                        L56:
                            java.util.List r8 = (java.util.List) r8
                            r7 = 4
                            org.jetbrains.kotlin.ir.types.IrType[] r7 = new org.jetbrains.kotlin.ir.types.IrType[r7]
                            org.jetbrains.kotlin.ir.IrBuiltIns r9 = r1.getIrBuiltIns()
                            org.jetbrains.kotlin.ir.types.IrType r9 = r9.getIntType()
                            r7[r3] = r9
                            org.jetbrains.kotlin.ir.IrBuiltIns r9 = r1.getIrBuiltIns()
                            org.jetbrains.kotlin.ir.types.IrType r9 = r9.getIntType()
                            r10 = 1
                            r7[r10] = r9
                            org.jetbrains.kotlin.ir.IrBuiltIns r9 = r1.getIrBuiltIns()
                            org.jetbrains.kotlin.ir.types.IrType r9 = r9.getIntType()
                            r11 = 2
                            r7[r11] = r9
                            org.jetbrains.kotlin.ir.IrBuiltIns r9 = r1.getIrBuiltIns()
                            org.jetbrains.kotlin.ir.types.IrType r9 = r9.getStringType()
                            r11 = 3
                            r7[r11] = r9
                            java.util.List r7 = kotlin.collections.CollectionsKt.listOf(r7)
                            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
                            if (r7 == 0) goto L18
                            if (r4 == 0) goto L93
                            goto L98
                        L93:
                            r5 = r6
                            r4 = r10
                            goto L18
                        L96:
                            if (r4 != 0) goto L99
                        L98:
                            r5 = r2
                        L99:
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r5 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r5
                            if (r5 == 0) goto La4
                            org.jetbrains.kotlin.ir.declarations.IrFunction r0 = r5.getOwner()
                            r2 = r0
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r2 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r2
                        La4:
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$traceEventStartFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.traceEventStartFunction$delegate = guardedLazy18;
                guardedLazy19 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$traceEventEndFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
                        if (r2 == false) goto L12;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
                        r3 = null;
                     */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r6 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            androidx.compose.compiler.plugins.kotlin.ComposeCallableIds r1 = androidx.compose.compiler.plugins.kotlin.ComposeCallableIds.INSTANCE
                            org.jetbrains.kotlin.name.CallableId r1 = r1.getTraceEventEnd()
                            java.util.List r0 = r0.getTopLevelFunctions(r1)
                            java.lang.Iterable r0 = (java.lang.Iterable) r0
                            java.util.Iterator r0 = r0.iterator()
                            r1 = 0
                            r2 = 0
                            r3 = r1
                        L15:
                            boolean r4 = r0.hasNext()
                            if (r4 == 0) goto L38
                            java.lang.Object r4 = r0.next()
                            r5 = r4
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r5 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r5
                            org.jetbrains.kotlin.ir.declarations.IrFunction r5 = r5.getOwner()
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r5 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r5
                            java.util.List r5 = r5.getValueParameters()
                            boolean r5 = r5.isEmpty()
                            if (r5 == 0) goto L15
                            if (r2 == 0) goto L35
                            goto L3a
                        L35:
                            r2 = 1
                            r3 = r4
                            goto L15
                        L38:
                            if (r2 != 0) goto L3b
                        L3a:
                            r3 = r1
                        L3b:
                            org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol r3 = (org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol) r3
                            if (r3 == 0) goto L46
                            org.jetbrains.kotlin.ir.declarations.IrFunction r0 = r3.getOwner()
                            r1 = r0
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r1 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r1
                        L46:
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$traceEventEndFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.traceEventEndFunction$delegate = guardedLazy19;
                guardedLazy20 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$sourceInformationMarkerEndFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        return ComposableFunctionBodyTransformer.this.getTopLevelFunction(ComposeCallableIds.INSTANCE.getSourceInformationMarkerEnd()).getOwner();
                    }
                });
                this.sourceInformationMarkerEndFunction$delegate = guardedLazy20;
                guardedLazy21 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$updateScopeFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x0028 A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.jetbrains.kotlin.ir.declarations.IrSimpleFunction invoke() {
                        /*
                            r10 = this;
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r0 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.access$getEndRestartGroupFunction(r0)
                            org.jetbrains.kotlin.ir.types.IrType r0 = r0.getReturnType()
                            org.jetbrains.kotlin.ir.symbols.IrClassSymbol r0 = org.jetbrains.kotlin.ir.types.IrTypesKt.getClassOrNull(r0)
                            if (r0 == 0) goto L73
                            org.jetbrains.kotlin.ir.declarations.IrSymbolOwner r0 = r0.getOwner()
                            org.jetbrains.kotlin.ir.declarations.IrClass r0 = (org.jetbrains.kotlin.ir.declarations.IrClass) r0
                            if (r0 == 0) goto L73
                            kotlin.sequences.Sequence r0 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getFunctions(r0)
                            if (r0 == 0) goto L73
                            androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer r1 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.this
                            java.util.Iterator r0 = r0.iterator()
                            r2 = 0
                            r3 = 0
                            r4 = r2
                            r5 = r3
                        L28:
                            boolean r6 = r0.hasNext()
                            if (r6 == 0) goto L6a
                            java.lang.Object r6 = r0.next()
                            r7 = r6
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r7 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r7
                            org.jetbrains.kotlin.name.Name r8 = r7.getName()
                            androidx.compose.compiler.plugins.kotlin.KtxNameConventions r9 = androidx.compose.compiler.plugins.kotlin.KtxNameConventions.INSTANCE
                            org.jetbrains.kotlin.name.Name r9 = r9.getUPDATE_SCOPE()
                            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
                            r9 = 1
                            if (r8 == 0) goto L61
                            java.util.List r7 = r7.getValueParameters()
                            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r7)
                            org.jetbrains.kotlin.ir.declarations.IrValueParameter r7 = (org.jetbrains.kotlin.ir.declarations.IrValueParameter) r7
                            org.jetbrains.kotlin.ir.types.IrType r7 = r7.getType()
                            java.util.List r7 = androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.access$getArguments(r1, r7)
                            int r7 = r7.size()
                            r8 = 3
                            if (r7 != r8) goto L61
                            r7 = r9
                            goto L62
                        L61:
                            r7 = r2
                        L62:
                            if (r7 == 0) goto L28
                            if (r4 == 0) goto L67
                            goto L6e
                        L67:
                            r5 = r6
                            r4 = r9
                            goto L28
                        L6a:
                            if (r4 != 0) goto L6d
                            goto L6e
                        L6d:
                            r3 = r5
                        L6e:
                            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r3 = (org.jetbrains.kotlin.ir.declarations.IrSimpleFunction) r3
                            if (r3 == 0) goto L73
                            return r3
                        L73:
                            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                            java.lang.String r1 = "new updateScope not found in result type of endRestartGroup"
                            java.lang.String r1 = r1.toString()
                            r0.<init>(r1)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$updateScopeFunction$2.invoke():org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                    }
                });
                this.updateScopeFunction$delegate = guardedLazy21;
                guardedLazy22 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrProperty>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$isSkippingFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrProperty invoke() {
                        for (IrProperty irProperty : IrUtilsKt.getProperties(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irProperty.getName().asString(), "skipping")) {
                                return irProperty;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.isSkippingFunction$delegate = guardedLazy22;
                guardedLazy23 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrProperty>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$defaultsInvalidFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrProperty invoke() {
                        for (IrProperty irProperty : IrUtilsKt.getProperties(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irProperty.getName().asString(), "defaultsInvalid")) {
                                return irProperty;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.defaultsInvalidFunction$delegate = guardedLazy23;
                guardedLazy24 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$joinKeyFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunction irSimpleFunction4 : IrUtilsKt.getFunctions(ComposableFunctionBodyTransformer.this.getComposerIrClass())) {
                            if (Intrinsics.areEqual(irSimpleFunction4.getName(), KtxNameConventions.INSTANCE.getJOINKEY()) && irSimpleFunction4.getValueParameters().size() == 2) {
                                z5 = true;
                                continue;
                            } else {
                                z5 = false;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunction4;
                            }
                        }
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                });
                this.joinKeyFunction$delegate = guardedLazy24;
                guardedLazy25 = ComposableFunctionBodyTransformerKt.guardedLazy(new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$cacheFunction$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        boolean z5;
                        for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : ComposableFunctionBodyTransformer.this.getTopLevelFunctions(ComposeCallableIds.INSTANCE.getCache())) {
                            if (irSimpleFunctionSymbol.getOwner().getValueParameters().size() != 2 || irSimpleFunctionSymbol.getOwner().getExtensionReceiverParameter() == null) {
                                z5 = false;
                                continue;
                            } else {
                                z5 = true;
                                continue;
                            }
                            if (z5) {
                                return irSimpleFunctionSymbol.getOwner();
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                });
                this.cacheFunction$delegate = guardedLazy25;
                this.currentScope = new Scope.RootScope();
                this.collectSourceInformation = z;
                this.sourceFixups = new ArrayList();
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        IrElement irElement = (IrElement) irModuleFragment;
        this.inlineLambdaInfo.scan(irElement);
        IrElementTransformerVoidKt.transformChildrenVoid(irElement, this);
        applySourceFixups();
        PatchDeclarationParentsKt.patchDeclarationParents$default(irElement, (IrDeclarationParent) null, 1, (Object) null);
    }

    public void lower(IrFile irFile) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irFile, this);
        applySourceFixups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PrimitiveType toPrimitiveType(IrType irType) {
        if (IrTypePredicatesKt.isInt(irType)) {
            return PrimitiveType.INT;
        }
        if (IrTypePredicatesKt.isBoolean(irType)) {
            return PrimitiveType.BOOLEAN;
        }
        if (IrTypePredicatesKt.isFloat(irType)) {
            return PrimitiveType.FLOAT;
        }
        if (IrTypePredicatesKt.isLong(irType)) {
            return PrimitiveType.LONG;
        }
        if (IrTypePredicatesKt.isDouble(irType)) {
            return PrimitiveType.DOUBLE;
        }
        if (IrTypePredicatesKt.isByte(irType)) {
            return PrimitiveType.BYTE;
        }
        if (IrTypePredicatesKt.isChar(irType)) {
            return PrimitiveType.CHAR;
        }
        if (IrTypePredicatesKt.isShort(irType)) {
            return PrimitiveType.SHORT;
        }
        return null;
    }

    private final Map<PrimitiveType, IrSimpleFunction> getChangedPrimitiveFunctions() {
        return (Map) this.changedPrimitiveFunctions$delegate.value($$delegatedProperties[0].getName());
    }

    private final IrSimpleFunction getSkipToGroupEndFunction() {
        return (IrSimpleFunction) this.skipToGroupEndFunction$delegate.value($$delegatedProperties[1].getName());
    }

    private final IrSimpleFunction getSkipCurrentGroupFunction() {
        return (IrSimpleFunction) this.skipCurrentGroupFunction$delegate.value($$delegatedProperties[2].getName());
    }

    private final IrSimpleFunction getStartReplaceableFunction() {
        return (IrSimpleFunction) this.startReplaceableFunction$delegate.value($$delegatedProperties[3].getName());
    }

    private final IrSimpleFunction getEndReplaceableFunction() {
        return (IrSimpleFunction) this.endReplaceableFunction$delegate.value($$delegatedProperties[4].getName());
    }

    private final IrSimpleFunction getStartDefaultsFunction() {
        return (IrSimpleFunction) this.startDefaultsFunction$delegate.value($$delegatedProperties[5].getName());
    }

    private final IrSimpleFunction getEndDefaultsFunction() {
        return (IrSimpleFunction) this.endDefaultsFunction$delegate.value($$delegatedProperties[6].getName());
    }

    private final IrSimpleFunction getStartMovableFunction() {
        return (IrSimpleFunction) this.startMovableFunction$delegate.value($$delegatedProperties[7].getName());
    }

    private final IrSimpleFunction getEndMovableFunction() {
        return (IrSimpleFunction) this.endMovableFunction$delegate.value($$delegatedProperties[8].getName());
    }

    private final IrSimpleFunction getStartRestartGroupFunction() {
        return (IrSimpleFunction) this.startRestartGroupFunction$delegate.value($$delegatedProperties[9].getName());
    }

    private final IrProperty getCurrentMarkerProperty() {
        return (IrProperty) this.currentMarkerProperty$delegate.value($$delegatedProperties[10].getName());
    }

    private final IrSimpleFunction getEndToMarkerFunction() {
        return (IrSimpleFunction) this.endToMarkerFunction$delegate.value($$delegatedProperties[11].getName());
    }

    private final boolean getRollbackGroupMarkerEnabled() {
        return (getCurrentMarkerProperty() == null || getEndToMarkerFunction() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrSimpleFunction getEndRestartGroupFunction() {
        return (IrSimpleFunction) this.endRestartGroupFunction$delegate.value($$delegatedProperties[12].getName());
    }

    private final IrSimpleFunction getSourceInformationFunction() {
        return (IrSimpleFunction) this.sourceInformationFunction$delegate.value($$delegatedProperties[13].getName());
    }

    private final IrSimpleFunction getSourceInformationMarkerStartFunction() {
        return (IrSimpleFunction) this.sourceInformationMarkerStartFunction$delegate.value($$delegatedProperties[14].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrSimpleFunction getUpdateChangedFlagsFunction() {
        return (IrSimpleFunction) this.updateChangedFlagsFunction$delegate.value($$delegatedProperties[15].getName());
    }

    private final IrSimpleFunction isTraceInProgressFunction() {
        return (IrSimpleFunction) this.isTraceInProgressFunction$delegate.value($$delegatedProperties[16].getName());
    }

    private final IrSimpleFunction getTraceEventStartFunction() {
        return (IrSimpleFunction) this.traceEventStartFunction$delegate.value($$delegatedProperties[17].getName());
    }

    private final IrSimpleFunction getTraceEventEndFunction() {
        return (IrSimpleFunction) this.traceEventEndFunction$delegate.value($$delegatedProperties[18].getName());
    }

    private final boolean getTraceEventMarkersEnabled() {
        return getTraceEventEndFunction() != null;
    }

    private final IrSimpleFunction getSourceInformationMarkerEndFunction() {
        return (IrSimpleFunction) this.sourceInformationMarkerEndFunction$delegate.value($$delegatedProperties[19].getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<IrTypeArgument> getArguments(IrType irType) {
        IrSimpleType irSimpleType = irType instanceof IrSimpleType ? (IrSimpleType) irType : null;
        List<IrTypeArgument> arguments = irSimpleType != null ? irSimpleType.getArguments() : null;
        return arguments == null ? CollectionsKt.emptyList() : arguments;
    }

    private final IrSimpleFunction getUpdateScopeFunction() {
        return (IrSimpleFunction) this.updateScopeFunction$delegate.value($$delegatedProperties[20].getName());
    }

    private final IrProperty isSkippingFunction() {
        return (IrProperty) this.isSkippingFunction$delegate.value($$delegatedProperties[21].getName());
    }

    private final IrProperty getDefaultsInvalidFunction() {
        return (IrProperty) this.defaultsInvalidFunction$delegate.value($$delegatedProperties[22].getName());
    }

    private final IrSimpleFunction getJoinKeyFunction() {
        return (IrSimpleFunction) this.joinKeyFunction$delegate.value($$delegatedProperties[23].getName());
    }

    private final IrSimpleFunction getCacheFunction() {
        return (IrSimpleFunction) this.cacheFunction$delegate.value($$delegatedProperties[24].getName());
    }

    private final String printScopeStack() {
        StringBuilder sb = new StringBuilder();
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            sb.append(scope.getName());
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    private final boolean isInComposableScope() {
        return this.currentScope.isInComposable();
    }

    private final Scope.FunctionScope getCurrentFunctionScope() {
        Scope.FunctionScope functionScope = this.currentScope.getFunctionScope();
        if (functionScope != null) {
            return functionScope;
        }
        String printScopeStack = printScopeStack();
        throw new IllegalStateException(("Expected a FunctionScope but none exist. \n" + printScopeStack).toString());
    }

    public IrStatement visitClass(IrClass irClass) {
        if (isComposableSingletonClass(irClass)) {
            return (IrStatement) irClass;
        }
        Scope.ClassScope classScope = new Scope.ClassScope(irClass.getName());
        Scope scope = this.currentScope;
        this.currentScope = classScope;
        classScope.setParent(scope);
        classScope.setLevel(scope.getLevel() + 1);
        try {
            return super.visitDeclaration((IrDeclarationBase) irClass);
        } finally {
            this.currentScope = scope;
        }
    }

    public IrStatement visitFunction(IrFunction irFunction) {
        Scope.FunctionScope functionScope = new Scope.FunctionScope(irFunction, this);
        Scope scope = this.currentScope;
        Scope.FunctionScope functionScope2 = functionScope;
        this.currentScope = functionScope2;
        functionScope2.setParent(scope);
        functionScope2.setLevel(scope.getLevel() + 1);
        try {
            IrStatement visitFunctionInScope = visitFunctionInScope(irFunction);
            this.currentScope = scope;
            if (functionScope.isInlinedLambda() && !functionScope.isComposable() && functionScope.getHasComposableCalls()) {
                encounteredCapturedComposableCall();
            }
            getMetrics().recordFunction(functionScope.getMetrics());
            IrAttributeContainer irAttributeContainer = irFunction instanceof IrAttributeContainer ? (IrAttributeContainer) irFunction : null;
            if (irAttributeContainer != null) {
                WeakBindingTraceKt.getIrTrace(getContext()).record(ComposeWritableSlices.INSTANCE.getFUNCTION_METRICS(), irAttributeContainer, functionScope.getMetrics());
            }
            return visitFunctionInScope;
        } catch (Throwable th) {
            this.currentScope = scope;
            throw th;
        }
    }

    private final IrStatement visitFunctionInScope(IrFunction irFunction) {
        boolean isLambda;
        Scope.FunctionScope currentFunctionScope = getCurrentFunctionScope();
        if (currentFunctionScope.isComposable()) {
            boolean shouldBeRestartable = shouldBeRestartable(irFunction);
            isLambda = ComposableFunctionBodyTransformerKt.isLambda(irFunction);
            boolean isUnit = IrTypePredicatesKt.isUnit(irFunction.getReturnType());
            if (irFunction.getBody() == null) {
                return (IrStatement) irFunction;
            }
            IrChangedBitMaskValue changedParameter = currentFunctionScope.getChangedParameter();
            Intrinsics.checkNotNull(changedParameter);
            IrDefaultBitMaskValue defaultParameter = currentFunctionScope.getDefaultParameter();
            if (isLambda && isUnit) {
                return visitComposableLambda(irFunction, currentFunctionScope, changedParameter);
            }
            if (shouldBeRestartable && isUnit) {
                return visitRestartableComposableFunction(irFunction, currentFunctionScope, changedParameter, defaultParameter);
            }
            return visitNonRestartableComposableFunction(irFunction, currentFunctionScope, changedParameter, defaultParameter);
        }
        return super.visitFunction(irFunction);
    }

    private final boolean shouldBeRestartable(IrFunction irFunction) {
        if (irFunction.getBody() == null || !(irFunction instanceof IrSimpleFunction)) {
            return false;
        }
        IrDeclaration irDeclaration = (IrDeclaration) irFunction;
        if (AdditionalIrUtilsKt.isLocal(irDeclaration)) {
            IrClass parentClassOrNull = IrUtilsKt.getParentClassOrNull(irDeclaration);
            if (!Intrinsics.areEqual(parentClassOrNull != null ? parentClassOrNull.getOrigin() : null, JvmLoweredDeclarationOrigin.LAMBDA_IMPL.INSTANCE)) {
                return false;
            }
        }
        if (irFunction.isInline() || getHasNonRestartableAnnotation(irFunction) || getHasExplicitGroups(irFunction) || this.inlineLambdaInfo.isInlineLambda(irFunction) || !IrTypePredicatesKt.isUnit(irFunction.getReturnType()) || isComposableDelegatedAccessor(irFunction) || AbstractComposeLoweringKt.composerParam(irFunction) == null) {
            return false;
        }
        return !Intrinsics.areEqual(irFunction.getOrigin(), IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA.INSTANCE);
    }

    private final boolean getHasNonRestartableAnnotation(IrFunction irFunction) {
        return IrUtilsKt.hasAnnotation((IrAnnotationContainer) irFunction, ComposeFqNames.INSTANCE.getNonRestartableComposable());
    }

    private final boolean getHasReadOnlyAnnotation(IrFunction irFunction) {
        return IrUtilsKt.hasAnnotation((IrAnnotationContainer) irFunction, ComposeFqNames.INSTANCE.getReadOnlyComposable());
    }

    private final boolean getHasExplicitGroups(IrFunction irFunction) {
        return IrUtilsKt.hasAnnotation((IrAnnotationContainer) irFunction, ComposeFqNames.INSTANCE.getExplicitGroupsComposable());
    }

    private final IrStatement visitNonRestartableComposableFunction(IrFunction irFunction, final Scope.FunctionScope functionScope, IrChangedBitMaskValue irChangedBitMaskValue, IrDefaultBitMaskValue irDefaultBitMaskValue) {
        IrDefaultBitMaskValue irDefaultBitMaskValue2;
        boolean z;
        IrElement irElement;
        SpreadBuilder spreadBuilder;
        IrElement irElement2;
        IrExpression irExpression;
        boolean isLambda;
        IrElement body = irFunction.getBody();
        Intrinsics.checkNotNull(body);
        boolean hasExplicitGroups = getHasExplicitGroups(irFunction);
        boolean z2 = true;
        boolean z3 = hasExplicitGroups || getHasReadOnlyAnnotation(irFunction) || isComposableDelegatedAccessor(irFunction);
        IrContainerExpression mutableStatementContainer = mutableStatementContainer();
        IrContainerExpression mutableStatementContainer2 = mutableStatementContainer();
        functionScope.setDirty(irChangedBitMaskValue);
        Scope.ParametersScope transformDefaults = transformDefaults(functionScope);
        Pair asBodyAndResultVar$default = asBodyAndResultVar$default(this, body, null, 1, null);
        IrContainerExpression irContainerExpression = (IrContainerExpression) asBodyAndResultVar$default.component1();
        IrVariable irVariable = (IrVariable) asBodyAndResultVar$default.component2();
        if (!getTraceEventMarkersEnabled() || functionScope.getFunction().isInline()) {
            irDefaultBitMaskValue2 = irDefaultBitMaskValue;
            z = false;
        } else {
            irDefaultBitMaskValue2 = irDefaultBitMaskValue;
            z = true;
        }
        if (mightUseDefaultGroup(false, functionScope, irDefaultBitMaskValue2) || mightUseVarArgsGroup(false, functionScope)) {
            z2 = false;
        }
        functionScope.updateIntrinsiceRememberSafety(z2);
        transformChildrenVoid((IrElement) irContainerExpression);
        if (z) {
            wrapWithTraceEvents(irContainerExpression, (IrExpression) irFunctionSourceKey(), functionScope);
        }
        IrElement irElement3 = body;
        final boolean z4 = z;
        buildPreambleStatementsAndReturnIfSkippingPossible(irElement3, (IrStatementContainer) mutableStatementContainer, (IrStatementContainer) mutableStatementContainer2, false, functionScope, irChangedBitMaskValue, irChangedBitMaskValue, irDefaultBitMaskValue, transformDefaults);
        if (!z3) {
            functionScope.realizeGroup(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$visitNonRestartableComposableFunction$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = composableFunctionBodyTransformer;
                    IrExpression[] irExpressionArr = new IrExpression[2];
                    irExpressionArr[0] = z4 ? composableFunctionBodyTransformer.irTraceEventEnd() : null;
                    irExpressionArr[1] = ComposableFunctionBodyTransformer.irEndReplaceableGroup$default(ComposableFunctionBodyTransformer.this, 0, 0, functionScope, 3, null);
                    return AbstractComposeLowering.irComposite$default(composableFunctionBodyTransformer2, null, null, CollectionsKt.listOfNotNull((Object[]) irExpressionArr), 3, null);
                }
            });
        }
        int startOffset = body.getStartOffset();
        int endOffset = body.getEndOffset();
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(6);
        if (z3) {
            irElement = body;
            spreadBuilder = spreadBuilder2;
            if (!this.collectSourceInformation || hasExplicitGroups) {
                irElement2 = irElement3;
                irExpression = null;
            } else {
                irElement2 = irElement3;
                irExpression = irSourceInformationMarkerStart(irElement2, functionScope, (IrExpression) irFunctionSourceKey());
            }
        } else {
            irElement = body;
            spreadBuilder = spreadBuilder2;
            irExpression = irStartReplaceableGroup$default(this, irElement3, functionScope, irFunctionSourceKey(), 0, 0, 24, null);
            irElement2 = irElement3;
        }
        spreadBuilder.add(irExpression);
        spreadBuilder.addSpread(functionScope.getMarkerPreamble().getStatements().toArray(new IrStatement[0]));
        spreadBuilder.addSpread(mutableStatementContainer2.getStatements().toArray(new IrStatement[0]));
        spreadBuilder.addSpread(irContainerExpression.getStatements().toArray(new IrStatement[0]));
        spreadBuilder.add(!z3 ? irEndReplaceableGroup$default(this, 0, 0, functionScope, 3, null) : (!this.collectSourceInformation || hasExplicitGroups) ? null : irSourceInformationMarkerEnd(irElement2, functionScope));
        spreadBuilder.add(irVariable != null ? AbstractComposeLowering.irReturn$default(this, irFunction.getSymbol(), irGet((IrValueDeclaration) irVariable), null, 4, null) : null);
        irFunction.setBody(new IrBlockBodyImpl(startOffset, endOffset, CollectionsKt.listOfNotNull(spreadBuilder.toArray(new IrStatement[spreadBuilder.size()]))));
        if (z3 && !hasExplicitGroups) {
            final IrElement irElement4 = irElement;
            functionScope.realizeEndCalls(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$visitNonRestartableComposableFunction$4
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    boolean z5;
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = composableFunctionBodyTransformer;
                    IrExpression[] irExpressionArr = new IrExpression[2];
                    irExpressionArr[0] = z4 ? composableFunctionBodyTransformer.irTraceEventEnd() : null;
                    z5 = ComposableFunctionBodyTransformer.this.collectSourceInformation;
                    irExpressionArr[1] = z5 ? ComposableFunctionBodyTransformer.this.irSourceInformationMarkerEnd(irElement4, functionScope) : null;
                    return AbstractComposeLowering.irComposite$default(composableFunctionBodyTransformer2, null, null, CollectionsKt.listOfNotNull((Object[]) irExpressionArr), 3, null);
                }
            });
        }
        FunctionMetrics metrics = functionScope.getMetrics();
        isLambda = ComposableFunctionBodyTransformerKt.isLambda(irFunction);
        metrics.recordFunction(true, false, false, isLambda, irFunction.isInline(), false, z3);
        functionScope.getMetrics().recordGroup();
        return (IrStatement) irFunction;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.jetbrains.kotlin.ir.IrStatement visitComposableLambda(org.jetbrains.kotlin.ir.declarations.IrFunction r40, final androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.FunctionScope r41, androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue r42) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.visitComposableLambda(org.jetbrains.kotlin.ir.declarations.IrFunction, androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$FunctionScope, androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue):org.jetbrains.kotlin.ir.IrStatement");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.jetbrains.kotlin.ir.IrStatement visitRestartableComposableFunction(org.jetbrains.kotlin.ir.declarations.IrFunction r41, final androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.FunctionScope r42, final androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue r43, final androidx.compose.compiler.plugins.kotlin.lower.IrDefaultBitMaskValue r44) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.visitRestartableComposableFunction(org.jetbrains.kotlin.ir.declarations.IrFunction, androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$FunctionScope, androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue, androidx.compose.compiler.plugins.kotlin.lower.IrDefaultBitMaskValue):org.jetbrains.kotlin.ir.IrStatement");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$SourceInfoFixup;", "", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", FirebaseAnalytics.Param.INDEX, "", "scope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "(Lorg/jetbrains/kotlin/ir/expressions/IrCall;ILandroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;)V", "getCall", "()Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "getIndex", "()I", "getScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class SourceInfoFixup {
        private final IrCall call;
        private final int index;
        private final Scope.BlockScope scope;

        public SourceInfoFixup(IrCall irCall, int i, Scope.BlockScope blockScope) {
            this.call = irCall;
            this.index = i;
            this.scope = blockScope;
        }

        public final IrCall getCall() {
            return this.call;
        }

        public final int getIndex() {
            return this.index;
        }

        public final Scope.BlockScope getScope() {
            return this.scope;
        }
    }

    private final void recordSourceParameter(IrCall irCall, int i, Scope.BlockScope blockScope) {
        this.sourceFixups.add(new SourceInfoFixup(irCall, i, blockScope));
    }

    private final boolean getHasSourceInformation(Scope.BlockScope blockScope) {
        return blockScope.calculateHasSourceInformation(this.collectSourceInformation);
    }

    private final String getSourceInformation(Scope.BlockScope blockScope) {
        return blockScope.calculateSourceInfo(this.collectSourceInformation);
    }

    private final void applySourceFixups() {
        List<SourceInfoFixup> list = this.sourceFixups;
        if (list.size() > 1) {
            CollectionsKt.sortWith(list, new Comparator() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$applySourceFixups$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(-((ComposableFunctionBodyTransformer.SourceInfoFixup) t).getScope().getLevel()), Integer.valueOf(-((ComposableFunctionBodyTransformer.SourceInfoFixup) t2).getScope().getLevel()));
                }
            });
        }
        for (SourceInfoFixup sourceInfoFixup : this.sourceFixups) {
            IrCall call = sourceInfoFixup.getCall();
            int index = sourceInfoFixup.getIndex();
            String sourceInformation = getSourceInformation(sourceInfoFixup.getScope());
            if (sourceInformation == null) {
                sourceInformation = "";
            }
            call.putValueArgument(index, irConst(sourceInformation));
        }
        this.sourceFixups.clear();
    }

    private final Scope.ParametersScope transformDefaults(Scope.FunctionScope functionScope) {
        List<IrValueParameter> allTrackedParams = functionScope.getAllTrackedParams();
        Scope.ParametersScope parametersScope = new Scope.ParametersScope();
        for (IrValueParameter irValueParameter : allTrackedParams) {
            IrExpressionBody defaultValue = irValueParameter.getDefaultValue();
            if (defaultValue != null) {
                Scope scope = this.currentScope;
                Scope.ParametersScope parametersScope2 = parametersScope;
                this.currentScope = parametersScope2;
                parametersScope2.setParent(scope);
                parametersScope2.setLevel(scope.getLevel() + 1);
                try {
                    IrExpression transform = defaultValue.getExpression().transform((IrElementTransformer) this, (Object) null);
                    this.currentScope = scope;
                    defaultValue.setExpression(transform);
                } catch (Throwable th) {
                    this.currentScope = scope;
                    throw th;
                }
            }
        }
        return parametersScope;
    }

    private final boolean mightUseDefaultGroup(boolean z, Scope.FunctionScope functionScope, IrDefaultBitMaskValue irDefaultBitMaskValue) {
        boolean z2;
        IrExpression expression;
        if (z && irDefaultBitMaskValue != null) {
            List<IrValueParameter> allTrackedParams = functionScope.getAllTrackedParams();
            if ((allTrackedParams instanceof Collection) && allTrackedParams.isEmpty()) {
                return false;
            }
            for (IrValueParameter irValueParameter : allTrackedParams) {
                IrExpressionBody defaultValue = irValueParameter.getDefaultValue();
                if (defaultValue == null || (expression = defaultValue.getExpression()) == null || isStatic(expression)) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private final boolean mightUseVarArgsGroup(boolean z, Scope.FunctionScope functionScope) {
        boolean z2;
        if (z) {
            List<IrValueParameter> allTrackedParams = functionScope.getAllTrackedParams();
            if (!(allTrackedParams instanceof Collection) || !allTrackedParams.isEmpty()) {
                for (IrValueParameter irValueParameter : allTrackedParams) {
                    if (AdditionalIrUtilsKt.isVararg(irValueParameter)) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            return z2;
        }
        return false;
    }

    private final boolean buildPreambleStatementsAndReturnIfSkippingPossible(IrElement irElement, IrStatementContainer irStatementContainer, IrStatementContainer irStatementContainer2, boolean z, Scope.FunctionScope functionScope, final IrChangedBitMaskValue irChangedBitMaskValue, IrChangedBitMaskValue irChangedBitMaskValue2, IrDefaultBitMaskValue irDefaultBitMaskValue, Scope.ParametersScope parametersScope) {
        boolean z2;
        Iterator it;
        Iterator it2;
        Stability[] stabilityArr;
        IrExpression irIf;
        Iterator it3;
        List<IrValueParameter> allTrackedParams = functionScope.getAllTrackedParams();
        int size = allTrackedParams.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = true;
        }
        int size2 = allTrackedParams.size();
        IrExpression[] irExpressionArr = new IrExpression[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            irExpressionArr[i2] = null;
        }
        int size3 = allTrackedParams.size();
        Stability[] stabilityArr2 = new Stability[size3];
        for (int i3 = 0; i3 < size3; i3++) {
            stabilityArr2[i3] = Stability.Companion.getUnstable();
        }
        IrExpression mutableStatementContainer = mutableStatementContainer();
        IrContainerExpression mutableStatementContainer2 = mutableStatementContainer();
        List<IrValueParameter> list = allTrackedParams;
        Iterator it4 = list.iterator();
        int i4 = 0;
        while (it4.hasNext()) {
            Object next = it4.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IrValueParameter irValueParameter = (IrValueParameter) next;
            int defaultIndexForSlotIndex = functionScope.defaultIndexForSlotIndex(i4);
            IrExpressionBody defaultValue = irValueParameter.getDefaultValue();
            IrExpression expression = defaultValue != null ? defaultValue.getExpression() : null;
            if (irDefaultBitMaskValue == null || expression == null) {
                it3 = it4;
            } else {
                boolean isStatic = isStatic(expression);
                zArr[i4] = isStatic;
                irExpressionArr[i4] = expression;
                if (z && !isStatic && (irChangedBitMaskValue instanceof IrChangedBitMaskVariable)) {
                    it3 = it4;
                    IrChangedBitMaskVariable irChangedBitMaskVariable = (IrChangedBitMaskVariable) irChangedBitMaskValue;
                    mutableStatementContainer.getStatements().add(irIf(irGetBit(irDefaultBitMaskValue, defaultIndexForSlotIndex), AbstractComposeLowering.irBlock$default(this, null, null, CollectionsKt.listOf((Object[]) new IrExpression[]{irSet((IrValueDeclaration) irValueParameter, expression), irChangedBitMaskVariable.irSetSlotUncertain(i4)}), 3, null)));
                    mutableStatementContainer2.getStatements().add(irIf(irGetBit(irDefaultBitMaskValue, defaultIndexForSlotIndex), irChangedBitMaskVariable.irSetSlotUncertain(i4)));
                } else {
                    it3 = it4;
                    mutableStatementContainer.getStatements().add(irIf(irGetBit(irDefaultBitMaskValue, defaultIndexForSlotIndex), irSet((IrValueDeclaration) irValueParameter, expression)));
                }
            }
            i4 = i5;
            it4 = it3;
        }
        boolean z3 = z;
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IrValueParameter irValueParameter2 = (IrValueParameter) obj;
            IrType varargElementType = irValueParameter2.getVarargElementType();
            if (varargElementType == null) {
                varargElementType = irValueParameter2.getType();
            }
            Stability stabilityOf = StabilityKt.stabilityOf(varargElementType);
            stabilityArr2[i6] = stabilityOf;
            boolean z4 = irValueParameter2.getDefaultValue() == null;
            boolean knownUnstable = StabilityKt.knownUnstable(stabilityOf);
            boolean z5 = functionScope.getUsedParams()[i6];
            functionScope.getMetrics().recordParameter(irValueParameter2, irValueParameter2.getType(), stabilityOf, irExpressionArr[i6], zArr[i6], z5);
            if (z5 && knownUnstable && z4) {
                z3 = false;
            }
            i6 = i7;
        }
        Iterator it5 = list.iterator();
        int i8 = 0;
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IrValueParameter irValueParameter3 = (IrValueParameter) next2;
            if (!AdditionalIrUtilsKt.isVararg(irValueParameter3)) {
                int defaultIndexForSlotIndex2 = functionScope.defaultIndexForSlotIndex(i8);
                IrExpressionBody defaultValue2 = irValueParameter3.getDefaultValue();
                boolean knownUnstable2 = StabilityKt.knownUnstable(stabilityArr2[i8]);
                boolean z6 = functionScope.getUsedParams()[i8];
                if (z3 && z6) {
                    it2 = it5;
                    if (irChangedBitMaskValue instanceof IrChangedBitMaskVariable) {
                        if (knownUnstable2 && irDefaultBitMaskValue != null && defaultValue2 != null) {
                            irStatementContainer.getStatements().add(irIf(irGetBit(irDefaultBitMaskValue, defaultIndexForSlotIndex2), ((IrChangedBitMaskVariable) irChangedBitMaskValue).irOrSetBitsAtSlot(i8, (IrExpression) irConst(ParamState.Same.bitsForSlot(i8)))));
                        } else if (!knownUnstable2) {
                            boolean z7 = zArr[i8];
                            IrExpression irChanged = irChanged(irGet((IrValueDeclaration) irValueParameter3));
                            if (irDefaultBitMaskValue != null && !z7) {
                                irChanged = irAndAnd(irIsProvided(irDefaultBitMaskValue, defaultIndexForSlotIndex2), irChanged);
                            }
                            IrExpression irExpression = irChanged;
                            IrChangedBitMaskVariable irChangedBitMaskVariable2 = (IrChangedBitMaskVariable) irChangedBitMaskValue;
                            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this;
                            IrExpression irOrSetBitsAtSlot = irChangedBitMaskVariable2.irOrSetBitsAtSlot(i8, (IrExpression) AbstractComposeLowering.irIfThenElse$default(composableFunctionBodyTransformer, getContext().getIrBuiltIns().getIntType(), irExpression, irConst(ParamState.Different.bitsForSlot(i8)), irConst(ParamState.Same.bitsForSlot(i8)), 0, 0, 48, null));
                            if (irDefaultBitMaskValue != null && z7) {
                                stabilityArr = stabilityArr2;
                                irIf = (IrExpression) AbstractComposeLowering.irWhen$default(composableFunctionBodyTransformer, null, IrStatementOrigin.IF.INSTANCE, CollectionsKt.listOf((Object[]) new IrBranch[]{irBranch(irGetBit(irDefaultBitMaskValue, defaultIndexForSlotIndex2), irChangedBitMaskVariable2.irOrSetBitsAtSlot(i8, (IrExpression) irConst(ParamState.Static.bitsForSlot(i8)))), irBranch(irIsUncertainAndStable(irChangedBitMaskValue2, i8), irOrSetBitsAtSlot)}), 1, null);
                            } else {
                                stabilityArr = stabilityArr2;
                                irIf = irIf(irIsUncertainAndStable(irChangedBitMaskValue2, i8), irOrSetBitsAtSlot);
                            }
                            irStatementContainer.getStatements().add(irIf);
                            it5 = it2;
                            i8 = i9;
                            stabilityArr2 = stabilityArr;
                        }
                    }
                    stabilityArr = stabilityArr2;
                    it5 = it2;
                    i8 = i9;
                    stabilityArr2 = stabilityArr;
                }
            }
            it2 = it5;
            stabilityArr = stabilityArr2;
            it5 = it2;
            i8 = i9;
            stabilityArr2 = stabilityArr;
        }
        Iterator it6 = list.iterator();
        final int i10 = 0;
        while (it6.hasNext()) {
            Object next3 = it6.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IrValueParameter irValueParameter4 = (IrValueParameter) next3;
            IrType varargElementType2 = irValueParameter4.getVarargElementType();
            if (varargElementType2 != null && z3 && (irChangedBitMaskValue instanceof IrChangedBitMaskVariable)) {
                IrValueDeclaration irValueDeclaration = (IrValueDeclaration) irValueParameter4;
                IrExpression irGet = irGet(irValueDeclaration);
                IrClassSymbol classOrNull = IrTypesKt.getClassOrNull(irValueParameter4.getType());
                Intrinsics.checkNotNull(classOrNull);
                IrSimpleFunctionSymbol propertyGetter = AdditionalIrUtilsKt.getPropertyGetter(classOrNull, "size");
                Intrinsics.checkNotNull(propertyGetter);
                it = it6;
                irStatementContainer.getStatements().add(irStartMovableGroup((IrElement) irValueParameter4, (IrExpression) irMethodCall$default(this, irGet, propertyGetter.getOwner(), 0, 0, 12, null), parametersScope));
                irStatementContainer.getStatements().add(irForLoop(varargElementType2, irGet(irValueDeclaration), new Function1<IrValueDeclaration, IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$buildPreambleStatementsAndReturnIfSkippingPossible$4$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final IrExpression invoke(IrValueDeclaration irValueDeclaration2) {
                        IrExpression irChanged2;
                        int i12 = i10;
                        ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = this;
                        ComposableFunctionBodyTransformer composableFunctionBodyTransformer3 = composableFunctionBodyTransformer2;
                        IrType intType = composableFunctionBodyTransformer2.getContext().getIrBuiltIns().getIntType();
                        ComposableFunctionBodyTransformer composableFunctionBodyTransformer4 = this;
                        irChanged2 = composableFunctionBodyTransformer4.irChanged(composableFunctionBodyTransformer4.irGet(irValueDeclaration2));
                        return ((IrChangedBitMaskVariable) IrChangedBitMaskValue.this).irOrSetBitsAtSlot(i12, (IrExpression) AbstractComposeLowering.irIfThenElse$default(composableFunctionBodyTransformer3, intType, irChanged2, this.irConst(ParamState.Different.bitsForSlot(i10)), this.irConst(ParamState.Uncertain.bitsForSlot(i10)), 0, 0, 48, null));
                    }
                }));
                irStatementContainer.getStatements().add(irEndMovableGroup(functionScope));
                irStatementContainer.getStatements().add(irIf(irIsUncertainAndStable(irChangedBitMaskValue, i10), ((IrChangedBitMaskVariable) irChangedBitMaskValue).irOrSetBitsAtSlot(i10, (IrExpression) irConst(ParamState.Same.bitsForSlot(i10)))));
            } else {
                it = it6;
            }
            it6 = it;
            i10 = i11;
        }
        for (IrValueParameter irValueParameter5 : list) {
            irValueParameter5.setDefaultValue((IrExpressionBody) null);
        }
        if (z3) {
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z2 = true;
                    break;
                } else if (!zArr[i12]) {
                    z2 = false;
                    break;
                } else {
                    i12++;
                }
            }
            if (!z2) {
                if (!mutableStatementContainer.getStatements().isEmpty()) {
                    functionScope.setHasDefaultsGroup(true);
                    functionScope.getMetrics().recordGroup();
                    irStatementContainer2.getStatements().add(irStartDefaults(irElement));
                    List statements = irStatementContainer2.getStatements();
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = this;
                    SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                    spreadBuilder.add(irSkipToGroupEnd(-1, -1));
                    spreadBuilder.addSpread(mutableStatementContainer2.getStatements().toArray(new IrStatement[0]));
                    statements.add(AbstractComposeLowering.irIfThenElse$default(composableFunctionBodyTransformer2, null, irOrOr(irEqual(irChangedBitMaskValue2.irLowBit(), (IrExpression) irConst(0)), (IrExpression) irDefaultsInvalid()), mutableStatementContainer, AbstractComposeLowering.irBlock$default(composableFunctionBodyTransformer2, null, null, CollectionsKt.listOf(spreadBuilder.toArray(new IrStatement[spreadBuilder.size()])), 3, null), 0, 0, 49, null));
                    irStatementContainer2.getStatements().add(irEndDefaults());
                }
                return z3;
            }
        }
        irStatementContainer2.getStatements().addAll(mutableStatementContainer.getStatements());
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final IrExpression irEndRestartGroupAndUpdateScope(Scope.FunctionScope functionScope, final IrChangedBitMaskValue irChangedBitMaskValue, final IrDefaultBitMaskValue irDefaultBitMaskValue, int i) {
        final IrFunction function = functionScope.getFunction();
        IrValueParameter dispatchReceiverParameter = function.getDispatchReceiverParameter();
        final IrVariableImpl irTemporary$default = dispatchReceiverParameter != null ? irTemporary$default(this, irGet((IrValueDeclaration) dispatchReceiverParameter), "rcvr", (IrType) null, false, false, 28, (Object) null) : null;
        int size = function.getValueParameters().size();
        final int contextReceiverParametersCount = function.getContextReceiverParametersCount() + i;
        final int i2 = contextReceiverParametersCount + 1;
        final int changedParamCount = i2 + ComposableFunctionBodyTransformerKt.changedParamCount(i, ComposableFunctionBodyTransformerKt.getThisParamCount(function));
        if (irDefaultBitMaskValue == null) {
            if (!(size == changedParamCount)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            if (!(size == ComposableFunctionBodyTransformerKt.defaultParamCount(contextReceiverParametersCount) + changedParamCount)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        return AbstractComposeLowering.irBlock$default(this, null, null, CollectionsKt.listOfNotNull((Object[]) new IrElement[]{irTemporary$default, irSafeCall(irEndRestartGroup(functionScope), (IrFunctionSymbol) getUpdateScopeFunction().getSymbol(), irLambdaExpression(-1, -1, getBuiltIns().getUnitType(), new Function1<IrSimpleFunction, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$irEndRestartGroupAndUpdateScope$lambda$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IrSimpleFunction irSimpleFunction) {
                invoke2(irSimpleFunction);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(IrSimpleFunction irSimpleFunction) {
                Iterator it;
                irSimpleFunction.setParent(function);
                IrFunction irFunction = (IrFunction) irSimpleFunction;
                String identifier = KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER().getIdentifier();
                ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this;
                IrValueDeclaration addValueParameter$default = DeclarationBuildersKt.addValueParameter$default(irFunction, identifier, IrTypesKt.makeNullable(composableFunctionBodyTransformer.replaceArgumentsWithStarProjections((IrType) IrUtilsKt.getDefaultType(composableFunctionBodyTransformer.getComposerIrClass()))), (IrDeclarationOrigin) null, 4, (Object) null);
                DeclarationBuildersKt.addValueParameter$default(irFunction, KtxNameConventions.INSTANCE.getFORCE_PARAMETER(), this.getBuiltIns().getIntType(), (IrDeclarationOrigin) null, 4, (Object) null);
                IrBuilderWithScope declarationIrBuilder = new DeclarationIrBuilder(this.getContext(), irSimpleFunction.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
                IrFunction irFunction2 = function;
                int i3 = contextReceiverParametersCount;
                IrChangedBitMaskValue irChangedBitMaskValue2 = irChangedBitMaskValue;
                int i4 = i2;
                IrDefaultBitMaskValue irDefaultBitMaskValue2 = irDefaultBitMaskValue;
                int i5 = changedParamCount;
                IrValueDeclaration irValueDeclaration = irTemporary$default;
                IrBuilderWithScope irBlockBodyBuilder = new IrBlockBodyBuilder(declarationIrBuilder.getContext(), declarationIrBuilder.getScope(), declarationIrBuilder.getStartOffset(), declarationIrBuilder.getEndOffset());
                IrBuilderWithScope irBuilderWithScope = irBlockBodyBuilder;
                IrExpression irCall = ExpressionHelpersKt.irCall(irBuilderWithScope, irFunction2.getSymbol());
                Iterator it2 = irCall.getSymbol().getOwner().getValueParameters().iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    IrValueDeclaration irValueDeclaration2 = (IrValueParameter) next;
                    if (AdditionalIrUtilsKt.isVararg(irValueDeclaration2)) {
                        IrType type = irValueDeclaration2.getType();
                        IrType varargElementType = irValueDeclaration2.getVarargElementType();
                        Intrinsics.checkNotNull(varargElementType);
                        it = it2;
                        irCall.putValueArgument(i6, new IrVarargImpl(-1, -1, type, varargElementType, CollectionsKt.listOf(new IrSpreadElementImpl(-1, -1, ExpressionHelpersKt.irGet(irBuilderWithScope, irValueDeclaration2)))));
                    } else {
                        it = it2;
                        irCall.putValueArgument(i6, ExpressionHelpersKt.irGet(irBuilderWithScope, irValueDeclaration2));
                    }
                    i6 = i7;
                    it2 = it;
                }
                irCall.putValueArgument(i3, ExpressionHelpersKt.irGet(irBuilderWithScope, addValueParameter$default));
                irChangedBitMaskValue2.putAsValueArgumentInWithLowBit(irCall, i4, true);
                if (irDefaultBitMaskValue2 != null) {
                    irDefaultBitMaskValue2.putAsValueArgumentIn(irCall, i5);
                }
                IrValueDeclaration extensionReceiverParameter = irFunction2.getExtensionReceiverParameter();
                irCall.setExtensionReceiver(extensionReceiverParameter != null ? ExpressionHelpersKt.irGet(irBuilderWithScope, extensionReceiverParameter) : null);
                irCall.setDispatchReceiver((IrExpression) (irValueDeclaration != null ? ExpressionHelpersKt.irGet(irBuilderWithScope, irValueDeclaration) : null));
                int i8 = 0;
                for (Object obj : irFunction2.getTypeParameters()) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    irCall.putTypeArgument(i8, IrTypesKt.getDefaultType((IrTypeParameter) obj));
                    i8 = i9;
                }
                Unit unit = Unit.INSTANCE;
                irBlockBodyBuilder.unaryPlus(ExpressionHelpersKt.irReturn(irBuilderWithScope, irCall));
                irSimpleFunction.setBody(irBlockBodyBuilder.doBuild());
            }
        }))}), 3, null);
    }

    public final IrCall irCurrentMarker(IrValueParameter irValueParameter) {
        IrExpression irCurrentComposer$default = irCurrentComposer$default(this, 0, 0, irValueParameter, 3, (Object) null);
        IrProperty currentMarkerProperty = getCurrentMarkerProperty();
        Intrinsics.checkNotNull(currentMarkerProperty);
        IrFunction getter = currentMarkerProperty.getGetter();
        Intrinsics.checkNotNull(getter);
        return irMethodCall$default(this, irCurrentComposer$default, getter, 0, 0, 12, null);
    }

    private final IrCall irIsSkipping() {
        IrExpression irCurrentComposer$default = irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null);
        IrFunction getter = isSkippingFunction().getGetter();
        Intrinsics.checkNotNull(getter);
        return irMethodCall$default(this, irCurrentComposer$default, getter, 0, 0, 12, null);
    }

    private final IrCall irDefaultsInvalid() {
        IrExpression irCurrentComposer$default = irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null);
        IrFunction getter = getDefaultsInvalidFunction().getGetter();
        Intrinsics.checkNotNull(getter);
        return irMethodCall$default(this, irCurrentComposer$default, getter, 0, 0, 12, null);
    }

    private final IrExpression irIsProvided(IrDefaultBitMaskValue irDefaultBitMaskValue, int i) {
        return irEqual(irDefaultBitMaskValue.irIsolateBitAtIndex(i), (IrExpression) irConst(0));
    }

    private final IrExpression irIsUncertainAndStable(IrChangedBitMaskValue irChangedBitMaskValue, int i) {
        return irEqual(irChangedBitMaskValue.irIsolateBitsAtSlot(i, true), (IrExpression) irConst(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irBitsForSlot(int i, int i2) {
        return irConst(ComposableFunctionBodyTransformerKt.bitsForSlot(i, i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r4 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean endsWithReturnOrJump(org.jetbrains.kotlin.ir.expressions.IrExpression r4) {
        /*
            r3 = this;
            org.jetbrains.kotlin.ir.IrStatement r4 = (org.jetbrains.kotlin.ir.IrStatement) r4
        L2:
            r0 = 0
            if (r4 == 0) goto L22
            boolean r1 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrReturn
            r2 = 1
            if (r1 == 0) goto Lb
            return r2
        Lb:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrBreakContinue
            if (r1 == 0) goto L10
            return r2
        L10:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrBlock
            if (r1 != 0) goto L15
            return r0
        L15:
            org.jetbrains.kotlin.ir.expressions.IrBlock r4 = (org.jetbrains.kotlin.ir.expressions.IrBlock) r4
            java.util.List r4 = r4.getStatements()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.lastOrNull(r4)
            org.jetbrains.kotlin.ir.IrStatement r4 = (org.jetbrains.kotlin.ir.IrStatement) r4
            goto L2
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.endsWithReturnOrJump(org.jetbrains.kotlin.ir.expressions.IrExpression):boolean");
    }

    private final void wrapWithTraceEvents(IrContainerExpression irContainerExpression, IrExpression irExpression, Scope.FunctionScope functionScope) {
        IrExpression irTraceEventStart = irTraceEventStart(irExpression, functionScope);
        IrExpression irTraceEventEnd = irTraceEventEnd();
        if (irTraceEventStart == null || irTraceEventEnd == null) {
            return;
        }
        irContainerExpression.getStatements().add(0, irTraceEventStart);
        irContainerExpression.getStatements().add(irTraceEventEnd);
    }

    static /* synthetic */ Pair asBodyAndResultVar$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrBody irBody, IrFunction irFunction, int i, Object obj) {
        if ((i & 1) != 0) {
            irFunction = null;
        }
        return composableFunctionBodyTransformer.asBodyAndResultVar(irBody, irFunction);
    }

    private final Pair<IrContainerExpression, IrVariable> asBodyAndResultVar(IrBody irBody, IrFunction irFunction) {
        IrBlock irCompositeImpl = new IrCompositeImpl(irBody.getStartOffset(), irBody.getEndOffset(), getContext().getIrBuiltIns().getUnitType(), (IrStatementOrigin) null, IrUtilsKt.getStatements(irBody));
        IrBlock irBlock = (IrStatementContainer) irCompositeImpl;
        List statements = irBlock.getStatements();
        IrReturn irReturn = statements != null ? (IrStatement) CollectionsKt.lastOrNull((List<? extends Object>) statements) : null;
        while (irReturn != null) {
            if ((irReturn instanceof IrReturn) && (irFunction == null || Intrinsics.areEqual(irFunction, irReturn.getReturnTargetSymbol().getOwner()))) {
                UtilsKt.pop(irBlock.getStatements());
                IrReturn irReturn2 = irReturn;
                if (ComposableFunctionBodyTransformerKt.isUnitOrNullableUnit(irReturn2.getValue().getType()) || IrTypePredicatesKt.isNothing(irReturn2.getValue().getType()) || IrTypePredicatesKt.isNullableNothing(irReturn2.getValue().getType())) {
                    irBlock.getStatements().add(irReturn2.getValue());
                    return TuplesKt.to(irCompositeImpl, null);
                }
                IrVariableImpl irTemporary$default = irTemporary$default(this, irReturn2.getValue(), (String) null, (IrType) null, false, false, 30, (Object) null);
                irBlock.getStatements().add(irTemporary$default);
                return TuplesKt.to(irCompositeImpl, irTemporary$default);
            } else if (!(irReturn instanceof IrBlock)) {
                return TuplesKt.to(irCompositeImpl, null);
            } else {
                irBlock = (IrStatementContainer) irReturn;
                irReturn = (IrStatement) CollectionsKt.lastOrNull((List<? extends Object>) irBlock.getStatements());
            }
        }
        return TuplesKt.to(irCompositeImpl, null);
    }

    public IrStatement visitProperty(IrProperty irProperty) {
        Scope.PropertyScope propertyScope = new Scope.PropertyScope(irProperty.getName());
        Scope scope = this.currentScope;
        this.currentScope = propertyScope;
        propertyScope.setParent(scope);
        propertyScope.setLevel(scope.getLevel() + 1);
        try {
            return super.visitProperty(irProperty);
        } finally {
            this.currentScope = scope;
        }
    }

    public IrStatement visitField(IrField irField) {
        Scope.FieldScope fieldScope = new Scope.FieldScope(irField.getName());
        Scope scope = this.currentScope;
        this.currentScope = fieldScope;
        fieldScope.setParent(scope);
        fieldScope.setLevel(scope.getLevel() + 1);
        try {
            return super.visitField(irField);
        } finally {
            this.currentScope = scope;
        }
    }

    public IrFile visitFile(IrFile irFile) {
        try {
            Scope.FileScope fileScope = new Scope.FileScope(irFile);
            Scope scope = this.currentScope;
            this.currentScope = fileScope;
            fileScope.setParent(scope);
            fileScope.setLevel(scope.getLevel() + 1);
            try {
                return super.visitFile(irFile);
            } finally {
                this.currentScope = scope;
            }
        } catch (ProcessCanceledException e) {
            throw e;
        } catch (Exception e2) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e2);
        }
    }

    public IrStatement visitDeclaration(IrDeclarationBase irDeclarationBase) {
        if (irDeclarationBase instanceof IrField ? true : irDeclarationBase instanceof IrProperty ? true : irDeclarationBase instanceof IrFunction ? true : irDeclarationBase instanceof IrClass) {
            return super.visitDeclaration(irDeclarationBase);
        }
        if (irDeclarationBase instanceof IrTypeAlias ? true : irDeclarationBase instanceof IrEnumEntry ? true : irDeclarationBase instanceof IrAnonymousInitializer ? true : irDeclarationBase instanceof IrTypeParameter ? true : irDeclarationBase instanceof IrLocalDelegatedProperty ? true : irDeclarationBase instanceof IrValueDeclaration) {
            return super.visitDeclaration(irDeclarationBase);
        }
        String simpleName = irDeclarationBase.getClass().getSimpleName();
        throw new IllegalStateException(("Unhandled declaration! " + simpleName).toString());
    }

    private final IrValueParameter nearestComposer() {
        return this.currentScope.getMyComposer();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ IrExpression irCurrentComposer$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, int i, int i2, IrValueParameter irValueParameter, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        if ((i3 & 4) != 0) {
            irValueParameter = composableFunctionBodyTransformer.nearestComposer();
        }
        return composableFunctionBodyTransformer.irCurrentComposer(i, i2, irValueParameter);
    }

    private final IrExpression irCurrentComposer(int i, int i2, IrValueParameter irValueParameter) {
        return new IrGetValueImpl(i, i2, irValueParameter.getSymbol(), (IrStatementOrigin) null, 8, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ IrExpression irCurrentComposer$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, Scope.BlockScope blockScope, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return composableFunctionBodyTransformer.irCurrentComposer(blockScope, i, i2);
    }

    private final IrExpression irCurrentComposer(Scope.BlockScope blockScope, int i, int i2) {
        IrValueParameter nearestComposer = blockScope.getNearestComposer();
        if (nearestComposer == null) {
            nearestComposer = nearestComposer();
        }
        return irCurrentComposer(i, i2, nearestComposer);
    }

    private final int sourceKey(IrElement irElement) {
        int hashCode = (AdditionalIrUtilsKt.getKotlinFqName(getCurrentFunctionScope().getFunction()).asString().hashCode() * 31) + irElement.getStartOffset();
        if (irElement instanceof IrConst) {
            int i = hashCode * 31;
            Object value = ((IrConst) irElement).getValue();
            return i + (value != null ? value.hashCode() : 1);
        }
        return hashCode;
    }

    private final int functionSourceKey() {
        IrFunction function = getCurrentFunctionScope().getFunction();
        if (function instanceof IrSimpleFunction) {
            return sourceKey((IrSimpleFunction) function);
        }
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(function.getClass());
        throw new IllegalStateException(("expected simple function: " + orCreateKotlinClass).toString());
    }

    private final IrConst<Integer> irSourceKey(IrElement irElement) {
        return IrConstImpl.Companion.int(-1, -1, getContext().getIrBuiltIns().getIntType(), sourceKey(irElement));
    }

    private final IrConst<Integer> irFunctionSourceKey() {
        return IrConstImpl.Companion.int(-1, -1, getContext().getIrBuiltIns().getIntType(), functionSourceKey());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ IrExpression irStartReplaceableGroup$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            irExpression = (IrExpression) composableFunctionBodyTransformer.irSourceKey(irElement);
        }
        return composableFunctionBodyTransformer.irStartReplaceableGroup(irElement, blockScope, irExpression, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? -1 : i2);
    }

    private final IrExpression irStartReplaceableGroup(IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression, int i, int i2) {
        IrCall irMethodCall = irMethodCall(irCurrentComposer(blockScope, i, i2), (IrFunction) getStartReplaceableFunction(), i, i2);
        irMethodCall.putValueArgument(0, irExpression);
        return irWithSourceInformation((IrExpression) irMethodCall, blockScope);
    }

    private final IrExpression irWithSourceInformation(IrExpression irExpression, Scope.BlockScope blockScope) {
        return getHasSourceInformation(blockScope) ? AbstractComposeLowering.irBlock$default(this, null, null, CollectionsKt.listOf((Object[]) new IrExpression[]{irExpression, irSourceInformation(blockScope)}), 3, null) : irExpression;
    }

    private final IrExpression irSourceInformation(Scope.BlockScope blockScope) {
        IrExpression irCall$default = irCall$default(this, getSourceInformationFunction(), 0, 0, 6, null);
        irCall$default.putValueArgument(0, irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null));
        recordSourceParameter(irCall$default, 1, blockScope);
        return irCall$default;
    }

    static /* synthetic */ IrExpression irSourceInformationMarkerStart$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression, int i, Object obj) {
        if ((i & 4) != 0) {
            irExpression = (IrExpression) composableFunctionBodyTransformer.irSourceKey(irElement);
        }
        return composableFunctionBodyTransformer.irSourceInformationMarkerStart(irElement, blockScope, irExpression);
    }

    private final IrExpression irSourceInformationMarkerStart(IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression) {
        IrExpression irCall = irCall((IrFunction) getSourceInformationMarkerStartFunction(), irElement.getStartOffset(), irElement.getEndOffset());
        irCall.putValueArgument(0, irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null));
        irCall.putValueArgument(1, irExpression);
        recordSourceParameter(irCall, 2, blockScope);
        return irCall;
    }

    private final IrExpression irIsTraceInProgress() {
        IrFunction isTraceInProgressFunction = isTraceInProgressFunction();
        return (IrExpression) (isTraceInProgressFunction != null ? irCall$default(this, isTraceInProgressFunction, 0, 0, 6, null) : null);
    }

    private final IrExpression irIfTraceInProgress(IrExpression irExpression) {
        IrExpression irIsTraceInProgress = irIsTraceInProgress();
        if (irIsTraceInProgress != null) {
            return irIf(irIsTraceInProgress, irExpression);
        }
        return null;
    }

    private final IrExpression irTraceEventStart(IrExpression irExpression, Scope.FunctionScope functionScope) {
        IrExpression irExpression2;
        IrExpression irExpression3;
        IrValueDeclaration irValueDeclaration;
        IrValueDeclaration irValueDeclaration2;
        IrSimpleFunction traceEventStartFunction = getTraceEventStartFunction();
        List<IrValueDeclaration> list = null;
        if (traceEventStartFunction != null) {
            IrDeclaration function = functionScope.getFunction();
            IrBody body = function.getBody();
            Intrinsics.checkNotNull(body);
            int startOffset = body.getStartOffset();
            IrBody body2 = function.getBody();
            Intrinsics.checkNotNull(body2);
            int endOffset = body2.getEndOffset();
            FqName kotlinFqName = AdditionalIrUtilsKt.getKotlinFqName((IrDeclarationParent) function);
            IrDeclaration irDeclaration = function;
            String str = kotlinFqName + " (" + IrDeclarationsKt.getName(IrUtilsKt.getFile(irDeclaration)) + ":" + IrUtilsKt.getFile(irDeclaration).getFileEntry().getLineNumber(startOffset) + ")";
            IrChangedBitMaskValue dirty = functionScope.getDirty();
            IrChangedBitMaskValue changedParameter = functionScope.getChangedParameter();
            if (dirty != null && dirty.getUsed()) {
                list = dirty.getDeclarations();
            } else if (changedParameter != null) {
                list = changedParameter.getDeclarations();
            }
            if (list == null || (irValueDeclaration2 = (IrValueDeclaration) CollectionsKt.getOrNull(list, 0)) == null || (irExpression2 = irGet(irValueDeclaration2)) == null) {
                irExpression2 = (IrExpression) irConst(-1);
            }
            if (list == null || (irValueDeclaration = (IrValueDeclaration) CollectionsKt.getOrNull(list, 1)) == null || (irExpression3 = irGet(irValueDeclaration)) == null) {
                irExpression3 = (IrExpression) irConst(-1);
            }
            IrCall irCall = irCall((IrFunction) traceEventStartFunction, startOffset, endOffset);
            irCall.putValueArgument(0, irExpression);
            irCall.putValueArgument(1, irExpression2);
            irCall.putValueArgument(2, irExpression3);
            irCall.putValueArgument(3, irConst(str));
            return irIfTraceInProgress((IrExpression) irCall);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irTraceEventEnd() {
        IrFunction traceEventEndFunction = getTraceEventEndFunction();
        if (traceEventEndFunction != null) {
            return irIfTraceInProgress((IrExpression) irCall$default(this, traceEventEndFunction, 0, 0, 6, null));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irSourceInformationMarkerEnd(IrElement irElement, Scope.BlockScope blockScope) {
        IrExpression irCall = irCall((IrFunction) getSourceInformationMarkerEndFunction(), irElement.getStartOffset(), irElement.getEndOffset());
        irCall.putValueArgument(0, irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null));
        return irCall;
    }

    private final IrExpression irStartDefaults(IrElement irElement) {
        return irMethodCall(irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null), (IrFunction) getStartDefaultsFunction(), irElement.getStartOffset(), irElement.getEndOffset());
    }

    static /* synthetic */ IrExpression irStartRestartGroup$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression, int i, Object obj) {
        if ((i & 4) != 0) {
            irExpression = (IrExpression) composableFunctionBodyTransformer.irSourceKey(irElement);
        }
        return composableFunctionBodyTransformer.irStartRestartGroup(irElement, blockScope, irExpression);
    }

    private final IrExpression irStartRestartGroup(IrElement irElement, Scope.BlockScope blockScope, IrExpression irExpression) {
        IrCall irMethodCall = irMethodCall(irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null), (IrFunction) getStartRestartGroupFunction(), irElement.getStartOffset(), irElement.getEndOffset());
        irMethodCall.putValueArgument(0, irExpression);
        Unit unit = Unit.INSTANCE;
        return irWithSourceInformation(irSet((IrValueDeclaration) nearestComposer(), (IrExpression) irMethodCall), blockScope);
    }

    private final IrExpression irEndRestartGroup(Scope.BlockScope blockScope) {
        return irMethodCall$default(this, irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null), getEndRestartGroupFunction(), 0, 0, 12, null);
    }

    private final IrExpression irCache(int i, int i2, IrType irType, IrExpression irExpression, IrExpression irExpression2) {
        IrSimpleFunctionSymbol referenceFunction = referenceFunction((IrFunctionSymbol) getCacheFunction().getSymbol());
        Intrinsics.checkNotNull(referenceFunction, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol");
        IrSimpleFunctionSymbol irSimpleFunctionSymbol = referenceFunction;
        IrExpression irCallImpl = new IrCallImpl(i, i2, irType, irSimpleFunctionSymbol, irSimpleFunctionSymbol.getOwner().getTypeParameters().size(), irSimpleFunctionSymbol.getOwner().getValueParameters().size(), (IrStatementOrigin) null, (IrClassSymbol) null, 192, (DefaultConstructorMarker) null);
        irCallImpl.setExtensionReceiver(irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null));
        irCallImpl.putValueArgument(0, irExpression);
        irCallImpl.putValueArgument(1, irExpression2);
        irCallImpl.putTypeArgument(0, irType);
        return irCallImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irChanged(IrExpression irExpression) {
        IrExpression unboxValueIfInline = unboxValueIfInline(irExpression);
        IrType type = unboxValueIfInline.getType();
        IrSimpleFunction irSimpleFunction = getChangedPrimitiveFunctions().get(toPrimitiveType(type));
        if (irSimpleFunction == null) {
            irSimpleFunction = IrTypeUtilsKt.isFunction(type) ? this.changedInstanceFunction : this.changedFunction;
        }
        IrExpression irMethodCall$default = irMethodCall$default(this, irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null), (IrFunction) irSimpleFunction, 0, 0, 12, null);
        irMethodCall$default.putValueArgument(0, unboxValueIfInline);
        return irMethodCall$default;
    }

    private final IrExpression irSkipToGroupEnd(int i, int i2) {
        return irMethodCall(irCurrentComposer$default(this, i, i2, (IrValueParameter) null, 4, (Object) null), (IrFunction) getSkipToGroupEndFunction(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ IrExpression irEndReplaceableGroup$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, int i, int i2, Scope.BlockScope blockScope, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return composableFunctionBodyTransformer.irEndReplaceableGroup(i, i2, blockScope);
    }

    private final IrExpression irEndReplaceableGroup(int i, int i2, Scope.BlockScope blockScope) {
        return irMethodCall(irCurrentComposer(blockScope, i, i2), (IrFunction) getEndReplaceableFunction(), i, i2);
    }

    private final IrExpression irEndDefaults() {
        return irMethodCall$default(this, irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null), getEndDefaultsFunction(), 0, 0, 12, null);
    }

    private final IrExpression irStartMovableGroup(IrElement irElement, IrExpression irExpression, Scope.BlockScope blockScope) {
        IrCall irMethodCall = irMethodCall(irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null), (IrFunction) getStartMovableFunction(), irElement.getStartOffset(), irElement.getEndOffset());
        irMethodCall.putValueArgument(0, irSourceKey(irElement));
        irMethodCall.putValueArgument(1, irExpression);
        return irWithSourceInformation((IrExpression) irMethodCall, blockScope);
    }

    private final IrExpression irEndMovableGroup(Scope.BlockScope blockScope) {
        return irMethodCall$default(this, irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null), getEndMovableFunction(), 0, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irEndToMarker(IrExpression irExpression, Scope.BlockScope blockScope) {
        IrExpression irCurrentComposer$default = irCurrentComposer$default(this, blockScope, 0, 0, 3, (Object) null);
        IrFunction endToMarkerFunction = getEndToMarkerFunction();
        Intrinsics.checkNotNull(endToMarkerFunction);
        IrExpression irMethodCall$default = irMethodCall$default(this, irCurrentComposer$default, endToMarkerFunction, 0, 0, 12, null);
        irMethodCall$default.putValueArgument(0, irExpression);
        return irMethodCall$default;
    }

    private final IrExpression irJoinKeyChain(List<? extends IrExpression> list) {
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            IrCall irMethodCall$default = irMethodCall$default(this, irCurrentComposer$default(this, 0, 0, (IrValueParameter) null, 7, (Object) null), getJoinKeyFunction(), 0, 0, 12, null);
            irMethodCall$default.putValueArgument(0, (IrExpression) next);
            irMethodCall$default.putValueArgument(1, (IrExpression) it.next());
            next = (IrExpression) irMethodCall$default;
        }
        return (IrExpression) next;
    }

    private final IrExpression irSafeCall(IrExpression irExpression, IrFunctionSymbol irFunctionSymbol, IrExpression... irExpressionArr) {
        int i = 0;
        IrElement irTemporary$default = irTemporary$default(this, irExpression, "safe_receiver", (IrType) null, false, false, 28, (Object) null);
        ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this;
        IrStatementOrigin irStatementOrigin = IrStatementOrigin.SAFE_CALL.INSTANCE;
        IrElement[] irElementArr = new IrElement[2];
        irElementArr[0] = irTemporary$default;
        IrValueDeclaration irValueDeclaration = (IrValueDeclaration) irTemporary$default;
        IrExpression irEqual = irEqual(irGet(irValueDeclaration), (IrExpression) irNull());
        IrExpression irNull = irNull();
        IrExpression irCall$default = AbstractComposeLowering.irCall$default(composableFunctionBodyTransformer, irFunctionSymbol, null, null, null, new IrExpression[0], 14, null);
        irCall$default.setDispatchReceiver(irGet(irValueDeclaration));
        int length = irExpressionArr.length;
        int i2 = 0;
        while (i < length) {
            irCall$default.putValueArgument(i2, irExpressionArr[i]);
            i++;
            i2++;
        }
        Unit unit = Unit.INSTANCE;
        irElementArr[1] = AbstractComposeLowering.irIfThenElse$default(composableFunctionBodyTransformer, null, irEqual, irNull, irCall$default, 0, 0, 49, null);
        return AbstractComposeLowering.irBlock$default(composableFunctionBodyTransformer, null, irStatementOrigin, CollectionsKt.listOf((Object[]) irElementArr), 1, null);
    }

    static /* synthetic */ IrCall irCall$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrFunction irFunction, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = -1;
        }
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return composableFunctionBodyTransformer.irCall(irFunction, i, i2);
    }

    private final IrCall irCall(IrFunction irFunction, int i, int i2) {
        IrType returnType = irFunction.getReturnType();
        IrSimpleFunctionSymbol referenceFunction = referenceFunction(irFunction.getSymbol());
        Intrinsics.checkNotNull(referenceFunction, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol");
        IrSimpleFunctionSymbol irSimpleFunctionSymbol = referenceFunction;
        return new IrCallImpl(i, i2, returnType, irSimpleFunctionSymbol, irSimpleFunctionSymbol.getOwner().getTypeParameters().size(), irSimpleFunctionSymbol.getOwner().getValueParameters().size(), (IrStatementOrigin) null, (IrClassSymbol) null, 192, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ IrCall irMethodCall$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrExpression irExpression, IrFunction irFunction, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = -1;
        }
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        return composableFunctionBodyTransformer.irMethodCall(irExpression, irFunction, i, i2);
    }

    private final IrCall irMethodCall(IrExpression irExpression, IrFunction irFunction, int i, int i2) {
        IrCall irCall = irCall(irFunction, i, i2);
        irCall.setDispatchReceiver(irExpression);
        return irCall;
    }

    public static /* synthetic */ IrVariableImpl irTemporary$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrExpression irExpression, String str, IrType irType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            irType = irExpression.getType();
        }
        return composableFunctionBodyTransformer.irTemporary(irExpression, str2, irType, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    public final IrVariableImpl irTemporary(IrExpression irExpression, String str, IrType irType, boolean z, boolean z2) {
        Scope.FunctionScope currentFunctionScope = getCurrentFunctionScope();
        if (!z2 || str == null) {
            str = currentFunctionScope.getNameForTemporary(str);
        }
        return AbstractComposeLowering.irTemporary$default(this, irExpression, str, irType, z, null, 16, null);
    }

    private final IrExpression withReplaceableGroupStatements(IrBlock irBlock, final Scope.BlockScope blockScope) {
        getCurrentFunctionScope().getMetrics().recordGroup();
        blockScope.realizeGroup(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$withReplaceableGroupStatements$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return ComposableFunctionBodyTransformer.irEndReplaceableGroup$default(ComposableFunctionBodyTransformer.this, 0, 0, blockScope, 3, null);
            }
        });
        if (endsWithReturnOrJump((IrExpression) irBlock)) {
            return new IrBlockImpl(irBlock.getStartOffset(), irBlock.getEndOffset(), irBlock.getType(), irBlock.getOrigin(), CollectionsKt.plus((Collection) CollectionsKt.listOf(irStartReplaceableGroup$default(this, (IrElement) irBlock, blockScope, null, 0, 0, 28, null)), (Iterable) irBlock.getStatements()));
        }
        return new IrBlockImpl(irBlock.getStartOffset(), irBlock.getEndOffset(), irBlock.getType(), irBlock.getOrigin(), CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(irStartReplaceableGroup$default(this, (IrElement) irBlock, blockScope, null, irBlock.getStartOffset(), irBlock.getEndOffset(), 4, null)), (Iterable) irBlock.getStatements()), (Iterable) CollectionsKt.listOf(irEndReplaceableGroup(irBlock.getStartOffset(), irBlock.getEndOffset(), blockScope))));
    }

    private final IrExpression asReplaceableGroup(IrExpression irExpression, final Scope.BlockScope blockScope) {
        getCurrentFunctionScope().getMetrics().recordGroup();
        if (!blockScope.getHasComposableCalls() && !blockScope.getHasReturn() && !blockScope.getHasJump()) {
            return wrap$default(this, irExpression, CollectionsKt.listOf((Object[]) new IrExpression[]{irStartReplaceableGroup$default(this, (IrElement) irExpression, blockScope, null, irExpression.getStartOffset(), irExpression.getEndOffset(), 4, null), irEndReplaceableGroup(irExpression.getStartOffset(), irExpression.getEndOffset(), blockScope)}), null, 2, null);
        }
        blockScope.realizeGroup(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$asReplaceableGroup$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return ComposableFunctionBodyTransformer.irEndReplaceableGroup$default(ComposableFunctionBodyTransformer.this, 0, 0, blockScope, 3, null);
            }
        });
        if (endsWithReturnOrJump(irExpression)) {
            return wrap$default(this, irExpression, CollectionsKt.listOf(irStartReplaceableGroup$default(this, (IrElement) irExpression, blockScope, null, 0, 0, 28, null)), null, 2, null);
        }
        return wrap(irExpression, CollectionsKt.listOf(irStartReplaceableGroup$default(this, (IrElement) irExpression, blockScope, null, irExpression.getStartOffset(), irExpression.getEndOffset(), 4, null)), CollectionsKt.listOf(irEndReplaceableGroup(irExpression.getStartOffset(), irExpression.getEndOffset(), blockScope)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final IrBlockImpl variablePrefix(IrExpression irExpression, IrVariable irVariable) {
        return new IrBlockImpl(irExpression.getStartOffset(), irExpression.getEndOffset(), irExpression.getType(), (IrStatementOrigin) null, CollectionsKt.listOf((Object[]) new IrElement[]{irVariable, irExpression}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ IrExpression wrap$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrExpression irExpression, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return composableFunctionBodyTransformer.wrap(irExpression, list, list2);
    }

    private final IrExpression wrap(IrExpression irExpression, List<? extends IrExpression> list, List<? extends IrExpression> list2) {
        if (list2.isEmpty() || IrTypePredicatesKt.isNothing(irExpression.getType()) || IrTypePredicatesKt.isUnit(irExpression.getType())) {
            return wrap((IrStatement) irExpression, irExpression.getType(), list, list2);
        }
        IrVariableImpl irTemporary$default = irTemporary$default(this, irExpression, "group", (IrType) null, false, false, 28, (Object) null);
        return wrap((IrStatement) irTemporary$default, irExpression.getType(), list, CollectionsKt.plus((Collection<? extends IrExpression>) list2, irGet((IrValueDeclaration) irTemporary$default)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ IrExpression wrap$default(ComposableFunctionBodyTransformer composableFunctionBodyTransformer, IrStatement irStatement, IrType irType, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return composableFunctionBodyTransformer.wrap(irStatement, irType, list, list2);
    }

    private final IrExpression wrap(IrStatement irStatement, IrType irType, List<? extends IrExpression> list, List<? extends IrExpression> list2) {
        return new IrBlockImpl(irStatement.getStartOffset(), irStatement.getEndOffset(), irType, (IrStatementOrigin) null, CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends IrStatement>) list, irStatement), (Iterable) list2));
    }

    private final IrExpression asCoalescableGroup(final IrExpression irExpression, final Scope.BlockScope blockScope) {
        final FunctionMetrics metrics = getCurrentFunctionScope().getMetrics();
        final IrContainerExpression mutableStatementContainer = mutableStatementContainer();
        final IrContainerExpression mutableStatementContainer2 = mutableStatementContainer();
        encounteredCoalescableGroup(blockScope, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$asCoalescableGroup$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (mutableStatementContainer.getStatements().isEmpty()) {
                    metrics.recordGroup();
                    mutableStatementContainer.getStatements().add(ComposableFunctionBodyTransformer.irStartReplaceableGroup$default(this, irExpression, blockScope, null, 0, 0, 28, null));
                    mutableStatementContainer2.getStatements().add(ComposableFunctionBodyTransformer.irEndReplaceableGroup$default(this, 0, 0, blockScope, 3, null));
                }
            }
        }, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$asCoalescableGroup$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return ComposableFunctionBodyTransformer.irEndReplaceableGroup$default(ComposableFunctionBodyTransformer.this, 0, 0, blockScope, 3, null);
            }
        });
        return wrap(irExpression, CollectionsKt.listOf(mutableStatementContainer), CollectionsKt.listOf(mutableStatementContainer2));
    }

    private final IrContainerExpression mutableStatementContainer() {
        IrContainerExpression mutableStatementContainer;
        mutableStatementContainer = ComposableFunctionBodyTransformerKt.mutableStatementContainer(getContext());
        return mutableStatementContainer;
    }

    private final void encounteredComposableCall(boolean z, boolean z2) {
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.FunctionScope) {
                Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                functionScope.recordComposableCall(z, z2);
                if (!functionScope.isInlinedLambda()) {
                    return;
                }
            } else if (scope instanceof Scope.BlockScope) {
                ((Scope.BlockScope) scope).recordComposableCall(z, z2);
            } else if (scope instanceof Scope.ClassScope) {
                return;
            }
            z = true;
        }
    }

    private final void recordCallInSource(IrElement irElement) {
        Scope.SourceLocation sourceLocation = null;
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.FunctionScope) {
                sourceLocation = ((Scope.FunctionScope) scope).recordSourceLocation(irElement, sourceLocation);
            } else if (scope instanceof Scope.BlockScope) {
                sourceLocation = ((Scope.BlockScope) scope).recordSourceLocation(irElement, sourceLocation);
            } else if (scope instanceof Scope.ClassScope) {
                return;
            }
        }
    }

    private final void encounteredCapturedComposableCall() {
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.CaptureScope) {
                ((Scope.CaptureScope) scope).markCapturedComposableCall();
                return;
            }
        }
    }

    private final void encounteredCoalescableGroup(Scope.BlockScope blockScope, Function0<Unit> function0, Function0<? extends IrExpression> function02) {
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (!(scope instanceof Scope.CallScope ? true : scope instanceof Scope.ReturnScope)) {
                if (scope instanceof Scope.FunctionScope) {
                    Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                    functionScope.markCoalescableGroup(blockScope, function0, function02);
                    if (!functionScope.isInlinedLambda()) {
                        return;
                    }
                } else if (scope instanceof Scope.BlockScope) {
                    ((Scope.BlockScope) scope).markCoalescableGroup(blockScope, function0, function02);
                    return;
                } else {
                    throw new IllegalStateException("Unexpected scope type".toString());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope] */
    private final void encounteredReturn(IrReturnTargetSymbol irReturnTargetSymbol, final Function1<? super IrExpression, Unit> function1) {
        ?? r0 = this.currentScope;
        ArrayList<Scope.BlockScope> arrayList = new ArrayList();
        boolean z = false;
        for (Scope.FunctionScope functionScope = r0; functionScope != null; functionScope = functionScope.getParent()) {
            if (functionScope instanceof Scope.FunctionScope) {
                Scope.FunctionScope functionScope2 = functionScope;
                if (Intrinsics.areEqual(functionScope2.getFunction(), irReturnTargetSymbol.getOwner())) {
                    if (z && getRollbackGroupMarkerEnabled()) {
                        Scope scope = this.currentScope;
                        final Scope.FunctionScope functionScope3 = scope instanceof Scope.BlockScope ? (Scope.BlockScope) scope : null;
                        if (functionScope3 == null) {
                            functionScope3 = functionScope;
                        }
                        if (functionScope2.isInlinedLambda()) {
                            function1.invoke(irEndToMarker(irGet((IrValueDeclaration) functionScope2.allocateMarker()), functionScope3));
                        } else {
                            final IrVariable allocateMarker = functionScope2.allocateMarker();
                            functionScope2.markReturn(new Function1<IrExpression, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$encounteredReturn$2
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(IrExpression irExpression) {
                                    invoke2(irExpression);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                                public final void invoke2(IrExpression irExpression) {
                                    IrExpression irEndToMarker;
                                    Function1<IrExpression, Unit> function12 = function1;
                                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this;
                                    irEndToMarker = composableFunctionBodyTransformer.irEndToMarker(composableFunctionBodyTransformer.irGet((IrValueDeclaration) allocateMarker), functionScope3);
                                    function12.invoke(irEndToMarker);
                                    function1.invoke(irExpression);
                                }
                            });
                        }
                    } else {
                        for (Scope.BlockScope blockScope : arrayList) {
                            blockScope.markReturn(function1);
                        }
                        functionScope2.markReturn(function1);
                    }
                    functionScope2.updateIntrinsiceRememberSafety(false);
                    return;
                } else if (functionScope2.isInlinedLambda() && functionScope2.getInComposableCall()) {
                    z = true;
                }
            } else if (functionScope instanceof Scope.BlockScope) {
                arrayList.add(functionScope);
            }
        }
    }

    private final void encounteredJump(IrBreakContinue irBreakContinue, Function1<? super IrExpression, Unit> function1) {
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.ClassScope) {
                throw new IllegalStateException("Unexpected Class Scope encountered".toString());
            }
            if (scope instanceof Scope.FunctionScope) {
                if (!((Scope.FunctionScope) scope).isInlinedLambda()) {
                    throw new IllegalStateException("Unexpected Function Scope encountered".toString());
                }
            } else if (scope instanceof Scope.LoopScope) {
                Scope.LoopScope loopScope = (Scope.LoopScope) scope;
                loopScope.markJump(irBreakContinue, function1);
                if (Intrinsics.areEqual(irBreakContinue.getLoop(), loopScope.getLoop())) {
                    return;
                }
            } else if (scope instanceof Scope.BlockScope) {
                ((Scope.BlockScope) scope).markJump(function1);
            }
        }
    }

    private final <T extends Scope> Pair<T, IrExpression> transformWithScope(IrExpression irExpression, T t) {
        Scope scope = this.currentScope;
        try {
            this.currentScope = t;
            t.setParent(scope);
            t.setLevel(scope.getLevel() + 1);
            return TuplesKt.to(t, irExpression.transform((IrElementTransformer) this, (Object) null));
        } finally {
            this.currentScope = scope;
        }
    }

    private final <T extends Scope> T withScope(T t, Function0<Unit> function0) {
        Scope scope = this.currentScope;
        this.currentScope = t;
        t.setParent(scope);
        t.setLevel(scope.getLevel() + 1);
        try {
            function0.invoke();
            return t;
        } finally {
            InlineMarker.finallyStart(1);
            this.currentScope = scope;
            InlineMarker.finallyEnd(1);
        }
    }

    private final <R> R inScope(Scope scope, Function0<? extends R> function0) {
        Scope scope2 = this.currentScope;
        this.currentScope = scope;
        scope.setParent(scope2);
        scope.setLevel(scope2.getLevel() + 1);
        try {
            return function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            this.currentScope = scope2;
            InlineMarker.finallyEnd(1);
        }
    }

    private final void forEach(Scope scope, Function1<? super Scope, Unit> function1) {
        while (scope != null) {
            function1.invoke(scope);
            scope = scope.getParent();
        }
    }

    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$ParamMeta;", "", "stability", "Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "isVararg", "", "isProvided", "isStatic", "isCertain", "maskSlot", "", "maskParam", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", "(Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;ZZZZILandroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;)V", "()Z", "setCertain", "(Z)V", "setProvided", "setStatic", "setVararg", "getMaskParam", "()Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", "setMaskParam", "(Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;)V", "getMaskSlot", "()I", "setMaskSlot", "(I)V", "getStability", "()Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "setStability", "(Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class ParamMeta {
        private boolean isCertain;
        private boolean isProvided;
        private boolean isStatic;
        private boolean isVararg;
        private IrChangedBitMaskValue maskParam;
        private int maskSlot;
        private Stability stability;

        public ParamMeta() {
            this(null, false, false, false, false, 0, null, 127, null);
        }

        public static /* synthetic */ ParamMeta copy$default(ParamMeta paramMeta, Stability stability, boolean z, boolean z2, boolean z3, boolean z4, int i, IrChangedBitMaskValue irChangedBitMaskValue, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stability = paramMeta.stability;
            }
            if ((i2 & 2) != 0) {
                z = paramMeta.isVararg;
            }
            boolean z5 = z;
            if ((i2 & 4) != 0) {
                z2 = paramMeta.isProvided;
            }
            boolean z6 = z2;
            if ((i2 & 8) != 0) {
                z3 = paramMeta.isStatic;
            }
            boolean z7 = z3;
            if ((i2 & 16) != 0) {
                z4 = paramMeta.isCertain;
            }
            boolean z8 = z4;
            if ((i2 & 32) != 0) {
                i = paramMeta.maskSlot;
            }
            int i3 = i;
            if ((i2 & 64) != 0) {
                irChangedBitMaskValue = paramMeta.maskParam;
            }
            return paramMeta.copy(stability, z5, z6, z7, z8, i3, irChangedBitMaskValue);
        }

        public final Stability component1() {
            return this.stability;
        }

        public final boolean component2() {
            return this.isVararg;
        }

        public final boolean component3() {
            return this.isProvided;
        }

        public final boolean component4() {
            return this.isStatic;
        }

        public final boolean component5() {
            return this.isCertain;
        }

        public final int component6() {
            return this.maskSlot;
        }

        public final IrChangedBitMaskValue component7() {
            return this.maskParam;
        }

        public final ParamMeta copy(Stability stability, boolean z, boolean z2, boolean z3, boolean z4, int i, IrChangedBitMaskValue irChangedBitMaskValue) {
            return new ParamMeta(stability, z, z2, z3, z4, i, irChangedBitMaskValue);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ParamMeta) {
                ParamMeta paramMeta = (ParamMeta) obj;
                return Intrinsics.areEqual(this.stability, paramMeta.stability) && this.isVararg == paramMeta.isVararg && this.isProvided == paramMeta.isProvided && this.isStatic == paramMeta.isStatic && this.isCertain == paramMeta.isCertain && this.maskSlot == paramMeta.maskSlot && Intrinsics.areEqual(this.maskParam, paramMeta.maskParam);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.stability.hashCode() * 31;
            boolean z = this.isVararg;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode + i) * 31;
            boolean z2 = this.isProvided;
            int i3 = z2;
            if (z2 != 0) {
                i3 = 1;
            }
            int i4 = (i2 + i3) * 31;
            boolean z3 = this.isStatic;
            int i5 = z3;
            if (z3 != 0) {
                i5 = 1;
            }
            int i6 = (i4 + i5) * 31;
            boolean z4 = this.isCertain;
            int i7 = (((i6 + (z4 ? 1 : z4 ? 1 : 0)) * 31) + this.maskSlot) * 31;
            IrChangedBitMaskValue irChangedBitMaskValue = this.maskParam;
            return i7 + (irChangedBitMaskValue == null ? 0 : irChangedBitMaskValue.hashCode());
        }

        public String toString() {
            Stability stability = this.stability;
            boolean z = this.isVararg;
            boolean z2 = this.isProvided;
            boolean z3 = this.isStatic;
            boolean z4 = this.isCertain;
            int i = this.maskSlot;
            IrChangedBitMaskValue irChangedBitMaskValue = this.maskParam;
            return "ParamMeta(stability=" + stability + ", isVararg=" + z + ", isProvided=" + z2 + ", isStatic=" + z3 + ", isCertain=" + z4 + ", maskSlot=" + i + ", maskParam=" + irChangedBitMaskValue + ")";
        }

        public ParamMeta(Stability stability, boolean z, boolean z2, boolean z3, boolean z4, int i, IrChangedBitMaskValue irChangedBitMaskValue) {
            this.stability = stability;
            this.isVararg = z;
            this.isProvided = z2;
            this.isStatic = z3;
            this.isCertain = z4;
            this.maskSlot = i;
            this.maskParam = irChangedBitMaskValue;
        }

        public /* synthetic */ ParamMeta(Stability stability, boolean z, boolean z2, boolean z3, boolean z4, int i, IrChangedBitMaskValue irChangedBitMaskValue, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Stability.Companion.getUnstable() : stability, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) == 0 ? z4 : false, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? null : irChangedBitMaskValue);
        }

        public final Stability getStability() {
            return this.stability;
        }

        public final void setStability(Stability stability) {
            this.stability = stability;
        }

        public final boolean isVararg() {
            return this.isVararg;
        }

        public final void setVararg(boolean z) {
            this.isVararg = z;
        }

        public final boolean isProvided() {
            return this.isProvided;
        }

        public final void setProvided(boolean z) {
            this.isProvided = z;
        }

        public final boolean isStatic() {
            return this.isStatic;
        }

        public final void setStatic(boolean z) {
            this.isStatic = z;
        }

        public final boolean isCertain() {
            return this.isCertain;
        }

        public final void setCertain(boolean z) {
            this.isCertain = z;
        }

        public final int getMaskSlot() {
            return this.maskSlot;
        }

        public final void setMaskSlot(int i) {
            this.maskSlot = i;
        }

        public final IrChangedBitMaskValue getMaskParam() {
            return this.maskParam;
        }

        public final void setMaskParam(IrChangedBitMaskValue irChangedBitMaskValue) {
            this.maskParam = irChangedBitMaskValue;
        }
    }

    private final ParamMeta paramMetaOf(IrExpression irExpression, boolean z) {
        ParamMeta paramMeta = new ParamMeta(null, false, z, false, false, 0, null, 123, null);
        populateParamMeta(irExpression, paramMeta);
        return paramMeta;
    }

    private final void populateParamMeta(IrExpression irExpression, ParamMeta paramMeta) {
        paramMeta.setStability(StabilityKt.stabilityOf(irExpression));
        if (isStatic(irExpression)) {
            paramMeta.setStatic(true);
        } else if (irExpression instanceof IrGetValue) {
            IrVariable owner = ((IrGetValue) irExpression).getSymbol().getOwner();
            if (owner instanceof IrValueParameter) {
                extractParamMetaFromScopes(paramMeta, owner);
            } else if (owner instanceof IrVariable) {
                IrVariable irVariable = owner;
                if (irVariable.isConst()) {
                    paramMeta.setStatic(true);
                } else if (irVariable.isVar() || irVariable.getInitializer() == null) {
                } else {
                    IrExpression initializer = irVariable.getInitializer();
                    Intrinsics.checkNotNull(initializer);
                    populateParamMeta(initializer, paramMeta);
                }
            }
        }
    }

    public IrExpression visitBlock(IrBlock irBlock) {
        IrExpression irExpression;
        IrStatementOrigin origin = irBlock.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP.INSTANCE)) {
            List statements = irBlock.getStatements();
            if (!(statements.size() == 2)) {
                throw new IllegalArgumentException("Expected 2 statements in for-loop block".toString());
            }
            Object obj = statements.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrVariable");
            IrVariable irVariable = (IrVariable) obj;
            if (!Intrinsics.areEqual(irVariable.getOrigin(), IrDeclarationOrigin.FOR_LOOP_ITERATOR.INSTANCE)) {
                throw new IllegalArgumentException("Expected FOR_LOOP_ITERATOR origin for iterator variable".toString());
            }
            IrElementTransformer irElementTransformer = (IrElementTransformer) this;
            IrElement transform = irVariable.transform(irElementTransformer, (Object) null);
            Intrinsics.checkNotNull(transform, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrVariable");
            IrElement irElement = (IrVariable) transform;
            Object obj2 = statements.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrWhileLoop");
            IrWhileLoop irWhileLoop = (IrWhileLoop) obj2;
            if (!Intrinsics.areEqual(irWhileLoop.getOrigin(), IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE)) {
                throw new IllegalArgumentException("Expected FOR_LOOP_INNER_WHILE origin for while loop".toString());
            }
            IrBlock transform2 = irWhileLoop.transform(irElementTransformer, (Object) null);
            if (Intrinsics.areEqual(irElement, irVariable) && Intrinsics.areEqual(transform2, irWhileLoop)) {
                irExpression = (IrContainerExpression) irBlock;
            } else if (transform2 instanceof IrBlock) {
                IrBlock irBlock2 = transform2;
                if (!(irBlock2.getStatements().size() == 3)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Object obj3 = irBlock2.getStatements().get(0);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrContainerExpression");
                Object obj4 = irBlock2.getStatements().get(1);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrWhileLoop");
                Object obj5 = irBlock2.getStatements().get(2);
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrContainerExpression");
                IrExpression mutableStatementContainer = mutableStatementContainer();
                mutableStatementContainer.getStatements().addAll(CollectionsKt.listOf((Object[]) new IrExpression[]{(IrContainerExpression) obj3, irBlock(irBlock.getType(), (IrStatementOrigin) IrStatementOrigin.FOR_LOOP.INSTANCE, CollectionsKt.listOf((Object[]) new IrElement[]{irElement, (IrWhileLoop) obj4})), (IrContainerExpression) obj5}));
                irExpression = mutableStatementContainer;
            } else {
                throw new IllegalStateException("Expected transformed loop to be an IrBlock".toString());
            }
            return irExpression;
        } else if (Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE)) {
            return super.visitBlock(irBlock);
        } else {
            return super.visitBlock(irBlock);
        }
    }

    public IrExpression visitCall(IrCall irCall) {
        if (isComposableCall(irCall) || isSyntheticComposableCall(irCall)) {
            return visitComposableCall(irCall);
        }
        if (irCall.getSymbol().getOwner().isInline()) {
            Scope.CaptureScope captureScope = new Scope.CaptureScope();
            Scope scope = this.currentScope;
            this.currentScope = captureScope;
            captureScope.setParent(scope);
            captureScope.setLevel(scope.getLevel() + 1);
            try {
                transformChildrenVoid((IrElement) irCall);
                this.currentScope = scope;
                Scope.CaptureScope captureScope2 = captureScope;
                if (captureScope2.getHasCapturedComposableCall()) {
                    return asCoalescableGroup((IrExpression) irCall, captureScope2);
                }
                return (IrExpression) irCall;
            } catch (Throwable th) {
                this.currentScope = scope;
                throw th;
            }
        } else if (isComposableSingletonGetter(irCall)) {
            IrPropertySymbol correspondingPropertySymbol = irCall.getSymbol().getOwner().getCorrespondingPropertySymbol();
            IrProperty irProperty = correspondingPropertySymbol != null ? (IrProperty) correspondingPropertySymbol.getOwner() : null;
            if (irProperty != null) {
                transformChildrenVoid((IrElement) irProperty);
            }
            return super.visitCall(irCall);
        } else {
            return super.visitCall(irCall);
        }
    }

    private final IrExpression visitComposableCall(IrCall irCall) {
        FqName kotlinFqName = AdditionalIrUtilsKt.getKotlinFqName(irCall.getSymbol().getOwner());
        if (Intrinsics.areEqual(kotlinFqName, ComposeFqNames.INSTANCE.getRemember())) {
            if (this.intrinsicRememberEnabled) {
                return visitRememberCall(irCall);
            }
            return visitNormalComposableCall(irCall);
        }
        if (!Intrinsics.areEqual(kotlinFqName, ComposeFqNames.INSTANCE.getKey()) && !Intrinsics.areEqual(kotlinFqName, DecoyFqNames.INSTANCE.getKey())) {
            return visitNormalComposableCall(irCall);
        }
        return visitKeyCall(irCall);
    }

    private final IrExpression visitNormalComposableCall(IrCall irCall) {
        boolean z;
        int i;
        int changedParamCount;
        int i2;
        int i3;
        IrExpression variablePrefix;
        Scope.CallScope callScope = new Scope.CallScope(irCall, this);
        Scope scope = this.currentScope;
        Scope.CallScope callScope2 = callScope;
        this.currentScope = callScope2;
        callScope2.setParent(scope);
        callScope2.setLevel(scope.getLevel() + 1);
        try {
            transformChildrenVoid((IrElement) irCall);
            Unit unit = Unit.INSTANCE;
            this.currentScope = scope;
            encounteredComposableCall(!getHasReadOnlyAnnotation(irCall.getSymbol().getOwner()), false);
            IrFunction irFunction = (IrSimpleFunction) irCall.getSymbol().getOwner();
            int size = irFunction.getValueParameters().size();
            int contextReceiverParametersCount = irFunction.getContextReceiverParametersCount();
            List<IrValueParameter> valueParameters = irFunction.getValueParameters();
            if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
                for (IrValueParameter irValueParameter : valueParameters) {
                    if (Intrinsics.areEqual(irValueParameter.getName(), KtxNameConventions.INSTANCE.getDEFAULT_PARAMETER())) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (!z && isInvoke(irCall)) {
                int i4 = size - contextReceiverParametersCount;
                int changedParamCountFromTotal = ComposableFunctionBodyTransformerKt.changedParamCountFromTotal(ComposableFunctionBodyTransformerKt.getThisParamCount(irFunction) + i4);
                i3 = (i4 - 1) - changedParamCountFromTotal;
                changedParamCount = changedParamCountFromTotal;
                i2 = 0;
            } else {
                List valueParameters2 = irFunction.getValueParameters();
                ListIterator listIterator = valueParameters2.listIterator(valueParameters2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (!StringsKt.startsWith$default((CharSequence) ((IrValueParameter) listIterator.previous()).getName().asString(), (char) Typography.dollar, false, 2, (Object) null)) {
                            i = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                int i5 = i != -1 ? (i + 1) - contextReceiverParametersCount : 0;
                int defaultParamCount = z ? ComposableFunctionBodyTransformerKt.defaultParamCount(contextReceiverParametersCount + i5) : 0;
                changedParamCount = ComposableFunctionBodyTransformerKt.changedParamCount(i5, ComposableFunctionBodyTransformerKt.getThisParamCount(irFunction));
                int i6 = i5;
                i2 = defaultParamCount;
                i3 = i6;
            }
            int i7 = i3 + contextReceiverParametersCount;
            int i8 = i7 + 1;
            int i9 = changedParamCount + i8;
            int i10 = i2 + i9;
            if (!(size == i10)) {
                throw new IllegalArgumentException(("Expected " + i10 + " params for " + irFunction.getName() + ", but got " + size).toString());
            }
            IntRange until = RangesKt.until(i9, size);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                arrayList.add(irCall.getValueArgument(((IntIterator) it).nextInt()));
            }
            ArrayList arrayList2 = arrayList;
            boolean z2 = !arrayList2.isEmpty();
            ArrayList<IrConst> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (IrConst irConst : arrayList3) {
                if (!(irConst instanceof IrConst)) {
                    throw new IllegalStateException("Expected default mask to be a const".toString());
                }
                Object value = irConst.getValue();
                Integer num = value instanceof Integer ? (Integer) value : null;
                if (num == null) {
                    throw new IllegalStateException("Expected default mask to be an Int".toString());
                }
                arrayList4.add(Integer.valueOf(num.intValue()));
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (int i11 = 0; i11 < i7; i11++) {
                IrExpression valueArgument = irCall.getValueArgument(i11);
                if (valueArgument == null) {
                    if (((IrValueParameter) irCall.getSymbol().getOwner().getValueParameters().get(i11)).getVarargElementType() == null) {
                        throw new IllegalStateException("Unexpected null argument for composable call".toString());
                    }
                    arrayList7.add(new ParamMeta(null, true, false, false, false, 0, null, 125, null));
                } else if (i11 < contextReceiverParametersCount) {
                    arrayList6.add(paramMetaOf(valueArgument, true));
                } else {
                    arrayList7.add(paramMetaOf(valueArgument, ((z2 ? ((Number) arrayList5.get(ComposableFunctionBodyTransformerKt.defaultsParamIndex(i11))).intValue() : 0) & (1 << ComposableFunctionBodyTransformerKt.defaultsBitIndex(i11))) == 0));
                }
            }
            IrExpression extensionReceiver = irCall.getExtensionReceiver();
            ParamMeta paramMetaOf = extensionReceiver != null ? paramMetaOf(extensionReceiver, true) : null;
            IrExpression dispatchReceiver = irCall.getDispatchReceiver();
            int i12 = 0;
            for (Object obj : buildChangedParamsForCall(arrayList6, arrayList7, paramMetaOf, dispatchReceiver != null ? paramMetaOf(dispatchReceiver, true) : null)) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                irCall.putValueArgument(i12 + i8, (IrExpression) obj);
                i12 = i13;
            }
            getCurrentFunctionScope().getMetrics().recordComposableCall(irCall, arrayList7);
            getMetrics().recordComposableCall(irCall, arrayList7);
            recordCallInSource((IrElement) irCall);
            IrVariable marker = callScope.getMarker();
            if (marker != null && (variablePrefix = variablePrefix((IrExpression) irCall, marker)) != null) {
                return variablePrefix;
            }
            return (IrExpression) irCall;
        } catch (Throwable th) {
            this.currentScope = scope;
            throw th;
        }
    }

    private final boolean canElideRememberGroup() {
        for (Scope scope = this.currentScope; scope != null; scope = ((Scope.CaptureScope) scope).getParent()) {
            if (scope instanceof Scope.FunctionScope) {
                Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                return functionScope.isIntrinsiceRememberSafe() && !functionScope.isInlinedLambda();
            } else if (scope instanceof Scope.ParametersScope) {
                return ((Scope.ParametersScope) scope).isIntrinsiceRememberSafe();
            } else {
                if (!(scope instanceof Scope.CaptureScope)) {
                    break;
                }
            }
        }
        return false;
    }

    private final IrExpression visitRememberCall(IrCall irCall) {
        Object next;
        IrExpression irExpression;
        if (canElideRememberGroup()) {
            ArrayList arrayList = new ArrayList();
            int valueArgumentsCount = irCall.getValueArgumentsCount();
            boolean z = false;
            IrExpression irExpression2 = null;
            for (int i = 0; i < valueArgumentsCount; i++) {
                IrValueParameter irValueParameter = (IrValueParameter) irCall.getSymbol().getOwner().getValueParameters().get(i);
                IrExpression valueArgument = irCall.getValueArgument(i);
                if (valueArgument == null) {
                    throw new IllegalStateException("Unexpected null argument found on key call".toString());
                }
                if (StringsKt.startsWith$default((CharSequence) irValueParameter.getName().asString(), (char) Typography.dollar, false, 2, (Object) null)) {
                    break;
                }
                if (Intrinsics.areEqual(irValueParameter.getName().getIdentifier(), "calculation")) {
                    irExpression2 = valueArgument;
                } else if (!(valueArgument instanceof IrVararg)) {
                    arrayList.add(valueArgument);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (IrExpression irExpression3 : ((IrVararg) valueArgument).getElements()) {
                        if (irExpression3 instanceof IrSpreadElement) {
                            z = true;
                            irExpression = valueArgument;
                        } else {
                            irExpression = irExpression3 instanceof IrExpression ? irExpression3 : null;
                        }
                        if (irExpression != null) {
                            arrayList2.add(irExpression);
                        }
                    }
                    arrayList.addAll(arrayList2);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.set(i2, ((IrExpression) arrayList.get(i2)).transform((IrElementTransformer) this, (Object) null));
            }
            if (irExpression2 == null) {
                encounteredComposableCall(true, false);
                recordCallInSource((IrElement) irCall);
                return (IrExpression) irCall;
            } else if (z || !canElideRememberGroup()) {
                encounteredComposableCall(true, false);
                recordCallInSource((IrElement) irCall);
                irExpression2.transform((IrElementTransformer) this, (Object) null);
                return (IrExpression) irCall;
            } else {
                encounteredComposableCall(false, true);
                ArrayList<IrExpression> arrayList3 = arrayList;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (IrExpression irExpression4 : arrayList3) {
                    arrayList4.add(paramMetaOf(irExpression4, true));
                }
                buildChangedParamsForCall(CollectionsKt.emptyList(), arrayList4, null, null);
                KAnnotatedElement kAnnotatedElement = getUpdateChangedFlagsFunction() == null ? (KFunction) new ComposableFunctionBodyTransformer$visitRememberCall$changedTestFunction$1(this) : (KFunction) new ComposableFunctionBodyTransformer$visitRememberCall$changedTestFunction$2(this);
                ArrayList arrayList5 = new ArrayList();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    IrExpression invoke = ((Function1) kAnnotatedElement).invoke((ComposableFunctionBodyTransformer$visitRememberCall$changedTestFunction$2) it.next());
                    if (invoke != null) {
                        arrayList5.add(invoke);
                    }
                }
                Iterator it2 = arrayList5.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    while (it2.hasNext()) {
                        next = (IrExpression) irBooleanOr((IrExpression) next, (IrExpression) it2.next());
                    }
                } else {
                    next = null;
                }
                IrExpression irExpression5 = (IrExpression) next;
                if (irExpression5 == null) {
                    irExpression5 = (IrExpression) irConst(false);
                }
                return irCache(irCall.getStartOffset(), irCall.getEndOffset(), irCall.getType(), irExpression5, irExpression2.transform((IrElementTransformer) this, (Object) null));
            }
        }
        return visitNormalComposableCall(irCall);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irChangedOrInferredChanged(IrExpression irExpression) {
        ParamMeta paramMetaOf = paramMetaOf(irExpression, true);
        IrChangedBitMaskValue maskParam = paramMetaOf.getMaskParam();
        if (paramMetaOf.isStatic()) {
            return null;
        }
        if (paramMetaOf.isCertain() && StabilityKt.knownStable(paramMetaOf.getStability()) && (maskParam instanceof IrChangedBitMaskVariable)) {
            return irEqual(((IrChangedBitMaskVariable) maskParam).irIsolateBitsAtSlot(paramMetaOf.getMaskSlot(), true), (IrExpression) irConst(ParamState.Different.bitsForSlot(paramMetaOf.getMaskSlot())));
        }
        if (paramMetaOf.isCertain() && !StabilityKt.knownUnstable(paramMetaOf.getStability()) && (maskParam instanceof IrChangedBitMaskVariable)) {
            IrChangedBitMaskVariable irChangedBitMaskVariable = (IrChangedBitMaskVariable) maskParam;
            return irOrOr(irEqual(irChangedBitMaskVariable.irIsolateBitsAtSlot(paramMetaOf.getMaskSlot(), true), (IrExpression) irConst(ParamState.Different.bitsForSlot(paramMetaOf.getMaskSlot()))), irAndAnd(irNotEqual(irChangedBitMaskVariable.irSlotAnd(paramMetaOf.getMaskSlot(), StabilityBits.UNSTABLE.getBits()), (IrExpression) irConst(0)), irChanged(irExpression)));
        } else if (paramMetaOf.isCertain() && !StabilityKt.knownUnstable(paramMetaOf.getStability()) && maskParam != null) {
            return irOrOr(irAndAnd((IrExpression) irGreater((IrExpression) irXor(maskParam.irIsolateBitsAtSlot(paramMetaOf.getMaskSlot(), true), (IrExpression) irConst(ComposableFunctionBodyTransformerKt.bitsForSlot(3, paramMetaOf.getMaskSlot()))), (IrExpression) irConst(ComposableFunctionBodyTransformerKt.bitsForSlot(2, paramMetaOf.getMaskSlot()))), irChanged(irExpression)), irEqual(maskParam.irIsolateBitsAtSlot(paramMetaOf.getMaskSlot(), false), (IrExpression) irConst(ParamState.Different.bitsForSlot(paramMetaOf.getMaskSlot()))));
        } else {
            return irChanged(irExpression);
        }
    }

    private final IrExpression visitKeyCall(IrCall irCall) {
        encounteredComposableCall(true, false);
        ArrayList arrayList = new ArrayList();
        int valueArgumentsCount = irCall.getValueArgumentsCount();
        IrVararg irVararg = null;
        for (int i = 0; i < valueArgumentsCount; i++) {
            IrValueParameter irValueParameter = (IrValueParameter) irCall.getSymbol().getOwner().getValueParameters().get(i);
            IrVararg valueArgument = irCall.getValueArgument(i);
            if (valueArgument == null) {
                throw new IllegalStateException("Unexpected null argument found on key call".toString());
            }
            if (StringsKt.startsWith$default((CharSequence) irValueParameter.getName().asString(), (char) Typography.dollar, false, 2, (Object) null)) {
                break;
            }
            if (Intrinsics.areEqual(irValueParameter.getName().getIdentifier(), "block")) {
                irVararg = valueArgument;
            } else if (!(valueArgument instanceof IrVararg)) {
                arrayList.add(valueArgument);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (IrExpression irExpression : valueArgument.getElements()) {
                    IrExpression irExpression2 = irExpression instanceof IrExpression ? irExpression : null;
                    if (irExpression2 != null) {
                        arrayList2.add(irExpression2);
                    }
                }
                arrayList.addAll(arrayList2);
            }
        }
        IrExpression mutableStatementContainer = mutableStatementContainer();
        IrExpression mutableStatementContainer2 = mutableStatementContainer();
        if (!(irVararg instanceof IrFunctionExpression)) {
            throw new IllegalStateException(("Expected function expression but was " + (irVararg != null ? Reflection.getOrCreateKotlinClass(irVararg.getClass()) : null)).toString());
        }
        IrBody body = ((IrFunctionExpression) irVararg).getFunction().getBody();
        Intrinsics.checkNotNull(body);
        Pair asBodyAndResultVar$default = asBodyAndResultVar$default(this, body, null, 1, null);
        IrExpression irExpression3 = (IrContainerExpression) asBodyAndResultVar$default.component1();
        IrVariable irVariable = (IrVariable) asBodyAndResultVar$default.component2();
        Scope.BranchScope branchScope = new Scope.BranchScope();
        Scope scope = this.currentScope;
        this.currentScope = branchScope;
        branchScope.setParent(scope);
        branchScope.setLevel(scope.getLevel() + 1);
        try {
            irExpression3.transform((IrElementTransformer) this, (Object) null);
            this.currentScope = scope;
            Scope.BranchScope branchScope2 = branchScope;
            IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irExpression3, new IrElementTransformerVoid() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$visitKeyCall$3
                public IrStatement visitFunction(IrFunction irFunction) {
                    if (ComposableFunctionBodyTransformer.this.inlineLambdaInfo.isInlineLambda(irFunction)) {
                        return super.visitFunction(irFunction);
                    }
                    return (IrStatement) irFunction;
                }

                public IrExpression visitGetValue(IrGetValue irGetValue) {
                    super.visitGetValue(irGetValue);
                    IrValueDeclaration owner = irGetValue.getSymbol().getOwner();
                    if ((owner instanceof IrValueParameter) && Intrinsics.areEqual(owner.getName(), KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER())) {
                        return ComposableFunctionBodyTransformer.irCurrentComposer$default(ComposableFunctionBodyTransformer.this, 0, 0, (IrValueParameter) null, 7, (Object) null);
                    }
                    return (IrExpression) irGetValue;
                }
            });
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this;
            IrType type = irCall.getType();
            IrExpression[] irExpressionArr = new IrExpression[6];
            irExpressionArr[0] = mutableStatementContainer;
            IrElement irElement = (IrElement) irCall;
            ArrayList<IrExpression> arrayList3 = arrayList;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (IrExpression irExpression4 : arrayList3) {
                arrayList4.add(irExpression4.transform((IrElementTransformer) this, (Object) null));
            }
            Scope.BranchScope branchScope3 = branchScope2;
            irExpressionArr[1] = irStartMovableGroup(irElement, irJoinKeyChain(arrayList4), branchScope3);
            irExpressionArr[2] = irExpression3;
            irExpressionArr[3] = irEndMovableGroup(branchScope3);
            irExpressionArr[4] = mutableStatementContainer2;
            irExpressionArr[5] = irVariable != null ? irGet((IrValueDeclaration) irVariable) : null;
            return AbstractComposeLowering.irBlock$default(composableFunctionBodyTransformer, type, null, CollectionsKt.listOfNotNull((Object[]) irExpressionArr), 2, null);
        } catch (Throwable th) {
            this.currentScope = scope;
            throw th;
        }
    }

    private final boolean extractParamMetaFromScopes(ParamMeta paramMeta, IrValueDeclaration irValueDeclaration) {
        int indexOf;
        IrDeclarationParent parent = irValueDeclaration.getParent();
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.FunctionScope) {
                Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                if (Intrinsics.areEqual(functionScope.getFunction(), parent)) {
                    if (functionScope.isComposable() && (indexOf = CollectionsKt.indexOf((List<? extends IrValueDeclaration>) functionScope.getAllTrackedParams(), irValueDeclaration)) != -1) {
                        paramMeta.setCertain(true);
                        paramMeta.setMaskParam(functionScope.getDirty());
                        paramMeta.setMaskSlot(indexOf);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private final List<IrExpression> buildChangedParamsForCall(List<ParamMeta> list, List<ParamMeta> list2, ParamMeta paramMeta, ParamMeta paramMeta2) {
        List plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(paramMeta), (Iterable) list), (Iterable) list2), (Iterable) CollectionsKt.listOfNotNull(paramMeta2));
        int changedParamCount = ComposableFunctionBodyTransformerKt.changedParamCount(plus.size(), 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < changedParamCount; i++) {
            int i2 = i * 10;
            arrayList.add(buildChangedParamForCall(plus.subList(i2, Math.min(i2 + 10, plus.size()))));
        }
        return arrayList;
    }

    private final IrExpression buildChangedParamForCall(List<ParamMeta> list) {
        int bitsForSlot;
        ArrayList<IrExpression> arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ParamMeta paramMeta = (ParamMeta) obj;
            Stability stability = paramMeta.getStability();
            if (StabilityKt.knownUnstable(stability)) {
                i2 = StabilityBits.UNSTABLE.bitsForSlot(i) | i2;
            } else {
                if (StabilityKt.knownStable(stability)) {
                    i2 |= StabilityBits.STABLE.bitsForSlot(i);
                } else {
                    IrExpression irStableExpression = irStableExpression(stability, new Function1<IrTypeParameter, IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$buildChangedParamForCall$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final IrExpression invoke(IrTypeParameter irTypeParameter) {
                            IrExpression irTypeParameterStability;
                            irTypeParameterStability = ComposableFunctionBodyTransformer.this.irTypeParameterStability(irTypeParameter);
                            return irTypeParameterStability;
                        }
                    });
                    if (irStableExpression != null) {
                        if (i != 0) {
                            IrType intType = getContext().getIrBuiltIns().getIntType();
                            irStableExpression = (IrExpression) irCall(binaryOperator(intType, OperatorNameConventions.SHL, intType), null, irStableExpression, null, irConst(i * 3));
                        }
                        arrayList.add(irStableExpression);
                    }
                }
                if (paramMeta.isVararg()) {
                    bitsForSlot = ParamState.Uncertain.bitsForSlot(i);
                } else if (!paramMeta.isProvided()) {
                    bitsForSlot = ParamState.Uncertain.bitsForSlot(i);
                } else if (paramMeta.isStatic()) {
                    bitsForSlot = ParamState.Static.bitsForSlot(i);
                } else if (!paramMeta.isCertain()) {
                    bitsForSlot = ParamState.Uncertain.bitsForSlot(i);
                } else {
                    IrChangedBitMaskValue maskParam = paramMeta.getMaskParam();
                    if (maskParam == null) {
                        throw new IllegalStateException("Mask param required if param is Certain".toString());
                    }
                    int maskSlot = paramMeta.getMaskSlot();
                    if (!(maskSlot != -1)) {
                        throw new IllegalArgumentException("invalid parent slot for Certain param".toString());
                    }
                    arrayList.add(irAnd((IrExpression) irConst(ParamState.Mask.bitsForSlot(i)), maskParam.irShiftBits(maskSlot, i)));
                }
                i2 |= bitsForSlot;
            }
            i = i3;
        }
        if (arrayList.isEmpty()) {
            return irConst(i2);
        }
        if (i2 == 0) {
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object obj2 = it.next();
            while (it.hasNext()) {
                obj2 = (IrExpression) irOr((IrExpression) obj2, (IrExpression) it.next());
            }
            return (IrExpression) obj2;
        }
        IrExpression irConst = irConst(i2);
        for (IrExpression irExpression : arrayList) {
            irConst = (IrExpression) irOr(irConst, irExpression);
        }
        return irConst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrExpression irTypeParameterStability(IrTypeParameter irTypeParameter) {
        for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
            if (scope instanceof Scope.FunctionScope) {
                Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                if (functionScope.isComposable()) {
                    IrFunction function = functionScope.getFunction();
                    IrChangedBitMaskValue dirty = functionScope.getDirty();
                    if (dirty == null) {
                        dirty = functionScope.getChangedParameter();
                    }
                    if (dirty != null && (true ^ function.getTypeParameters().isEmpty())) {
                        for (IrValueParameter irValueParameter : function.getValueParameters()) {
                            if (Intrinsics.areEqual(IrTypesKt.getClassifierOrNull(irValueParameter.getType()), irTypeParameter.getSymbol())) {
                                int indexOf = functionScope.getAllTrackedParams().indexOf(irValueParameter);
                                if (indexOf == -1) {
                                    return null;
                                }
                                return irAnd((IrExpression) irConst(StabilityBits.UNSTABLE.bitsForSlot(0)), dirty.irShiftBits(indexOf, 0));
                            }
                        }
                        continue;
                    }
                } else {
                    continue;
                }
            } else {
                if (scope instanceof Scope.RootScope ? true : scope instanceof Scope.FileScope ? true : scope instanceof Scope.ClassScope) {
                    break;
                }
            }
        }
        return null;
    }

    public IrExpression visitGetValue(IrGetValue irGetValue) {
        IrValueDeclaration owner = irGetValue.getSymbol().getOwner();
        if (owner instanceof IrValueParameter) {
            IrDeclarationParent parent = owner.getParent();
            for (Scope scope = this.currentScope; scope != null; scope = scope.getParent()) {
                if (scope instanceof Scope.FunctionScope) {
                    Scope.FunctionScope functionScope = (Scope.FunctionScope) scope;
                    if (Intrinsics.areEqual(functionScope.getFunction(), parent)) {
                        int indexOf = functionScope.getAllTrackedParams().indexOf(owner);
                        if (indexOf != -1) {
                            functionScope.getUsedParams()[indexOf] = true;
                        }
                        return (IrExpression) irGetValue;
                    }
                }
            }
        }
        return (IrExpression) irGetValue;
    }

    public IrExpression visitReturn(IrReturn irReturn) {
        if (isInComposableScope()) {
            Scope.ReturnScope returnScope = new Scope.ReturnScope(irReturn);
            Scope scope = this.currentScope;
            Scope.ReturnScope returnScope2 = returnScope;
            this.currentScope = returnScope2;
            returnScope2.setParent(scope);
            returnScope2.setLevel(scope.getLevel() + 1);
            try {
                transformChildrenVoid((IrElement) irReturn);
                this.currentScope = scope;
                final IrExpression mutableStatementContainer = mutableStatementContainer();
                encounteredReturn(irReturn.getReturnTargetSymbol(), new Function1<IrExpression, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$visitReturn$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(IrExpression irExpression) {
                        invoke2(irExpression);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(IrExpression irExpression) {
                        mutableStatementContainer.getStatements().add(irExpression);
                    }
                });
                if (!returnScope.getHasComposableCalls() && ComposableFunctionBodyTransformerKt.isUnitOrNullableUnit(irReturn.getValue().getType())) {
                    return wrap$default(this, (IrExpression) irReturn, CollectionsKt.listOf(mutableStatementContainer), null, 2, null);
                }
                IrStatement irTemporary$default = irTemporary$default(this, irReturn.getValue(), "return", (IrType) null, false, false, 28, (Object) null);
                return wrap$default(this, irTemporary$default, irReturn.getType(), null, CollectionsKt.listOf((Object[]) new IrExpression[]{mutableStatementContainer, new IrReturnImpl(irReturn.getStartOffset(), irReturn.getEndOffset(), irReturn.getType(), irReturn.getReturnTargetSymbol(), irGet((IrValueDeclaration) irTemporary$default))}), 2, null);
            } catch (Throwable th) {
                this.currentScope = scope;
                throw th;
            }
        }
        return super.visitReturn(irReturn);
    }

    public IrExpression visitBreakContinue(IrBreakContinue irBreakContinue) {
        if (isInComposableScope()) {
            final IrContainerExpression mutableStatementContainer = mutableStatementContainer();
            encounteredJump(irBreakContinue, new Function1<IrExpression, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$visitBreakContinue$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IrExpression irExpression) {
                    invoke2(irExpression);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(IrExpression irExpression) {
                    mutableStatementContainer.getStatements().add(irExpression);
                }
            });
            return wrap$default(this, (IrExpression) irBreakContinue, CollectionsKt.listOf(mutableStatementContainer), null, 2, null);
        }
        return super.visitBreakContinue(irBreakContinue);
    }

    public IrExpression visitDoWhileLoop(IrDoWhileLoop irDoWhileLoop) {
        return !isInComposableScope() ? super.visitDoWhileLoop(irDoWhileLoop) : handleLoop((IrLoop) irDoWhileLoop);
    }

    public IrExpression visitWhileLoop(IrWhileLoop irWhileLoop) {
        return !isInComposableScope() ? super.visitWhileLoop(irWhileLoop) : handleLoop((IrLoop) irWhileLoop);
    }

    private final IrExpression handleLoop(IrLoop irLoop) {
        Scope.LoopScope loopScope = new Scope.LoopScope(irLoop);
        Scope scope = this.currentScope;
        Scope.LoopScope loopScope2 = loopScope;
        this.currentScope = loopScope2;
        loopScope2.setParent(scope);
        loopScope2.setLevel(scope.getLevel() + 1);
        try {
            irLoop.setCondition(irLoop.getCondition().transform((IrElementTransformer) this, (Object) null));
            if (loopScope.getNeedsGroupPerIteration() && loopScope.getHasComposableCalls()) {
                irLoop.setCondition(asReplaceableGroup(irLoop.getCondition(), loopScope));
            }
            IrExpression body = irLoop.getBody();
            irLoop.setBody(body != null ? body.transform((IrElementTransformer) this, (Object) null) : null);
            if (loopScope.getNeedsGroupPerIteration() && loopScope.getHasComposableCalls()) {
                IrExpression body2 = irLoop.getBody();
                if (body2 instanceof IrBlock) {
                    irLoop.setBody(withReplaceableGroupStatements((IrBlock) body2, loopScope));
                } else {
                    irLoop.setBody(body2 != null ? asReplaceableGroup(body2, loopScope) : null);
                }
            }
            this.currentScope = scope;
            if (!loopScope.getNeedsGroupPerIteration() && loopScope.getHasComposableCalls()) {
                loopScope.realizeAllDirectChildren();
                return asCoalescableGroup((IrExpression) irLoop, loopScope);
            }
            return (IrExpression) irLoop;
        } catch (Throwable th) {
            this.currentScope = scope;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010a A[Catch: all -> 0x023b, TryCatch #0 {all -> 0x023b, blocks: (B:7:0x0047, B:8:0x0055, B:10:0x005b, B:12:0x0063, B:13:0x0066, B:15:0x006c, B:17:0x0098, B:18:0x009a, B:19:0x00b6, B:22:0x00fa, B:27:0x0104, B:29:0x010a, B:30:0x010c), top: B:75:0x0047 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.jetbrains.kotlin.ir.expressions.IrExpression visitWhen(org.jetbrains.kotlin.ir.expressions.IrWhen r23) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.visitWhen(org.jetbrains.kotlin.ir.expressions.IrWhen):org.jetbrains.kotlin.ir.expressions.IrExpression");
    }

    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010#$%&'()*+,-./012B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u0082\u0001\u00073456\u000678¨\u00069"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "", "name", "", "(Ljava/lang/String;)V", "fileScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FileScope;", "getFileScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FileScope;", "functionScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "getFunctionScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "isInComposable", "", "()Z", "level", "", "getLevel", "()I", "setLevel", "(I)V", "myComposer", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "getMyComposer", "()Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "getName", "()Ljava/lang/String;", "nearestComposer", "getNearestComposer", "parent", "getParent", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "setParent", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;)V", "BlockScope", "BranchScope", "CallScope", "CaptureScope", "ClassScope", "ComposableLambdaScope", "FieldScope", "FileScope", "FunctionScope", "LoopScope", "ParametersScope", "PropertyScope", "ReturnScope", "RootScope", "SourceLocation", "WhenScope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$CallScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ClassScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FieldScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$PropertyScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$RootScope;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static abstract class Scope {
        private int level;
        private final String name;
        private Scope parent;

        public /* synthetic */ Scope(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public boolean isInComposable() {
            return false;
        }

        private Scope(String str) {
            this.name = str;
        }

        public final String getName() {
            return this.name;
        }

        public final Scope getParent() {
            return this.parent;
        }

        public final void setParent(Scope scope) {
            this.parent = scope;
        }

        public final int getLevel() {
            return this.level;
        }

        public final void setLevel(int i) {
            this.level = i;
        }

        public FunctionScope getFunctionScope() {
            Scope scope = this.parent;
            if (scope != null) {
                return scope.getFunctionScope();
            }
            return null;
        }

        public FileScope getFileScope() {
            Scope scope = this.parent;
            if (scope != null) {
                return scope.getFileScope();
            }
            return null;
        }

        public IrValueParameter getNearestComposer() {
            Scope scope = this.parent;
            if (scope != null) {
                return scope.getNearestComposer();
            }
            return null;
        }

        public final IrValueParameter getMyComposer() {
            IrValueParameter nearestComposer = getNearestComposer();
            if (nearestComposer != null) {
                return nearestComposer;
            }
            throw new IllegalStateException("Not in a composable function".toString());
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", "", "element", "Lorg/jetbrains/kotlin/ir/IrElement;", "(Lorg/jetbrains/kotlin/ir/IrElement;)V", "getElement", "()Lorg/jetbrains/kotlin/ir/IrElement;", "repeatable", "", "getRepeatable", "()Z", "<set-?>", "used", "getUsed", "markUsed", "", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static class SourceLocation {
            private final IrElement element;
            private boolean used;

            public boolean getRepeatable() {
                return false;
            }

            public SourceLocation(IrElement irElement) {
                this.element = irElement;
            }

            public final IrElement getElement() {
                return this.element;
            }

            public final boolean getUsed() {
                return this.used;
            }

            public final void markUsed() {
                this.used = true;
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$RootScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "()V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class RootScope extends Scope {
            public RootScope() {
                super("<root>", null);
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010?\u001a\u00020+J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\"H\u0016J\u0012\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010A\u001a\u00020\"H\u0016J\b\u0010D\u001a\u00020CH\u0002J\u000e\u0010E\u001a\u00020)2\u0006\u0010F\u001a\u00020)J\u0010\u0010G\u001a\u00020C2\b\u0010H\u001a\u0004\u0018\u00010CJ\b\u0010I\u001a\u00020)H\u0002J\b\u0010J\u001a\u00020)H\u0002J\n\u0010K\u001a\u0004\u0018\u00010CH\u0002J\b\u0010L\u001a\u00020CH\u0002J\r\u0010M\u001a\u00020CH\u0000¢\u0006\u0002\bNJ\u0010\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0014\u0010&\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0011\u0010'\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b'\u0010$R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0013R\u001e\u00106\u001a\u00020)2\u0006\u0010\f\u001a\u00020)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001e\u00109\u001a\u00020)2\u0006\u0010\f\u001a\u00020)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u00108R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010;\u001a\u00020<¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006S"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", SentryStackFrame.JsonKeys.FUNCTION, "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "transformer", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;)V", "allTrackedParams", "", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "getAllTrackedParams", "()Ljava/util/List;", "<set-?>", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", "changedParameter", "getChangedParameter", "()Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", "composerParameter", "getComposerParameter", "()Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "Landroidx/compose/compiler/plugins/kotlin/lower/IrDefaultBitMaskValue;", "defaultParameter", "getDefaultParameter", "()Landroidx/compose/compiler/plugins/kotlin/lower/IrDefaultBitMaskValue;", "dirty", "getDirty", "setDirty", "(Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;)V", "getFunction", "()Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "functionScope", "getFunctionScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FunctionScope;", "inComposableCall", "", "getInComposableCall", "()Z", "isComposable", "isInComposable", "isInlinedLambda", "lastTemporaryIndex", "", "marker", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "markerPreamble", "Lorg/jetbrains/kotlin/ir/expressions/IrContainerExpression;", "getMarkerPreamble", "()Lorg/jetbrains/kotlin/ir/expressions/IrContainerExpression;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/FunctionMetrics;", "getMetrics", "()Landroidx/compose/compiler/plugins/kotlin/FunctionMetrics;", "nearestComposer", "getNearestComposer", "realValueParamCount", "getRealValueParamCount", "()I", "slotCount", "getSlotCount", "usedParams", "", "getUsedParams", InstrSupport.INITMETHOD_DESC, "allocateMarker", "calculateHasSourceInformation", "sourceInformationEnabled", "calculateSourceInfo", "", "callInformation", "defaultIndexForSlotIndex", FirebaseAnalytics.Param.INDEX, "getNameForTemporary", "nameHint", "nextTemporaryIndex", "packageHash", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "parameterInformation", "sourceFileInformation", "sourceFileInformation$compiler_hosted", "sourceLocationOf", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/IrElement;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class FunctionScope extends BlockScope {
            private final List<IrValueParameter> allTrackedParams;
            private IrChangedBitMaskValue changedParameter;
            private IrValueParameter composerParameter;
            private IrDefaultBitMaskValue defaultParameter;
            private IrChangedBitMaskValue dirty;
            private final IrFunction function;
            private final boolean isComposable;
            private int lastTemporaryIndex;
            private IrVariable marker;
            private final IrContainerExpression markerPreamble;
            private final FunctionMetrics metrics;
            private int realValueParamCount;
            private int slotCount;
            private final ComposableFunctionBodyTransformer transformer;
            private final boolean[] usedParams;

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public FunctionScope getFunctionScope() {
                return this;
            }

            public final IrFunction getFunction() {
                return this.function;
            }

            public FunctionScope(IrFunction irFunction, ComposableFunctionBodyTransformer composableFunctionBodyTransformer) {
                super("fun " + irFunction.getName().asString());
                IrContainerExpression mutableStatementContainer;
                this.function = irFunction;
                this.transformer = composableFunctionBodyTransformer;
                this.metrics = composableFunctionBodyTransformer.metricsFor(irFunction);
                mutableStatementContainer = ComposableFunctionBodyTransformerKt.mutableStatementContainer(composableFunctionBodyTransformer.getContext());
                this.markerPreamble = mutableStatementContainer;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = irFunction.getValueParameters().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IrValueParameter irValueParameter = (IrValueParameter) it.next();
                    String asString = irValueParameter.getName().asString();
                    if (Intrinsics.areEqual(asString, KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER().getIdentifier())) {
                        this.composerParameter = irValueParameter;
                    } else if (StringsKt.startsWith$default(asString, KtxNameConventions.INSTANCE.getDEFAULT_PARAMETER().getIdentifier(), false, 2, (Object) null)) {
                        arrayList.add(irValueParameter);
                    } else if (StringsKt.startsWith$default(asString, KtxNameConventions.INSTANCE.getCHANGED_PARAMETER().getIdentifier(), false, 2, (Object) null)) {
                        arrayList2.add(irValueParameter);
                    } else if (!StringsKt.startsWith$default(asString, "$context_receiver_", false, 2, (Object) null) && !StringsKt.startsWith$default(asString, "$anonymous$parameter", false, 2, (Object) null) && !StringsKt.startsWith$default(asString, "$name$for$destructuring", false, 2, (Object) null) && !StringsKt.startsWith$default(asString, "$noName_", false, 2, (Object) null) && !Intrinsics.areEqual(asString, "$this")) {
                        this.realValueParamCount++;
                    }
                }
                int i = this.realValueParamCount;
                this.slotCount = i;
                this.slotCount = i + this.function.getContextReceiverParametersCount();
                if (this.function.getExtensionReceiverParameter() != null) {
                    this.slotCount++;
                }
                if (this.function.getDispatchReceiverParameter() != null) {
                    this.slotCount++;
                } else if (Intrinsics.areEqual(this.function.getOrigin(), IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA.INSTANCE)) {
                    this.slotCount++;
                }
                this.changedParameter = this.composerParameter != null ? new IrChangedBitMaskValueImpl(arrayList2, this.slotCount) : null;
                this.defaultParameter = arrayList.isEmpty() ^ true ? new IrDefaultBitMaskValueImpl(arrayList, this.function.getContextReceiverParametersCount() + this.realValueParamCount) : null;
                this.isComposable = this.composerParameter != null;
                this.allTrackedParams = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(this.function.getExtensionReceiverParameter()), (Iterable) CollectionsKt.take(this.function.getValueParameters(), this.function.getContextReceiverParametersCount() + this.realValueParamCount)), (Iterable) CollectionsKt.listOfNotNull(this.function.getDispatchReceiverParameter()));
                int i2 = this.slotCount;
                boolean[] zArr = new boolean[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    zArr[i3] = false;
                }
                this.usedParams = zArr;
                if (this.isComposable && Intrinsics.areEqual(this.function.getOrigin(), IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA.INSTANCE)) {
                    zArr[this.slotCount - 1] = true;
                }
            }

            public final boolean isInlinedLambda() {
                return this.transformer.inlineLambdaInfo.isInlineLambda(this.function);
            }

            public final boolean getInComposableCall() {
                IrCall expression;
                Scope parent = getParent();
                CallScope callScope = parent instanceof CallScope ? (CallScope) parent : null;
                if (callScope == null || (expression = callScope.getExpression()) == null) {
                    return false;
                }
                ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this.transformer;
                return composableFunctionBodyTransformer.isComposableCall(expression) || composableFunctionBodyTransformer.isSyntheticComposableCall(expression);
            }

            public final FunctionMetrics getMetrics() {
                return this.metrics;
            }

            private final int nextTemporaryIndex() {
                int i = this.lastTemporaryIndex;
                this.lastTemporaryIndex = i + 1;
                return i;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope, androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public boolean isInComposable() {
                if (this.isComposable) {
                    return true;
                }
                if (this.transformer.inlineLambdaInfo.preservesComposableScope(this.function)) {
                    Scope parent = getParent();
                    if (parent != null && parent.isInComposable()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public IrValueParameter getNearestComposer() {
                IrValueParameter irValueParameter = this.composerParameter;
                return irValueParameter == null ? super.getNearestComposer() : irValueParameter;
            }

            public final IrValueParameter getComposerParameter() {
                return this.composerParameter;
            }

            public final IrDefaultBitMaskValue getDefaultParameter() {
                return this.defaultParameter;
            }

            public final IrChangedBitMaskValue getChangedParameter() {
                return this.changedParameter;
            }

            public final int getRealValueParamCount() {
                return this.realValueParamCount;
            }

            public final int getSlotCount() {
                return this.slotCount;
            }

            public final IrChangedBitMaskValue getDirty() {
                return this.dirty;
            }

            public final void setDirty(IrChangedBitMaskValue irChangedBitMaskValue) {
                this.dirty = irChangedBitMaskValue;
            }

            public final IrContainerExpression getMarkerPreamble() {
                return this.markerPreamble;
            }

            public final IrVariable allocateMarker() {
                IrVariable irVariable = this.marker;
                if (irVariable == null) {
                    Scope parent = getParent();
                    if (isInlinedLambda() && !this.isComposable && (parent instanceof CallScope)) {
                        return ((CallScope) parent).allocateMarker();
                    }
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this.transformer;
                    IrVariable irTemporary$default = AbstractComposeLowering.irTemporary$default(composableFunctionBodyTransformer, composableFunctionBodyTransformer.irCurrentMarker(getMyComposer()), getNameForTemporary("marker"), null, false, null, 28, null);
                    this.markerPreamble.getStatements().add(irTemporary$default);
                    IrVariable irVariable2 = irTemporary$default;
                    this.marker = irVariable2;
                    return irVariable2;
                }
                return irVariable;
            }

            private final String parameterInformation() {
                IrDeclarationWithName irDeclarationWithName;
                FqName fqNameWhenAvailable;
                String replacePrefix;
                StringBuilder sb = new StringBuilder("P(");
                ArrayList arrayList = new ArrayList();
                for (Object obj : this.function.getValueParameters()) {
                    if (true ^ StringsKt.startsWith$default(((IrValueParameter) obj).getName().asString(), "$", false, 2, (Object) null)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                int i = 0;
                for (Object obj2 : arrayList3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList4.add(new Pair(Integer.valueOf(i), (IrValueParameter) obj2));
                    i = i2;
                }
                List sortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$FunctionScope$parameterInformation$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((IrValueParameter) ((Pair) t).getSecond()).getName().asString(), ((IrValueParameter) ((Pair) t2).getSecond()).getName().asString());
                    }
                });
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
                int i3 = 0;
                for (Object obj3 : sortedWith) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList5.add(new Pair(((Pair) obj3).getFirst(), Integer.valueOf(i3)));
                    i3 = i4;
                }
                Pair[] pairArr = (Pair[]) arrayList5.toArray(new Pair[0]);
                Map mapOf = MapsKt.mapOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                int size = arrayList2.size();
                Integer[] numArr = new Integer[size];
                for (int i5 = 0; i5 < size; i5++) {
                    numArr[i5] = Integer.valueOf(i5);
                }
                List mutableList = ArraysKt.toMutableList(numArr);
                Ref.IntRef intRef = new Ref.IntRef();
                boolean z = false;
                int i6 = 0;
                for (Object obj4 : arrayList3) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    IrValueParameter irValueParameter = (IrValueParameter) obj4;
                    int intValue = ((Number) CollectionsKt.first((List<? extends Object>) mutableList)).intValue();
                    Integer num = (Integer) mapOf.get(Integer.valueOf(i6));
                    if (num != null && intValue == num.intValue() && !JvmIrTypeUtilsKt.isInlineClassType(irValueParameter.getType())) {
                        intRef.element++;
                        mutableList.remove(0);
                    } else {
                        parameterInformation$emitRun(intRef, sb, arrayList2, i6);
                        if (i6 > 0) {
                            sb.append(',');
                        }
                        Integer num2 = (Integer) mapOf.get(Integer.valueOf(i6));
                        if (num2 == null) {
                            throw new IllegalStateException(("missing index " + i6).toString());
                        }
                        int intValue2 = num2.intValue();
                        sb.append(intValue2);
                        mutableList.remove(Integer.valueOf(intValue2));
                        if (JvmIrTypeUtilsKt.isInlineClassType(irValueParameter.getType()) && (irDeclarationWithName = IrTypesKt.getClass(irValueParameter.getType())) != null && (fqNameWhenAvailable = IrUtilsKt.getFqNameWhenAvailable(irDeclarationWithName)) != null) {
                            sb.append(':');
                            replacePrefix = ComposableFunctionBodyTransformerKt.replacePrefix(fqNameWhenAvailable.asString(), "androidx.compose.", "c#");
                            sb.append(replacePrefix);
                        }
                        z = true;
                    }
                    i6 = i7;
                }
                sb.append(')');
                return z ? sb.toString() : "";
            }

            private static final void parameterInformation$emitRun(Ref.IntRef intRef, StringBuilder sb, List<? extends IrValueParameter> list, int i) {
                if (intRef.element > 0) {
                    sb.append('!');
                    if (i < list.size() - 1) {
                        sb.append(intRef.element);
                    }
                    intRef.element = 0;
                }
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public SourceLocation sourceLocationOf(IrElement irElement) {
                Scope parent = getParent();
                if (isInlinedLambda() && (parent instanceof BlockScope)) {
                    return ((BlockScope) parent).sourceLocationOf(irElement);
                }
                return super.sourceLocationOf(irElement);
            }

            private final String callInformation() {
                String str = this.function.isInline() ? "C" : "";
                if (!this.function.getName().isSpecial()) {
                    String asString = this.function.getName().asString();
                    return str + "C(" + asString + ")";
                }
                return str.concat("C");
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public boolean calculateHasSourceInformation(boolean z) {
                boolean isLambda;
                if (z) {
                    isLambda = ComposableFunctionBodyTransformerKt.isLambda(this.function);
                    if (!isLambda || isInlinedLambda()) {
                        return true;
                    }
                    return super.calculateHasSourceInformation(z);
                }
                return this.function.getVisibility().isPublicAPI();
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public String calculateSourceInfo(boolean z) {
                if (z) {
                    String callInformation = callInformation();
                    String parameterInformation = parameterInformation();
                    String calculateSourceInfo = super.calculateSourceInfo(z);
                    if (calculateSourceInfo == null) {
                        calculateSourceInfo = "";
                    }
                    String sourceFileInformation$compiler_hosted = sourceFileInformation$compiler_hosted();
                    return callInformation + parameterInformation + calculateSourceInfo + ":" + sourceFileInformation$compiler_hosted;
                } else if (this.function.getVisibility().isPublicAPI()) {
                    String callInformation2 = callInformation();
                    String parameterInformation2 = parameterInformation();
                    return callInformation2 + parameterInformation2;
                } else {
                    return null;
                }
            }

            public final boolean isComposable() {
                return this.isComposable;
            }

            public final List<IrValueParameter> getAllTrackedParams() {
                return this.allTrackedParams;
            }

            public final int defaultIndexForSlotIndex(int i) {
                return this.function.getExtensionReceiverParameter() != null ? i - 1 : i;
            }

            public final boolean[] getUsedParams() {
                return this.usedParams;
            }

            public final String getNameForTemporary(String str) {
                int nextTemporaryIndex = nextTemporaryIndex();
                if (str == null) {
                    return "tmp" + nextTemporaryIndex;
                }
                return "tmp" + nextTemporaryIndex + "_" + str;
            }

            private final String packageName() {
                IrDeclarationParent parent = this.function.getParent();
                while (!(parent instanceof IrPackageFragment)) {
                    if (!(parent instanceof IrDeclaration)) {
                        return null;
                    }
                    parent = ((IrDeclaration) parent).getParent();
                }
                return ((IrPackageFragment) parent).getFqName().asString();
            }

            private final int packageHash() {
                String packageName = packageName();
                if (packageName != null) {
                    String str = packageName;
                    int i = 0;
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        i = (i * 31) + str.charAt(i2);
                    }
                    return Math.abs(i);
                }
                return 0;
            }

            public final String sourceFileInformation$compiler_hosted() {
                int packageHash = packageHash();
                if (packageHash != 0) {
                    String name = IrDeclarationsKt.getName(IrUtilsKt.getFile(this.function));
                    String num = Integer.toString(packageHash, CharsKt.checkRadix(36));
                    Intrinsics.checkNotNullExpressionValue(num, "toString(this, checkRadix(radix))");
                    return name + "#" + num;
                }
                return IrDeclarationsKt.getName(IrUtilsKt.getFile(this.function));
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001;B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010 \u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\"J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\rH\u0016J*\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0)J\u001a\u0010+\u001a\u00020\u000b2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ\u001a\u0010-\u001a\u00020\u000b2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tJ\u0006\u0010.\u001a\u00020\u000bJ\u0006\u0010/\u001a\u00020\u000bJ\u0016\u00100\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0)H\u0016J\u0016\u0010(\u001a\u00020\u000b2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010)J\u0016\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\rJ\u0018\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u001fJ\u0010\u00108\u001a\u00020\u001f2\u0006\u00105\u001a\u000206H\u0016J\u000e\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0016R\u001e\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u001e\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "name", "", "(Ljava/lang/String;)V", "coalescableChilds", "", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope$CoalescableGroupInfo;", "extraEndLocations", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "", "<set-?>", "", "hasComposableCalls", "getHasComposableCalls", "()Z", "hasComposableCallsWithGroups", "getHasComposableCallsWithGroups", "hasDefaultsGroup", "getHasDefaultsGroup", "setHasDefaultsGroup", "(Z)V", "hasJump", "getHasJump", "setHasJump", "hasReturn", "getHasReturn", "isInComposable", "isIntrinsiceRememberSafe", "sourceLocations", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", "addProvisionalSourceLocations", "locations", "", "calculateHasSourceInformation", "sourceInformationEnabled", "calculateSourceInfo", "markCoalescableGroup", "scope", "realizeGroup", "Lkotlin/Function0;", "makeEnd", "markJump", "extraEndLocation", "markReturn", "realizeAllDirectChildren", "realizeCoalescableGroup", "realizeEndCalls", "recordComposableCall", "withGroups", "isCached", "recordSourceLocation", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/IrElement;", FirebaseAnalytics.Param.LOCATION, "sourceLocationOf", "updateIntrinsiceRememberSafety", "stillSafe", "CoalescableGroupInfo", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static abstract class BlockScope extends Scope {
            private List<CoalescableGroupInfo> coalescableChilds;
            private final List<Function1<IrExpression, Unit>> extraEndLocations;
            private boolean hasComposableCalls;
            private boolean hasComposableCallsWithGroups;
            private boolean hasDefaultsGroup;
            private boolean hasJump;
            private boolean hasReturn;
            private boolean isIntrinsiceRememberSafe;
            private final List<SourceLocation> sourceLocations;

            public BlockScope(String str) {
                super(str, null);
                this.extraEndLocations = new ArrayList();
                this.sourceLocations = new ArrayList();
                this.isIntrinsiceRememberSafe = true;
                this.coalescableChilds = new ArrayList();
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public boolean isInComposable() {
                Scope parent = getParent();
                if (parent != null) {
                    return parent.isInComposable();
                }
                return false;
            }

            public final void realizeGroup(Function0<? extends IrExpression> function0) {
                realizeCoalescableGroup();
                if (function0 != null) {
                    realizeEndCalls(function0);
                }
            }

            public final void recordComposableCall(boolean z, boolean z2) {
                this.hasComposableCalls = true;
                if (z) {
                    this.hasComposableCallsWithGroups = true;
                }
                if (this.isIntrinsiceRememberSafe && (z || !z2)) {
                    this.isIntrinsiceRememberSafe = false;
                }
                if (!this.coalescableChilds.isEmpty()) {
                    ((CoalescableGroupInfo) CollectionsKt.last((List<? extends Object>) this.coalescableChilds)).setShouldRealize(true);
                }
            }

            public final void realizeAllDirectChildren() {
                if (!this.coalescableChilds.isEmpty()) {
                    for (CoalescableGroupInfo coalescableGroupInfo : this.coalescableChilds) {
                        coalescableGroupInfo.setShouldRealize(true);
                    }
                }
            }

            public final SourceLocation recordSourceLocation(IrElement irElement, SourceLocation sourceLocation) {
                if (sourceLocation == null) {
                    sourceLocation = sourceLocationOf(irElement);
                }
                this.sourceLocations.add(sourceLocation);
                return sourceLocation;
            }

            public final void markReturn(Function1<? super IrExpression, Unit> function1) {
                this.hasReturn = true;
                UtilsKt.push(this.extraEndLocations, function1);
            }

            public final void markJump(Function1<? super IrExpression, Unit> function1) {
                this.hasJump = true;
                UtilsKt.push(this.extraEndLocations, function1);
            }

            public final void markCoalescableGroup(BlockScope blockScope, Function0<Unit> function0, Function0<? extends IrExpression> function02) {
                addProvisionalSourceLocations(blockScope.sourceLocations);
                this.coalescableChilds.add(new CoalescableGroupInfo(blockScope, function0, function02));
            }

            public boolean calculateHasSourceInformation(boolean z) {
                return z && (this.sourceLocations.isEmpty() ^ true);
            }

            public String calculateSourceInfo(boolean z) {
                IrFile declaration;
                if (z && (!this.sourceLocations.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : this.sourceLocations) {
                        if (!((SourceLocation) obj).getUsed()) {
                            arrayList.add(obj);
                        }
                    }
                    List distinct = CollectionsKt.distinct(arrayList);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    FileScope fileScope = getFileScope();
                    final IrFileEntry fileEntry = (fileScope == null || (declaration = fileScope.getDeclaration()) == null) ? null : declaration.getFileEntry();
                    if (distinct.isEmpty()) {
                        return null;
                    }
                    return CollectionsKt.joinToString$default(distinct, ",", null, null, 0, null, new Function1<SourceLocation, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$BlockScope$calculateSourceInfo$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final CharSequence invoke(ComposableFunctionBodyTransformer.Scope.SourceLocation sourceLocation) {
                            String str;
                            sourceLocation.markUsed();
                            IrFileEntry irFileEntry = fileEntry;
                            String valueOf = irFileEntry != null ? Integer.valueOf(irFileEntry.getLineNumber(sourceLocation.getElement().getStartOffset())) : "";
                            if (sourceLocation.getElement().getStartOffset() < sourceLocation.getElement().getEndOffset()) {
                                str = "@" + sourceLocation.getElement().getStartOffset() + "L" + (sourceLocation.getElement().getEndOffset() - sourceLocation.getElement().getStartOffset());
                            } else {
                                str = "@" + sourceLocation.getElement().getStartOffset();
                            }
                            if (sourceLocation.getRepeatable() && !booleanRef.element) {
                                booleanRef.element = true;
                                return "*" + valueOf + str;
                            }
                            return valueOf + str;
                        }
                    }, 30, null);
                }
                return null;
            }

            public SourceLocation sourceLocationOf(IrElement irElement) {
                return new SourceLocation(irElement);
            }

            public final void addProvisionalSourceLocations(List<? extends SourceLocation> list) {
                CollectionsKt.addAll(this.sourceLocations, list);
            }

            public final void realizeCoalescableGroup() {
                for (CoalescableGroupInfo coalescableGroupInfo : this.coalescableChilds) {
                    coalescableGroupInfo.realize();
                }
            }

            public void realizeEndCalls(Function0<? extends IrExpression> function0) {
                Iterator<T> it = this.extraEndLocations.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(function0.invoke());
                }
            }

            public final boolean getHasDefaultsGroup() {
                return this.hasDefaultsGroup;
            }

            public final void setHasDefaultsGroup(boolean z) {
                this.hasDefaultsGroup = z;
            }

            public final boolean getHasComposableCallsWithGroups() {
                return this.hasComposableCallsWithGroups;
            }

            public final boolean isIntrinsiceRememberSafe() {
                return this.isIntrinsiceRememberSafe;
            }

            public final boolean getHasComposableCalls() {
                return this.hasComposableCalls;
            }

            public final boolean getHasReturn() {
                return this.hasReturn;
            }

            public final boolean getHasJump() {
                return this.hasJump;
            }

            protected final void setHasJump(boolean z) {
                this.hasJump = z;
            }

            public final void updateIntrinsiceRememberSafety(boolean z) {
                if (!this.isIntrinsiceRememberSafe || z) {
                    return;
                }
                this.isIntrinsiceRememberSafe = false;
            }

            /* compiled from: ComposableFunctionBodyTransformer.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0006R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope$CoalescableGroupInfo;", "", "scope", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "realizeGroup", "Lkotlin/Function0;", "", "makeEnd", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "realized", "", "shouldRealize", "getShouldRealize", "()Z", "setShouldRealize", "(Z)V", "realize", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
            /* loaded from: classes.dex */
            public static final class CoalescableGroupInfo {
                private final Function0<IrExpression> makeEnd;
                private final Function0<Unit> realizeGroup;
                private boolean realized;
                private final BlockScope scope;
                private boolean shouldRealize;

                public CoalescableGroupInfo(BlockScope blockScope, Function0<Unit> function0, Function0<? extends IrExpression> function02) {
                    this.scope = blockScope;
                    this.realizeGroup = function0;
                    this.makeEnd = function02;
                }

                public final boolean getShouldRealize() {
                    return this.shouldRealize;
                }

                public final void setShouldRealize(boolean z) {
                    this.shouldRealize = z;
                }

                public final void realize() {
                    if (this.realized) {
                        return;
                    }
                    this.realized = true;
                    if (this.shouldRealize) {
                        this.scope.realizeGroup(this.makeEnd);
                        this.realizeGroup.invoke();
                        return;
                    }
                    this.scope.realizeCoalescableGroup();
                }
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ClassScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "name", "Lorg/jetbrains/kotlin/name/Name;", "(Lorg/jetbrains/kotlin/name/Name;)V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class ClassScope extends Scope {
            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public ClassScope(org.jetbrains.kotlin.name.Name r3) {
                /*
                    r2 = this;
                    java.lang.String r3 = r3.asString()
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "class "
                    r0.<init>(r1)
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    r0 = 0
                    r2.<init>(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.ClassScope.<init>(org.jetbrains.kotlin.name.Name):void");
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$PropertyScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "name", "Lorg/jetbrains/kotlin/name/Name;", "(Lorg/jetbrains/kotlin/name/Name;)V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class PropertyScope extends Scope {
            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public PropertyScope(org.jetbrains.kotlin.name.Name r3) {
                /*
                    r2 = this;
                    java.lang.String r3 = r3.asString()
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "val "
                    r0.<init>(r1)
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    r0 = 0
                    r2.<init>(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.PropertyScope.<init>(org.jetbrains.kotlin.name.Name):void");
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FieldScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "name", "Lorg/jetbrains/kotlin/name/Name;", "(Lorg/jetbrains/kotlin/name/Name;)V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class FieldScope extends Scope {
            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public FieldScope(org.jetbrains.kotlin.name.Name r3) {
                /*
                    r2 = this;
                    java.lang.String r3 = r3.asString()
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "field "
                    r0.<init>(r1)
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    r0 = 0
                    r2.<init>(r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.FieldScope.<init>(org.jetbrains.kotlin.name.Name):void");
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FileScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "(Lorg/jetbrains/kotlin/ir/declarations/IrFile;)V", "getDeclaration", "()Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "fileScope", "getFileScope", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$FileScope;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class FileScope extends Scope {
            private final IrFile declaration;

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public FileScope getFileScope() {
                return this;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public FileScope(org.jetbrains.kotlin.ir.declarations.IrFile r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt.getName(r4)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "file "
                    r1.<init>(r2)
                    r1.append(r0)
                    java.lang.String r0 = r1.toString()
                    r1 = 0
                    r3.<init>(r0, r1)
                    r3.declaration = r4
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.FileScope.<init>(org.jetbrains.kotlin.ir.declarations.IrFile):void");
            }

            public final IrFile getDeclaration() {
                return this.declaration;
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007J\u0016\u0010\u0015\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$LoopScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "loop", "Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "(Lorg/jetbrains/kotlin/ir/expressions/IrLoop;)V", "jumpEndLocations", "", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "", "getLoop", "()Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "<set-?>", "", "needsGroupPerIteration", "getNeedsGroupPerIteration", "()Z", "markJump", "jump", "Lorg/jetbrains/kotlin/ir/expressions/IrBreakContinue;", "extraEndLocation", "realizeEndCalls", "makeEnd", "Lkotlin/Function0;", "sourceLocationOf", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/IrElement;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class LoopScope extends BlockScope {
            private final List<Function1<IrExpression, Unit>> jumpEndLocations;
            private final IrLoop loop;
            private boolean needsGroupPerIteration;

            public LoopScope(IrLoop irLoop) {
                super("loop");
                this.loop = irLoop;
                this.jumpEndLocations = new ArrayList();
            }

            public final IrLoop getLoop() {
                return this.loop;
            }

            public final boolean getNeedsGroupPerIteration() {
                return this.needsGroupPerIteration;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public SourceLocation sourceLocationOf(final IrElement irElement) {
                return new SourceLocation(irElement) { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$LoopScope$sourceLocationOf$1
                    @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.SourceLocation
                    public boolean getRepeatable() {
                        return !this.getNeedsGroupPerIteration();
                    }
                };
            }

            public final void markJump(IrBreakContinue irBreakContinue, Function1<? super IrExpression, Unit> function1) {
                if (!Intrinsics.areEqual(irBreakContinue.getLoop(), this.loop)) {
                    super.markJump(function1);
                    return;
                }
                setHasJump(true);
                if (irBreakContinue instanceof IrContinue) {
                    this.needsGroupPerIteration = true;
                }
                UtilsKt.push(this.jumpEndLocations, function1);
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public void realizeEndCalls(Function0<? extends IrExpression> function0) {
                super.realizeEndCalls(function0);
                if (this.needsGroupPerIteration) {
                    Iterator<T> it = this.jumpEndLocations.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(function0.invoke());
                    }
                }
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$WhenScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "()V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class WhenScope extends BlockScope {
            public WhenScope() {
                super("when");
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BranchScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "()V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class BranchScope extends BlockScope {
            public BranchScope() {
                super(Constants.AMP_PLAN_BRANCH);
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$CaptureScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "()V", "<set-?>", "", "hasCapturedComposableCall", "getHasCapturedComposableCall", "()Z", "markCapturedComposableCall", "", "sourceLocationOf", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/IrElement;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class CaptureScope extends BlockScope {
            private boolean hasCapturedComposableCall;

            public CaptureScope() {
                super("capture");
            }

            public final boolean getHasCapturedComposableCall() {
                return this.hasCapturedComposableCall;
            }

            public final void markCapturedComposableCall() {
                this.hasCapturedComposableCall = true;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public SourceLocation sourceLocationOf(final IrElement irElement) {
                return new SourceLocation(irElement) { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer$Scope$CaptureScope$sourceLocationOf$1
                    @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.SourceLocation
                    public boolean getRepeatable() {
                        return true;
                    }
                };
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ParametersScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "()V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class ParametersScope extends BlockScope {
            public ParametersScope() {
                super("parameters");
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\rJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$CallScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope;", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "transformer", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;", "(Lorg/jetbrains/kotlin/ir/expressions/IrCall;Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;)V", "getExpression", "()Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "isInComposable", "", "()Z", "<set-?>", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "marker", "getMarker", "()Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "allocateMarker", "getNameForTemporary", "", "nameHint", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class CallScope extends Scope {
            private final IrCall expression;
            private IrVariable marker;
            private final ComposableFunctionBodyTransformer transformer;

            public final IrCall getExpression() {
                return this.expression;
            }

            public CallScope(IrCall irCall, ComposableFunctionBodyTransformer composableFunctionBodyTransformer) {
                super(NotificationCompat.CATEGORY_CALL, null);
                this.expression = irCall;
                this.transformer = composableFunctionBodyTransformer;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope
            public boolean isInComposable() {
                Scope parent = getParent();
                return parent != null && parent.isInComposable();
            }

            public final IrVariable getMarker() {
                return this.marker;
            }

            public final IrVariable allocateMarker() {
                IrVariable irVariable = this.marker;
                if (irVariable == null) {
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = this.transformer;
                    IrVariable irTemporary$default = AbstractComposeLowering.irTemporary$default(composableFunctionBodyTransformer, composableFunctionBodyTransformer.irCurrentMarker(getMyComposer()), getNameForTemporary("marker"), null, false, null, 28, null);
                    this.marker = irTemporary$default;
                    return irTemporary$default;
                }
                return irVariable;
            }

            private final String getNameForTemporary(String str) {
                String nameForTemporary;
                FunctionScope functionScope = getFunctionScope();
                if (functionScope == null || (nameForTemporary = functionScope.getNameForTemporary(str)) == null) {
                    throw new IllegalStateException("Expected to be in a function".toString());
                }
                return nameForTemporary;
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ReturnScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrReturn;", "(Lorg/jetbrains/kotlin/ir/expressions/IrReturn;)V", "getExpression", "()Lorg/jetbrains/kotlin/ir/expressions/IrReturn;", "sourceLocationOf", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$SourceLocation;", NotificationCompat.CATEGORY_CALL, "Lorg/jetbrains/kotlin/ir/IrElement;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class ReturnScope extends BlockScope {
            private final IrReturn expression;

            public final IrReturn getExpression() {
                return this.expression;
            }

            public ReturnScope(IrReturn irReturn) {
                super("return");
                this.expression = irReturn;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public SourceLocation sourceLocationOf(IrElement irElement) {
                Scope parent = getParent();
                return parent instanceof BlockScope ? ((BlockScope) parent).sourceLocationOf(irElement) : super.sourceLocationOf(irElement);
            }
        }

        /* compiled from: ComposableFunctionBodyTransformer.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$ComposableLambdaScope;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$Scope$BlockScope;", "()V", "calculateHasSourceInformation", "", "sourceInformationEnabled", "calculateSourceInfo", "", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class ComposableLambdaScope extends BlockScope {
            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public boolean calculateHasSourceInformation(boolean z) {
                return z;
            }

            public ComposableLambdaScope() {
                super("composableLambda");
            }

            @Override // androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer.Scope.BlockScope
            public String calculateSourceInfo(boolean z) {
                String sourceFileInformation$compiler_hosted;
                if (z) {
                    String calculateSourceInfo = super.calculateSourceInfo(z);
                    String str = "";
                    if (calculateSourceInfo == null) {
                        calculateSourceInfo = "";
                    }
                    FunctionScope functionScope = getFunctionScope();
                    if (functionScope != null && (sourceFileInformation$compiler_hosted = functionScope.sourceFileInformation$compiler_hosted()) != null) {
                        str = sourceFileInformation$compiler_hosted;
                    }
                    return "C" + calculateSourceInfo + ":" + str;
                }
                return null;
            }
        }
    }

    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$IrDefaultBitMaskValueImpl;", "Landroidx/compose/compiler/plugins/kotlin/lower/IrDefaultBitMaskValue;", Message.JsonKeys.PARAMS, "", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "count", "", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;Ljava/util/List;I)V", "irHasAnyProvidedAndUnstable", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "unstable", "", "irIsolateBitAtIndex", FirebaseAnalytics.Param.INDEX, "putAsValueArgumentIn", "", "fn", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionAccessExpression;", "startIndex", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public final class IrDefaultBitMaskValueImpl implements IrDefaultBitMaskValue {
        private final int count;
        private final List<IrValueParameter> params;

        public IrDefaultBitMaskValueImpl(List<? extends IrValueParameter> list, int i) {
            this.params = list;
            this.count = i;
            int size = list.size();
            int defaultParamCount = ComposableFunctionBodyTransformerKt.defaultParamCount(i);
            if (size == defaultParamCount) {
                return;
            }
            throw new IllegalArgumentException(("Function with " + i + " params had " + size + " default params but expected " + defaultParamCount).toString());
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrDefaultBitMaskValue
        public IrExpression irIsolateBitAtIndex(int i) {
            if (!(i <= this.count)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            return composableFunctionBodyTransformer.irAnd(composableFunctionBodyTransformer.irGet((IrValueDeclaration) this.params.get(ComposableFunctionBodyTransformerKt.defaultsParamIndex(i))), (IrExpression) ComposableFunctionBodyTransformer.this.irConst(1 << ComposableFunctionBodyTransformerKt.defaultsBitIndex(i)));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrDefaultBitMaskValue
        public IrExpression irHasAnyProvidedAndUnstable(boolean[] zArr) {
            int i = 0;
            if (!(this.count == zArr.length)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            List<IrValueParameter> list = this.params;
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int i3 = i * 31;
                boolean[] sliceArray = ArraysKt.sliceArray(zArr, RangesKt.until(i3, Math.min(i3 + 31, this.count)));
                int bitMask = composableFunctionBodyTransformer.bitMask(Arrays.copyOf(sliceArray, sliceArray.length));
                arrayList.add(composableFunctionBodyTransformer.irNotEqual((IrExpression) composableFunctionBodyTransformer.irAnd(composableFunctionBodyTransformer.irGet((IrValueDeclaration) ((IrValueParameter) obj)), (IrExpression) composableFunctionBodyTransformer.irConst(bitMask)), (IrExpression) composableFunctionBodyTransformer.irConst(bitMask)));
                i = i2;
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() == 1) {
                return (IrExpression) CollectionsKt.single((List<? extends Object>) arrayList2);
            }
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = ComposableFunctionBodyTransformer.this;
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object obj2 = it.next();
            while (it.hasNext()) {
                obj2 = composableFunctionBodyTransformer2.irOrOr((IrExpression) obj2, (IrExpression) it.next());
            }
            return (IrExpression) obj2;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrDefaultBitMaskValue
        public void putAsValueArgumentIn(IrFunctionAccessExpression irFunctionAccessExpression, int i) {
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            int i2 = 0;
            for (Object obj : this.params) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                irFunctionAccessExpression.putValueArgument(i2 + i, composableFunctionBodyTransformer.irGet((IrValueDeclaration) ((IrValueParameter) obj)));
                i2 = i3;
            }
        }
    }

    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\fH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0016J\u0018\u0010\"\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0018H\u0002J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0004J \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006-"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$IrChangedBitMaskValueImpl;", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskValue;", Message.JsonKeys.PARAMS, "", "Lorg/jetbrains/kotlin/ir/declarations/IrValueDeclaration;", "count", "", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;Ljava/util/List;I)V", "declarations", "getDeclarations", "()Ljava/util/List;", "used", "", "getUsed", "()Z", "setUsed", "(Z)V", "irCopyToTemporary", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskVariable;", "nameHint", "", "isVar", "exactName", "irHasDifferences", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "usedParams", "", "irIsolateBitsAtSlot", "slot", "includeStableBit", "irLowBit", "irShiftBits", "fromSlot", "toSlot", "irSlotAnd", "bits", "irUpdateChangedFlags", "expression", "paramIndexForSlot", "putAsValueArgumentInWithLowBit", "", "fn", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionAccessExpression;", "startIndex", "lowBit", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public class IrChangedBitMaskValueImpl implements IrChangedBitMaskValue {
        private final int count;
        private final List<IrValueDeclaration> params;
        private boolean used;

        public IrChangedBitMaskValueImpl(List<? extends IrValueDeclaration> list, int i) {
            this.params = list;
            this.count = i;
            int size = list.size();
            int changedParamCount = ComposableFunctionBodyTransformerKt.changedParamCount(i, 0);
            if (size == changedParamCount) {
                return;
            }
            throw new IllegalArgumentException(("Function with " + i + " params had " + size + " changed params but expected " + changedParamCount).toString());
        }

        protected final int paramIndexForSlot(int i) {
            return i / 10;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public boolean getUsed() {
            return this.used;
        }

        public void setUsed(boolean z) {
            this.used = z;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public List<IrValueDeclaration> getDeclarations() {
            return this.params;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrExpression irLowBit() {
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            return composableFunctionBodyTransformer.irAnd(composableFunctionBodyTransformer.irGet(this.params.get(0)), (IrExpression) ComposableFunctionBodyTransformer.this.irConst(1));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrExpression irIsolateBitsAtSlot(int i, boolean z) {
            int bits;
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            IrExpression irGet = composableFunctionBodyTransformer.irGet(this.params.get(paramIndexForSlot(i)));
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = ComposableFunctionBodyTransformer.this;
            if (z) {
                bits = ParamState.Mask.getBits();
            } else {
                bits = ParamState.Static.getBits();
            }
            return composableFunctionBodyTransformer.irAnd(irGet, composableFunctionBodyTransformer2.irBitsForSlot(bits, i));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrExpression irSlotAnd(int i, int i2) {
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            return composableFunctionBodyTransformer.irAnd(composableFunctionBodyTransformer.irGet(this.params.get(paramIndexForSlot(i))), ComposableFunctionBodyTransformer.this.irBitsForSlot(i2, i));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrExpression irHasDifferences(boolean[] zArr) {
            IrExpression irNotEqual;
            setUsed(true);
            int length = zArr.length;
            int i = this.count;
            if (length == i) {
                if (i == 0) {
                    ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
                    return composableFunctionBodyTransformer.irNotEqual(composableFunctionBodyTransformer.irGet(this.params.get(0)), (IrExpression) ComposableFunctionBodyTransformer.this.irConst(0));
                }
                List<IrValueDeclaration> list = this.params;
                ComposableFunctionBodyTransformer composableFunctionBodyTransformer2 = ComposableFunctionBodyTransformer.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    IrValueDeclaration irValueDeclaration = (IrValueDeclaration) obj;
                    int i4 = i2 * 10;
                    int min = Math.min(i4 + 10, this.count);
                    Iterator<Integer> it = RangesKt.until(i4, min).iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        int nextInt = ((IntIterator) it).nextInt();
                        if (zArr[nextInt]) {
                            i5 |= ComposableFunctionBodyTransformerKt.bitsForSlot(5, nextInt);
                        }
                    }
                    Iterator<Integer> it2 = RangesKt.until(i4, min).iterator();
                    int i6 = 0;
                    while (it2.hasNext()) {
                        int nextInt2 = ((IntIterator) it2).nextInt();
                        if (zArr[nextInt2]) {
                            i6 |= ComposableFunctionBodyTransformerKt.bitsForSlot(1, nextInt2);
                        }
                    }
                    if (i6 == 0) {
                        irNotEqual = composableFunctionBodyTransformer2.irNotEqual((IrExpression) composableFunctionBodyTransformer2.irAnd(composableFunctionBodyTransformer2.irGet(irValueDeclaration), (IrExpression) composableFunctionBodyTransformer2.irConst(1)), (IrExpression) composableFunctionBodyTransformer2.irConst(0));
                    } else {
                        irNotEqual = composableFunctionBodyTransformer2.irNotEqual((IrExpression) composableFunctionBodyTransformer2.irAnd(composableFunctionBodyTransformer2.irGet(irValueDeclaration), (IrExpression) composableFunctionBodyTransformer2.irConst(i5 | 1)), (IrExpression) composableFunctionBodyTransformer2.irConst(i6 | 0));
                    }
                    arrayList.add(irNotEqual);
                    i2 = i3;
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.size() == 1) {
                    return (IrExpression) CollectionsKt.single((List<? extends Object>) arrayList2);
                }
                ComposableFunctionBodyTransformer composableFunctionBodyTransformer3 = ComposableFunctionBodyTransformer.this;
                Iterator it3 = arrayList2.iterator();
                if (!it3.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object obj2 = it3.next();
                while (it3.hasNext()) {
                    obj2 = composableFunctionBodyTransformer3.irOrOr((IrExpression) obj2, (IrExpression) it3.next());
                }
                return (IrExpression) obj2;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrChangedBitMaskVariable irCopyToTemporary(String str, boolean z, boolean z2) {
            setUsed(true);
            List<IrValueDeclaration> list = this.params;
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IrValueDeclaration irValueDeclaration = (IrValueDeclaration) obj;
                IrDeclarationOrigin irDeclarationOrigin = IrDeclarationOrigin.DEFINED.INSTANCE;
                IrVariableSymbol irVariableSymbolImpl = new IrVariableSymbolImpl((VariableDescriptor) null, 1, (DefaultConstructorMarker) null);
                String str2 = "$dirty";
                if (i != 0) {
                    str2 = "$dirty" + i;
                }
                IrVariableImpl irVariableImpl = new IrVariableImpl(-1, -1, irDeclarationOrigin, irVariableSymbolImpl, Name.identifier(str2), irValueDeclaration.getType(), z, false, false);
                irVariableImpl.setInitializer(composableFunctionBodyTransformer.irGet(irValueDeclaration));
                arrayList.add(irVariableImpl);
                i = i2;
            }
            return new IrChangedBitMaskVariableImpl(arrayList, this.count);
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public void putAsValueArgumentInWithLowBit(IrFunctionAccessExpression irFunctionAccessExpression, int i, boolean z) {
            IrExpression irUpdateChangedFlags;
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            int i2 = 0;
            for (Object obj : this.params) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                IrValueDeclaration irValueDeclaration = (IrValueDeclaration) obj;
                int i4 = i + i2;
                if (i2 == 0) {
                    irUpdateChangedFlags = irUpdateChangedFlags((IrExpression) composableFunctionBodyTransformer.irOr(composableFunctionBodyTransformer.irGet(irValueDeclaration), (IrExpression) composableFunctionBodyTransformer.irConst(z ? 1 : 0)));
                } else {
                    irUpdateChangedFlags = irUpdateChangedFlags(composableFunctionBodyTransformer.irGet(irValueDeclaration));
                }
                irFunctionAccessExpression.putValueArgument(i4, irUpdateChangedFlags);
                i2 = i3;
            }
        }

        private final IrExpression irUpdateChangedFlags(IrExpression irExpression) {
            IrFunction updateChangedFlagsFunction = ComposableFunctionBodyTransformer.this.getUpdateChangedFlagsFunction();
            if (updateChangedFlagsFunction != null) {
                IrExpression irCall$default = ComposableFunctionBodyTransformer.irCall$default(ComposableFunctionBodyTransformer.this, updateChangedFlagsFunction, 0, 0, 6, null);
                irCall$default.putValueArgument(0, irExpression);
                return irCall$default != null ? irCall$default : irExpression;
            }
            return irExpression;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskValue
        public IrExpression irShiftBits(int i, int i2) {
            setUsed(true);
            int i3 = ((i2 % 10) - (i % 10)) * 3;
            IrExpression irGet = ComposableFunctionBodyTransformer.this.irGet(this.params.get(paramIndexForSlot(i)));
            if (i3 == 0) {
                return irGet;
            }
            IrType intType = ComposableFunctionBodyTransformer.this.getContext().getIrBuiltIns().getIntType();
            IrFunctionSymbol binaryOperator = ComposableFunctionBodyTransformer.this.binaryOperator(intType, OperatorNameConventions.SHL, intType);
            IrFunctionSymbol binaryOperator2 = ComposableFunctionBodyTransformer.this.binaryOperator(intType, OperatorNameConventions.SHR, intType);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            return composableFunctionBodyTransformer.irCall(i3 > 0 ? binaryOperator : binaryOperator2, null, irGet, null, composableFunctionBodyTransformer.irConst(Math.abs(i3)));
        }
    }

    /* compiled from: ComposableFunctionBodyTransformer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00060\u0002R\u00020\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$IrChangedBitMaskVariableImpl;", "Landroidx/compose/compiler/plugins/kotlin/lower/IrChangedBitMaskVariable;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$IrChangedBitMaskValueImpl;", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;", "temps", "", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "count", "", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer;Ljava/util/List;I)V", "asStatements", "Lorg/jetbrains/kotlin/ir/IrStatement;", "irOrSetBitsAtSlot", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "slot", "value", "irSetSlotUncertain", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public final class IrChangedBitMaskVariableImpl extends IrChangedBitMaskValueImpl implements IrChangedBitMaskVariable {
        private final List<IrVariable> temps;

        public IrChangedBitMaskVariableImpl(List<? extends IrVariable> list, int i) {
            super(list, i);
            this.temps = list;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskVariable
        public List<IrStatement> asStatements() {
            return this.temps;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskVariable
        public IrExpression irOrSetBitsAtSlot(int i, IrExpression irExpression) {
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            IrValueDeclaration irValueDeclaration = (IrVariable) this.temps.get(paramIndexForSlot(i));
            return composableFunctionBodyTransformer.irSet(irValueDeclaration, (IrExpression) composableFunctionBodyTransformer.irOr(composableFunctionBodyTransformer.irGet(irValueDeclaration), irExpression));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.lower.IrChangedBitMaskVariable
        public IrExpression irSetSlotUncertain(int i) {
            setUsed(true);
            ComposableFunctionBodyTransformer composableFunctionBodyTransformer = ComposableFunctionBodyTransformer.this;
            IrValueDeclaration irValueDeclaration = (IrVariable) this.temps.get(paramIndexForSlot(i));
            return composableFunctionBodyTransformer.irSet(irValueDeclaration, (IrExpression) composableFunctionBodyTransformer.irAnd(composableFunctionBodyTransformer.irGet(irValueDeclaration), (IrExpression) ComposableFunctionBodyTransformer.this.irConst(~ParamState.Mask.bitsForSlot(i))));
        }
    }
}
