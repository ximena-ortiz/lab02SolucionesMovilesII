package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeCallableIds;
import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.amplitude.api.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.ClassKind;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.DescriptorVisibility;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.Modality;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.SourceRangeInfo;
import org.jetbrains.kotlin.ir.builders.ExpressionHelpersKt;
import org.jetbrains.kotlin.ir.builders.IrBlockBodyBuilder;
import org.jetbrains.kotlin.ir.builders.IrBlockBuilder;
import org.jetbrains.kotlin.ir.builders.IrBuilderWithScope;
import org.jetbrains.kotlin.ir.builders.IrStatementsBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.builders.declarations.IrClassBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrFieldBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrFunctionBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrPropertyBuilder;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrEnumEntry;
import org.jetbrains.kotlin.ir.declarations.IrFactory;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.expressions.IrBlock;
import org.jetbrains.kotlin.ir.expressions.IrBlockBody;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrCatch;
import org.jetbrains.kotlin.ir.expressions.IrComposite;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstKind;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrElseBranch;
import org.jetbrains.kotlin.ir.expressions.IrEnumConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody;
import org.jetbrains.kotlin.ir.expressions.IrLoop;
import org.jetbrains.kotlin.ir.expressions.IrSetField;
import org.jetbrains.kotlin.ir.expressions.IrSetValue;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.IrStringConcatenation;
import org.jetbrains.kotlin.ir.expressions.IrTry;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.IrVarargElement;
import org.jetbrains.kotlin.ir.expressions.IrWhen;
import org.jetbrains.kotlin.ir.expressions.impl.IrBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstImplKt;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrElseBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrExpressionBodyImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrGetObjectValueImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrStringConcatenationImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrVarargImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.impl.IrSimpleFunctionSymbolImpl;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformer;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.load.kotlin.PackagePartClassUtils;
import org.jetbrains.kotlin.name.Name;
import org.objectweb.asm.signature.SignatureVisitor;
/* compiled from: LiveLiteralTransformer.kt */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ)\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001e0\"H\u0002¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 H\u0002J(\u0010,\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u0002002\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u00101\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020 2\u0006\u00102\u001a\u00020'H\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020 08H\u0016J!\u00109\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001e0\"H\u0002¢\u0006\u0002\u0010:J)\u00109\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001e0\"H\u0002¢\u0006\u0002\u0010#J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020CH\u0016J\u0010\u0010E\u001a\u00020%2\u0006\u0010<\u001a\u00020FH\u0016J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001aH\u0016J\u0010\u0010J\u001a\u00020%2\u0006\u0010<\u001a\u00020KH\u0016J\u0014\u0010L\u001a\u00020%2\n\u0010<\u001a\u0006\u0012\u0002\b\u00030MH\u0016J\u0010\u0010N\u001a\u00020%2\u0006\u0010<\u001a\u00020*H\u0016J\u0010\u0010O\u001a\u00020%2\u0006\u0010<\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u00020R2\u0006\u0010D\u001a\u00020RH\u0016J\u0010\u0010S\u001a\u00020%2\u0006\u0010<\u001a\u00020TH\u0016J\u0010\u0010U\u001a\u00020H2\u0006\u0010I\u001a\u00020VH\u0016J\u0010\u0010W\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u0012H\u0016J\u0010\u0010X\u001a\u00020%2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0010\u0010[\u001a\u00020H2\u0006\u0010I\u001a\u00020\\H\u0016J\u0010\u0010]\u001a\u00020%2\u0006\u0010<\u001a\u00020^H\u0016J\u0010\u0010_\u001a\u00020%2\u0006\u0010<\u001a\u00020`H\u0016J\u0010\u0010a\u001a\u00020H2\u0006\u0010I\u001a\u00020-H\u0016J\u0010\u0010b\u001a\u00020%2\u0006\u0010<\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020%2\u0006\u0010e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020H2\u0006\u0010I\u001a\u00020hH\u0016J\u0010\u0010i\u001a\u00020%2\u0006\u0010<\u001a\u00020jH\u0016J\u0010\u0010k\u001a\u00020H2\u0006\u0010I\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020%2\u0006\u0010<\u001a\u00020nH\u0016J(\u0010o\u001a\u00020-*\u00020\\2\u0019\b\u0002\u0010p\u001a\u0013\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u0002040q¢\u0006\u0002\bsH\u0086\bJ\f\u0010t\u001a\u00020 *\u00020uH\u0002J\u0012\u0010v\u001a\u00020-*\u00020w2\u0006\u0010p\u001a\u00020rJ\f\u0010x\u001a\u00020\u0004*\u00020yH\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/LiveLiteralTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "liveLiteralsEnabled", "", "usePerFileEnabledFlag", "keyVisitor", "Landroidx/compose/compiler/plugins/kotlin/lower/DurableKeyVisitor;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(ZZLandroidx/compose/compiler/plugins/kotlin/lower/DurableKeyVisitor;Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "NoLiveLiteralsAnnotation", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "currentFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "isLiveLiteralsEnabled", "Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;", "liveLiteral", "Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "liveLiteralFileInfoAnnotation", "liveLiteralInfoAnnotation", "liveLiteralsClass", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "liveLiteralsEnabledSymbol", "stateInterface", "enter", ExifInterface.GPS_DIRECTION_TRUE, "key", "", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "irGetLiveLiteralsClass", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "startOffset", "", "endOffset", "irLiveLiteralFileInfoAnnotation", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "file", "irLiveLiteralGetter", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "literalValue", "literalType", "Lorg/jetbrains/kotlin/ir/types/IrType;", "irLiveLiteralInfoAnnotation", TypedValues.CycleType.S_WAVE_OFFSET, "lower", "", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "makeKeySet", "", "siblings", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "visitBlock", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrBlock;", "visitBlockBody", "Lorg/jetbrains/kotlin/ir/expressions/IrBody;", TtmlNode.TAG_BODY, "Lorg/jetbrains/kotlin/ir/expressions/IrBlockBody;", "visitBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrBranch;", Constants.AMP_PLAN_BRANCH, "visitCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "visitClass", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "visitComposite", "Lorg/jetbrains/kotlin/ir/expressions/IrComposite;", "visitConst", "Lorg/jetbrains/kotlin/ir/expressions/IrConst;", "visitConstructorCall", "visitDelegatingConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrDelegatingConstructorCall;", "visitElseBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrElseBranch;", "visitEnumConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrEnumConstructorCall;", "visitEnumEntry", "Lorg/jetbrains/kotlin/ir/declarations/IrEnumEntry;", "visitFile", "visitLoop", "loop", "Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "visitProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "visitSetField", "Lorg/jetbrains/kotlin/ir/expressions/IrSetField;", "visitSetValue", "Lorg/jetbrains/kotlin/ir/expressions/IrSetValue;", "visitSimpleFunction", "visitStringConcatenation", "Lorg/jetbrains/kotlin/ir/expressions/IrStringConcatenation;", "visitTry", "aTry", "Lorg/jetbrains/kotlin/ir/expressions/IrTry;", "visitValueParameter", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "visitVararg", "Lorg/jetbrains/kotlin/ir/expressions/IrVararg;", "visitVariable", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "visitWhen", "Lorg/jetbrains/kotlin/ir/expressions/IrWhen;", "addSetter", "builder", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/ir/builders/declarations/IrFunctionBuilder;", "Lkotlin/ExtensionFunctionType;", "asJvmFriendlyString", "Lorg/jetbrains/kotlin/name/Name;", "buildFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrFactory;", "hasNoLiveLiteralsAnnotation", "Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public class LiveLiteralTransformer extends AbstractComposeLowering implements ModuleLoweringPass {
    private final IrClassSymbol NoLiveLiteralsAnnotation;
    private IrFile currentFile;
    private final IrFunctionSymbol isLiveLiteralsEnabled;
    private final DurableKeyVisitor keyVisitor;
    private final IrSimpleFunctionSymbol liveLiteral;
    private final IrClassSymbol liveLiteralFileInfoAnnotation;
    private final IrClassSymbol liveLiteralInfoAnnotation;
    private IrClass liveLiteralsClass;
    private final boolean liveLiteralsEnabled;
    private IrSimpleFunctionSymbol liveLiteralsEnabledSymbol;
    private final IrClassSymbol stateInterface;
    private final boolean usePerFileEnabledFlag;

    public LiveLiteralTransformer(boolean z, boolean z2, DurableKeyVisitor durableKeyVisitor, IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        this.liveLiteralsEnabled = z;
        this.usePerFileEnabledFlag = z2;
        this.keyVisitor = durableKeyVisitor;
        this.liveLiteral = getTopLevelFunction(ComposeCallableIds.INSTANCE.getLiveLiteral());
        this.isLiveLiteralsEnabled = getTopLevelPropertyGetter(ComposeCallableIds.INSTANCE.isLiveLiteralsEnabled());
        this.liveLiteralInfoAnnotation = getTopLevelClass(ComposeClassIds.INSTANCE.getLiveLiteralInfo());
        this.liveLiteralFileInfoAnnotation = getTopLevelClass(ComposeClassIds.INSTANCE.getLiveLiteralFileInfo());
        this.stateInterface = getTopLevelClass(ComposeClassIds.INSTANCE.getState());
        this.NoLiveLiteralsAnnotation = getTopLevelClass(ComposeClassIds.INSTANCE.getNoLiveLiterals());
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, this);
    }

    private final boolean hasNoLiveLiteralsAnnotation(IrAnnotationContainer irAnnotationContainer) {
        List<IrConstructorCall> annotations = irAnnotationContainer.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        for (IrConstructorCall irConstructorCall : annotations) {
            if (Intrinsics.areEqual(irConstructorCall.getSymbol().getOwner(), IrUtilsKt.getPrimaryConstructor(this.NoLiveLiteralsAnnotation.getOwner()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T enter(String str, Function0<? extends T> function0) {
        return (T) this.keyVisitor.enter(str, function0);
    }

    private final <T> T siblings(String str, Function0<? extends T> function0) {
        return (T) this.keyVisitor.siblings(str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T siblings(Function0<? extends T> function0) {
        return (T) this.keyVisitor.siblings(function0);
    }

    private final IrExpression irGetLiveLiteralsClass(int i, int i2) {
        IrClass irClass = this.liveLiteralsClass;
        Intrinsics.checkNotNull(irClass);
        IrClass irClass2 = this.liveLiteralsClass;
        Intrinsics.checkNotNull(irClass2);
        return new IrGetObjectValueImpl(i, i2, IrUtilsKt.getDefaultType(irClass), irClass2.getSymbol());
    }

    private final String asJvmFriendlyString(Name name) {
        return !name.isSpecial() ? name.getIdentifier() : StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(name.asString(), (char) Typography.less, (char) Typography.dollar, false, 4, (Object) null), (char) Typography.greater, (char) Typography.dollar, false, 4, (Object) null), ' ', (char) SignatureVisitor.SUPER, false, 4, (Object) null);
    }

    private final IrConstructorCall irLiveLiteralInfoAnnotation(String str, int i) {
        IrConstructorCall irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType(this.liveLiteralInfoAnnotation), (IrConstructorSymbol) SequencesKt.single(IrUtilsKt.getConstructors(this.liveLiteralInfoAnnotation)), 0, 0, 2, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
        irConstructorCallImpl.putValueArgument(0, irConst(str));
        irConstructorCallImpl.putValueArgument(1, irConst(i));
        return irConstructorCallImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrConstructorCall irLiveLiteralFileInfoAnnotation(String str) {
        IrConstructorCall irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType(this.liveLiteralFileInfoAnnotation), (IrConstructorSymbol) SequencesKt.single(IrUtilsKt.getConstructors(this.liveLiteralFileInfoAnnotation)), 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
        irConstructorCallImpl.putValueArgument(0, irConst(str));
        return irConstructorCallImpl;
    }

    private final IrSimpleFunction irLiveLiteralGetter(String str, IrExpression irExpression, IrType irType, int i) {
        IrExpression irNot;
        IrDeclarationParent irDeclarationParent = this.liveLiteralsClass;
        Intrinsics.checkNotNull(irDeclarationParent);
        IrType makeNullable = IrTypesKt.makeNullable(IrTypesKt.typeWith(this.stateInterface.getOwner(), new IrType[]{irType}));
        IrSimpleFunctionSymbol propertyGetter = AdditionalIrUtilsKt.getPropertyGetter(this.stateInterface, "value");
        Intrinsics.checkNotNull(propertyGetter);
        IrFactory factory = irDeclarationParent.getFactory();
        IrPropertyBuilder irPropertyBuilder = new IrPropertyBuilder();
        irPropertyBuilder.setName(Name.identifier(str));
        irPropertyBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
        IrProperty buildProperty = DeclarationBuildersKt.buildProperty(factory, irPropertyBuilder);
        irDeclarationParent.getDeclarations().add(buildProperty);
        IrDeclarationParent irDeclarationParent2 = irDeclarationParent;
        buildProperty.setParent(irDeclarationParent2);
        IrFactory irFactory = getContext().getIrFactory();
        IrFieldBuilder irFieldBuilder = new IrFieldBuilder();
        irFieldBuilder.setName(Name.identifier(str));
        irFieldBuilder.setStatic(true);
        irFieldBuilder.setType(irType);
        irFieldBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
        IrField buildField = DeclarationBuildersKt.buildField(irFactory, irFieldBuilder);
        buildField.setCorrespondingPropertySymbol(buildProperty.getSymbol());
        buildField.setParent(irDeclarationParent2);
        buildField.setInitializer(new IrExpressionBodyImpl(-2, -2, irExpression));
        buildProperty.setBackingField(buildField);
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        Name special = Name.special("<get-" + buildProperty.getName() + Typography.greater);
        Intrinsics.checkNotNullExpressionValue(special, "special(\"<get-${this@addGetter.name}>\")");
        irFunctionBuilder.setName(special);
        irFunctionBuilder.setReturnType(irType);
        irFunctionBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
        irFunctionBuilder.setOrigin(IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE);
        IrFunction buildFunction = DeclarationBuildersKt.buildFunction(buildProperty.getFactory(), irFunctionBuilder);
        buildProperty.setGetter(buildFunction);
        buildFunction.setCorrespondingPropertySymbol(buildProperty.getSymbol());
        buildFunction.setParent(buildProperty.getParent());
        buildFunction.setCorrespondingPropertySymbol(buildProperty.getSymbol());
        IrValueParameter thisReceiver = irDeclarationParent.getThisReceiver();
        Intrinsics.checkNotNull(thisReceiver);
        IrValueDeclaration copyTo$default = IrUtilsKt.copyTo$default(thisReceiver, buildFunction, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null);
        buildFunction.setDispatchReceiverParameter(copyTo$default);
        IrBuilderWithScope declarationIrBuilder = new DeclarationIrBuilder(getContext(), buildFunction.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBlockBodyBuilder = new IrBlockBodyBuilder(declarationIrBuilder.getContext(), declarationIrBuilder.getScope(), declarationIrBuilder.getStartOffset(), declarationIrBuilder.getEndOffset());
        IrBuilderWithScope irBuilderWithScope = irBlockBodyBuilder;
        IrField backingField = buildProperty.getBackingField();
        Intrinsics.checkNotNull(backingField);
        irBlockBodyBuilder.unaryPlus(ExpressionHelpersKt.irReturn(irBuilderWithScope, ExpressionHelpersKt.irGetField$default(irBuilderWithScope, ExpressionHelpersKt.irGet(irBuilderWithScope, copyTo$default), backingField, (IrType) null, 4, (Object) null)));
        buildFunction.setBody(irBlockBodyBuilder.doBuild());
        IrFactory factory2 = irDeclarationParent.getFactory();
        IrPropertyBuilder irPropertyBuilder2 = new IrPropertyBuilder();
        irPropertyBuilder2.setName(Name.identifier("State$" + str));
        irPropertyBuilder2.setVisibility(DescriptorVisibilities.PRIVATE);
        irPropertyBuilder2.setVar(true);
        IrProperty buildProperty2 = DeclarationBuildersKt.buildProperty(factory2, irPropertyBuilder2);
        irDeclarationParent.getDeclarations().add(buildProperty2);
        buildProperty2.setParent(irDeclarationParent2);
        IrFactory irFactory2 = getContext().getIrFactory();
        IrFieldBuilder irFieldBuilder2 = new IrFieldBuilder();
        irFieldBuilder2.setName(Name.identifier("State$" + str));
        irFieldBuilder2.setType(makeNullable);
        irFieldBuilder2.setVisibility(DescriptorVisibilities.PRIVATE);
        irFieldBuilder2.setStatic(true);
        IrField buildField2 = DeclarationBuildersKt.buildField(irFactory2, irFieldBuilder2);
        buildField2.setCorrespondingPropertySymbol(buildProperty2.getSymbol());
        buildField2.setParent(irDeclarationParent2);
        buildProperty2.setBackingField(buildField2);
        IrFunctionBuilder irFunctionBuilder2 = new IrFunctionBuilder();
        Name special2 = Name.special("<get-" + buildProperty2.getName() + Typography.greater);
        Intrinsics.checkNotNullExpressionValue(special2, "special(\"<get-${this@addGetter.name}>\")");
        irFunctionBuilder2.setName(special2);
        irFunctionBuilder2.setReturnType(makeNullable);
        irFunctionBuilder2.setVisibility(DescriptorVisibilities.PRIVATE);
        irFunctionBuilder2.setOrigin(IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE);
        IrFunction buildFunction2 = DeclarationBuildersKt.buildFunction(buildProperty2.getFactory(), irFunctionBuilder2);
        buildProperty2.setGetter(buildFunction2);
        buildFunction2.setCorrespondingPropertySymbol(buildProperty2.getSymbol());
        buildFunction2.setParent(buildProperty2.getParent());
        buildFunction2.setCorrespondingPropertySymbol(buildProperty2.getSymbol());
        IrValueParameter thisReceiver2 = irDeclarationParent.getThisReceiver();
        Intrinsics.checkNotNull(thisReceiver2);
        IrValueDeclaration copyTo$default2 = IrUtilsKt.copyTo$default(thisReceiver2, buildFunction2, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null);
        buildFunction2.setDispatchReceiverParameter(copyTo$default2);
        IrBuilderWithScope declarationIrBuilder2 = new DeclarationIrBuilder(getContext(), buildFunction2.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBlockBodyBuilder2 = new IrBlockBodyBuilder(declarationIrBuilder2.getContext(), declarationIrBuilder2.getScope(), declarationIrBuilder2.getStartOffset(), declarationIrBuilder2.getEndOffset());
        IrBuilderWithScope irBuilderWithScope2 = irBlockBodyBuilder2;
        IrField backingField2 = buildProperty2.getBackingField();
        Intrinsics.checkNotNull(backingField2);
        irBlockBodyBuilder2.unaryPlus(ExpressionHelpersKt.irReturn(irBuilderWithScope2, ExpressionHelpersKt.irGetField$default(irBuilderWithScope2, ExpressionHelpersKt.irGet(irBuilderWithScope2, copyTo$default2), backingField2, (IrType) null, 4, (Object) null)));
        buildFunction2.setBody(irBlockBodyBuilder2.doBuild());
        IrFunctionBuilder irFunctionBuilder3 = new IrFunctionBuilder();
        Name name = buildProperty2.getName();
        irFunctionBuilder3.setName(Name.special("<set-" + name + ">"));
        irFunctionBuilder3.setReturnType(getContext().getIrBuiltIns().getUnitType());
        irFunctionBuilder3.setVisibility(DescriptorVisibilities.PRIVATE);
        irFunctionBuilder3.setOrigin(IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE);
        IrFunction buildFunction3 = buildFunction(getContext().getIrFactory(), irFunctionBuilder3);
        buildProperty2.setSetter(buildFunction3);
        buildFunction3.setParent(buildProperty2.getParent());
        buildFunction3.setCorrespondingPropertySymbol(buildProperty2.getSymbol());
        IrValueParameter thisReceiver3 = irDeclarationParent.getThisReceiver();
        Intrinsics.checkNotNull(thisReceiver3);
        IrFunction irFunction = buildFunction3;
        IrValueDeclaration copyTo$default3 = IrUtilsKt.copyTo$default(thisReceiver3, irFunction, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null);
        buildFunction3.setDispatchReceiverParameter(copyTo$default3);
        IrValueDeclaration addValueParameter$default = DeclarationBuildersKt.addValueParameter$default(irFunction, "value", makeNullable, (IrDeclarationOrigin) null, 4, (Object) null);
        IrBuilderWithScope declarationIrBuilder3 = new DeclarationIrBuilder(getContext(), buildFunction3.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBlockBodyBuilder3 = new IrBlockBodyBuilder(declarationIrBuilder3.getContext(), declarationIrBuilder3.getScope(), declarationIrBuilder3.getStartOffset(), declarationIrBuilder3.getEndOffset());
        IrBuilderWithScope irBuilderWithScope3 = irBlockBodyBuilder3;
        IrField backingField3 = buildProperty2.getBackingField();
        Intrinsics.checkNotNull(backingField3);
        irBlockBodyBuilder3.unaryPlus(ExpressionHelpersKt.irSetField$default(irBuilderWithScope3, ExpressionHelpersKt.irGet(irBuilderWithScope3, copyTo$default3), backingField3, ExpressionHelpersKt.irGet(irBuilderWithScope3, addValueParameter$default), (IrStatementOrigin) null, 8, (Object) null));
        buildFunction3.setBody(irBlockBodyBuilder3.doBuild());
        IrSimpleFunction addFunction$default = DeclarationBuildersKt.addFunction$default(irDeclarationParent, str, irType, (Modality) null, (DescriptorVisibility) null, false, false, false, false, (IrDeclarationOrigin) null, 0, 0, 2044, (Object) null);
        IrValueDeclaration dispatchReceiverParameter = addFunction$default.getDispatchReceiverParameter();
        Intrinsics.checkNotNull(dispatchReceiverParameter);
        addFunction$default.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCall>) addFunction$default.getAnnotations(), irLiveLiteralInfoAnnotation(str, i)));
        IrBuilderWithScope declarationIrBuilder4 = new DeclarationIrBuilder(getContext(), addFunction$default.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBlockBodyBuilder4 = new IrBlockBodyBuilder(declarationIrBuilder4.getContext(), declarationIrBuilder4.getScope(), declarationIrBuilder4.getStartOffset(), declarationIrBuilder4.getEndOffset());
        if (this.usePerFileEnabledFlag) {
            IrBuilderWithScope irBuilderWithScope4 = irBlockBodyBuilder4;
            IrFunctionSymbol irFunctionSymbol = this.liveLiteralsEnabledSymbol;
            Intrinsics.checkNotNull(irFunctionSymbol);
            irNot = irNot((IrExpression) ExpressionHelpersKt.irGet(irBuilderWithScope4, getBuiltIns().getBooleanType(), ExpressionHelpersKt.irGet(irBuilderWithScope4, dispatchReceiverParameter), irFunctionSymbol));
        } else {
            irNot = irNot((IrExpression) ExpressionHelpersKt.irCall(irBlockBodyBuilder4, this.isLiveLiteralsEnabled));
        }
        IrBuilderWithScope irBuilderWithScope5 = irBlockBodyBuilder4;
        IrValueDeclaration irValueDeclaration = dispatchReceiverParameter;
        IrSimpleFunction getter = buildProperty.getGetter();
        Intrinsics.checkNotNull(getter);
        irBlockBodyBuilder4.unaryPlus(irIf(irNot, (IrExpression) ExpressionHelpersKt.irReturn(irBuilderWithScope5, ExpressionHelpersKt.irGet(irBuilderWithScope5, irType, ExpressionHelpersKt.irGet(irBuilderWithScope5, irValueDeclaration), getter.getSymbol()))));
        IrSimpleFunction getter2 = buildProperty2.getGetter();
        Intrinsics.checkNotNull(getter2);
        IrValueDeclaration irTemporary$default = ExpressionHelpersKt.irTemporary$default((IrStatementsBuilder) irBlockBodyBuilder4, ExpressionHelpersKt.irGet(irBuilderWithScope5, makeNullable, ExpressionHelpersKt.irGet(irBuilderWithScope5, irValueDeclaration), getter2.getSymbol()), (String) null, (IrType) null, false, (IrDeclarationOrigin) null, 30, (Object) null);
        IrStatementsBuilder irBlockBuilder = new IrBlockBuilder(irBuilderWithScope5.getContext(), irBuilderWithScope5.getScope(), irBuilderWithScope5.getStartOffset(), irBuilderWithScope5.getEndOffset(), (IrStatementOrigin) null, makeNullable, false, 64, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBuilderWithScope6 = (IrBuilderWithScope) irBlockBuilder;
        IrExpression irCall = ExpressionHelpersKt.irCall(irBuilderWithScope6, this.liveLiteral);
        irCall.putValueArgument(0, ExpressionHelpersKt.irString(irBuilderWithScope6, str));
        IrSimpleFunction getter3 = buildProperty.getGetter();
        Intrinsics.checkNotNull(getter3);
        irCall.putValueArgument(1, ExpressionHelpersKt.irGet(irBuilderWithScope6, irType, ExpressionHelpersKt.irGet(irBuilderWithScope6, irValueDeclaration), getter3.getSymbol()));
        irCall.putTypeArgument(0, irType);
        IrValueDeclaration irTemporary$default2 = ExpressionHelpersKt.irTemporary$default(irBlockBuilder, irCall, (String) null, (IrType) null, false, (IrDeclarationOrigin) null, 30, (Object) null);
        IrSimpleFunction setter = buildProperty2.getSetter();
        Intrinsics.checkNotNull(setter);
        IrValueDeclaration irValueDeclaration2 = irTemporary$default2;
        irBlockBuilder.unaryPlus(ExpressionHelpersKt.irSet(irBuilderWithScope6, makeNullable, ExpressionHelpersKt.irGet(irBuilderWithScope6, irValueDeclaration), setter.getSymbol(), ExpressionHelpersKt.irGet(irBuilderWithScope6, irValueDeclaration2)));
        irBlockBuilder.unaryPlus(ExpressionHelpersKt.irGet(irBuilderWithScope6, irValueDeclaration2));
        Unit unit = Unit.INSTANCE;
        IrExpression irIfNull = ExpressionHelpersKt.irIfNull(irBuilderWithScope5, makeNullable, ExpressionHelpersKt.irGet(irBuilderWithScope5, irTemporary$default), irBlockBuilder.doBuild(), ExpressionHelpersKt.irGet(irBuilderWithScope5, irTemporary$default));
        IrExpression irCallImpl = new IrCallImpl(-1, -1, irType, propertyGetter, propertyGetter.getOwner().getTypeParameters().size(), propertyGetter.getOwner().getValueParameters().size(), IrStatementOrigin.FOR_LOOP_ITERATOR.INSTANCE, (IrClassSymbol) null, 128, (DefaultConstructorMarker) null);
        irCallImpl.setDispatchReceiver(irIfNull);
        irBlockBodyBuilder4.unaryPlus(ExpressionHelpersKt.irReturn(irBuilderWithScope5, irCallImpl));
        addFunction$default.setBody(irBlockBodyBuilder4.doBuild());
        return addFunction$default;
    }

    public IrExpression visitConst(IrConst<?> irConst) {
        if (Intrinsics.areEqual(irConst.getKind(), IrConstKind.Null.INSTANCE)) {
            return (IrExpression) irConst;
        }
        Pair<String, Boolean> buildPath = this.keyVisitor.buildPath(irConst.getKind().getAsString(), "$", "-");
        String component1 = buildPath.component1();
        if (!buildPath.component2().booleanValue()) {
            IrFile irFile = this.currentFile;
            if (irFile == null) {
                return (IrExpression) irConst;
            }
            SourceRangeInfo sourceRangeInfo = irFile.getFileEntry().getSourceRangeInfo(irConst.getStartOffset(), irConst.getEndOffset());
            String filePath = sourceRangeInfo.getFilePath();
            int startLineNumber = sourceRangeInfo.getStartLineNumber();
            int startColumnNumber = sourceRangeInfo.getStartColumnNumber();
            throw new IllegalStateException(("Duplicate live literal key found: " + component1 + "\nCaused by element at: " + filePath + ":" + startLineNumber + ":" + startColumnNumber + "\nIf you encounter this error, please file a bug at https://issuetracker.google.com/issues?q=componentid:610764\nTry adding the `@NoLiveLiterals` annotation around the surrounding code to avoid this exception.").toString());
        } else if (this.liveLiteralsEnabled) {
            IrSimpleFunction irLiveLiteralGetter = irLiveLiteralGetter(component1, (IrExpression) IrConstImplKt.copyWithOffsets(irConst, -1, -1), irConst.getType(), irConst.getStartOffset());
            IrExpression irCallImpl = new IrCallImpl(irConst.getStartOffset(), irConst.getEndOffset(), irConst.getType(), irLiveLiteralGetter.getSymbol(), irLiveLiteralGetter.getSymbol().getOwner().getTypeParameters().size(), irLiveLiteralGetter.getSymbol().getOwner().getValueParameters().size(), (IrStatementOrigin) null, (IrClassSymbol) null, 192, (DefaultConstructorMarker) null);
            irCallImpl.setDispatchReceiver(irGetLiveLiteralsClass(irConst.getStartOffset(), irConst.getEndOffset()));
            return irCallImpl;
        } else {
            return (IrExpression) irConst;
        }
    }

    public IrStatement visitClass(final IrClass irClass) {
        if (!hasNoLiveLiteralsAnnotation((IrAnnotationContainer) irClass) && !IrUtilsKt.isAnnotationClass(irClass)) {
            String asJvmFriendlyString = asJvmFriendlyString(irClass.getName());
            return (IrStatement) siblings("class-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitClass$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrStatement invoke() {
                    IrStatement visitClass;
                    visitClass = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitClass(irClass);
                    return visitClass;
                }
            });
        }
        return (IrStatement) irClass;
    }

    public Set<String> makeKeySet() {
        return new LinkedHashSet();
    }

    public IrFile visitFile(final IrFile irFile) {
        try {
            if (hasNoLiveLiteralsAnnotation((IrAnnotationContainer) irFile)) {
                return irFile;
            }
            final String str = (String) CollectionsKt.last((List<? extends Object>) StringsKt.split$default((CharSequence) irFile.getFileEntry().getName(), new char[]{'/'}, false, 0, 6, (Object) null));
            final Set<String> makeKeySet = makeKeySet();
            return (IrFile) this.keyVisitor.root(makeKeySet, new Function0<IrFile>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitFile$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrFile invoke() {
                    IrSimpleFunctionSymbol irSimpleFunctionSymbol;
                    IrClass irClass;
                    IrConstructorCall irLiveLiteralFileInfoAnnotation;
                    boolean z;
                    IrDeclarationContainer visitFile;
                    boolean z2;
                    irSimpleFunctionSymbol = LiveLiteralTransformer.this.liveLiteralsEnabledSymbol;
                    irClass = LiveLiteralTransformer.this.liveLiteralsClass;
                    IrFactory irFactory = LiveLiteralTransformer.this.getContext().getIrFactory();
                    String str2 = str;
                    IrClassBuilder irClassBuilder = new IrClassBuilder();
                    irClassBuilder.setKind(ClassKind.OBJECT);
                    irClassBuilder.setVisibility(DescriptorVisibilities.INTERNAL);
                    String filePartShortName = PackagePartClassUtils.getFilePartShortName(str2);
                    irClassBuilder.setName(Name.identifier("LiveLiterals$" + filePartShortName));
                    IrDeclaration buildClass = DeclarationBuildersKt.buildClass(irFactory, irClassBuilder);
                    LiveLiteralTransformer liveLiteralTransformer = LiveLiteralTransformer.this;
                    IrFile irFile2 = irFile;
                    IrUtilsKt.createParameterDeclarations(buildClass);
                    irLiveLiteralFileInfoAnnotation = liveLiteralTransformer.irLiveLiteralFileInfoAnnotation(irFile2.getFileEntry().getName());
                    buildClass.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCall>) buildClass.getAnnotations(), irLiveLiteralFileInfoAnnotation));
                    IrFactory factory = buildClass.getFactory();
                    IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
                    irFunctionBuilder.setPrimary(true);
                    irFunctionBuilder.setReturnType(IrUtilsKt.getDefaultType(buildClass));
                    IrConstructor buildConstructor = DeclarationBuildersKt.buildConstructor(factory, irFunctionBuilder);
                    buildClass.getDeclarations().add(buildConstructor);
                    IrDeclarationParent irDeclarationParent = (IrDeclarationParent) buildClass;
                    buildConstructor.setParent(irDeclarationParent);
                    IrBuilderWithScope declarationIrBuilder = new DeclarationIrBuilder(liveLiteralTransformer.getContext(), buildClass.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
                    IrBuilderWithScope irBlockBodyBuilder = new IrBlockBodyBuilder(declarationIrBuilder.getContext(), declarationIrBuilder.getScope(), declarationIrBuilder.getStartOffset(), declarationIrBuilder.getEndOffset());
                    IrConstructor primaryConstructor = IrUtilsKt.getPrimaryConstructor(irBlockBodyBuilder.getContext().getIrBuiltIns().getAnyClass().getOwner());
                    Intrinsics.checkNotNull(primaryConstructor);
                    irBlockBodyBuilder.unaryPlus(ExpressionHelpersKt.irDelegatingConstructorCall(irBlockBodyBuilder, primaryConstructor));
                    buildConstructor.setBody(irBlockBodyBuilder.doBuild());
                    z = liveLiteralTransformer.usePerFileEnabledFlag;
                    IrSimpleFunctionSymbol irSimpleFunctionSymbol2 = null;
                    if (z) {
                        IrFactory factory2 = buildClass.getFactory();
                        IrPropertyBuilder irPropertyBuilder = new IrPropertyBuilder();
                        irPropertyBuilder.setName(Name.identifier("enabled"));
                        irPropertyBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
                        IrProperty buildProperty = DeclarationBuildersKt.buildProperty(factory2, irPropertyBuilder);
                        buildClass.getDeclarations().add(buildProperty);
                        buildProperty.setParent(irDeclarationParent);
                        IrFactory irFactory2 = liveLiteralTransformer.getContext().getIrFactory();
                        IrFieldBuilder irFieldBuilder = new IrFieldBuilder();
                        irFieldBuilder.setName(Name.identifier("enabled"));
                        irFieldBuilder.setStatic(true);
                        irFieldBuilder.setType(liveLiteralTransformer.getBuiltIns().getBooleanType());
                        irFieldBuilder.setVisibility(DescriptorVisibilities.PRIVATE);
                        IrField buildField = DeclarationBuildersKt.buildField(irFactory2, irFieldBuilder);
                        buildField.setCorrespondingPropertySymbol(buildProperty.getSymbol());
                        buildField.setParent(irDeclarationParent);
                        buildField.setInitializer(new IrExpressionBodyImpl(-2, -2, liveLiteralTransformer.irConst(false)));
                        buildProperty.setBackingField(buildField);
                        IrFunctionBuilder irFunctionBuilder2 = new IrFunctionBuilder();
                        Name special = Name.special("<get-" + buildProperty.getName() + Typography.greater);
                        Intrinsics.checkNotNullExpressionValue(special, "special(\"<get-${this@addGetter.name}>\")");
                        irFunctionBuilder2.setName(special);
                        irFunctionBuilder2.setReturnType(liveLiteralTransformer.getBuiltIns().getBooleanType());
                        irFunctionBuilder2.setVisibility(DescriptorVisibilities.PRIVATE);
                        irFunctionBuilder2.setOrigin(IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR.INSTANCE);
                        IrFunction buildFunction = DeclarationBuildersKt.buildFunction(buildProperty.getFactory(), irFunctionBuilder2);
                        buildProperty.setGetter(buildFunction);
                        buildFunction.setCorrespondingPropertySymbol(buildProperty.getSymbol());
                        buildFunction.setParent(buildProperty.getParent());
                        IrValueParameter thisReceiver = buildClass.getThisReceiver();
                        Intrinsics.checkNotNull(thisReceiver);
                        IrValueDeclaration copyTo$default = IrUtilsKt.copyTo$default(thisReceiver, buildFunction, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null);
                        buildFunction.setDispatchReceiverParameter(copyTo$default);
                        IrBuilderWithScope declarationIrBuilder2 = new DeclarationIrBuilder(liveLiteralTransformer.getContext(), buildFunction.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
                        IrBuilderWithScope irBlockBodyBuilder2 = new IrBlockBodyBuilder(declarationIrBuilder2.getContext(), declarationIrBuilder2.getScope(), declarationIrBuilder2.getStartOffset(), declarationIrBuilder2.getEndOffset());
                        IrBuilderWithScope irBuilderWithScope = irBlockBodyBuilder2;
                        IrField backingField = buildProperty.getBackingField();
                        Intrinsics.checkNotNull(backingField);
                        irBlockBodyBuilder2.unaryPlus(ExpressionHelpersKt.irReturn(irBuilderWithScope, ExpressionHelpersKt.irGetField$default(irBuilderWithScope, ExpressionHelpersKt.irGet(irBuilderWithScope, copyTo$default), backingField, (IrType) null, 4, (Object) null)));
                        buildFunction.setBody(irBlockBodyBuilder2.doBuild());
                        IrSimpleFunction getter = buildProperty.getGetter();
                        if (getter != null) {
                            irSimpleFunctionSymbol2 = getter.getSymbol();
                        }
                    }
                    try {
                        LiveLiteralTransformer.this.liveLiteralsClass = buildClass;
                        LiveLiteralTransformer.this.currentFile = irFile;
                        LiveLiteralTransformer.this.liveLiteralsEnabledSymbol = irSimpleFunctionSymbol2;
                        visitFile = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitFile(irFile);
                        z2 = LiveLiteralTransformer.this.liveLiteralsEnabled;
                        if (z2 && (!makeKeySet.isEmpty())) {
                            IrUtilsKt.addChild(visitFile, buildClass);
                        }
                        return visitFile;
                    } finally {
                        LiveLiteralTransformer.this.liveLiteralsClass = irClass;
                        LiveLiteralTransformer.this.liveLiteralsEnabledSymbol = irSimpleFunctionSymbol;
                    }
                }
            });
        } catch (Exception e) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e);
        } catch (ProcessCanceledException e2) {
            throw e2;
        }
    }

    public IrExpression visitTry(final IrTry irTry) {
        irTry.setTryResult((IrExpression) enter("try", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitTry$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irTry.getTryResult().transform(this, (Object) null);
            }
        }));
        siblings(new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitTry$2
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
                Object enter;
                final LiveLiteralTransformer liveLiteralTransformer = this;
                for (final IrCatch irCatch : irTry.getCatches()) {
                    enter = liveLiteralTransformer.enter("catch", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitTry$2$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final IrExpression invoke() {
                            return irCatch.getResult().transform(liveLiteralTransformer, (Object) null);
                        }
                    });
                    irCatch.setResult((IrExpression) enter);
                }
            }
        });
        irTry.setFinallyExpression((IrExpression) enter("finally", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitTry$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression finallyExpression = irTry.getFinallyExpression();
                if (finallyExpression != null) {
                    return finallyExpression.transform(this, (Object) null);
                }
                return null;
            }
        }));
        return (IrExpression) irTry;
    }

    public IrExpression visitDelegatingConstructorCall(final IrDelegatingConstructorCall irDelegatingConstructorCall) {
        IrDeclaration irDeclaration = (IrConstructor) irDelegatingConstructorCall.getSymbol().getOwner();
        if (IrUtilsKt.isAnnotationClass(IrUtilsKt.getParentAsClass(irDeclaration))) {
            return (IrExpression) irDelegatingConstructorCall;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irDeclaration.getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrDelegatingConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitDelegatingConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrDelegatingConstructorCall invoke() {
                Object enter;
                Object enter2;
                IrDelegatingConstructorCall irDelegatingConstructorCall2 = irDelegatingConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrDelegatingConstructorCall irDelegatingConstructorCall3 = irDelegatingConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitDelegatingConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irDelegatingConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(liveLiteralTransformer2, (Object) null);
                        }
                        return null;
                    }
                });
                irDelegatingConstructorCall2.setDispatchReceiver((IrExpression) enter);
                IrDelegatingConstructorCall irDelegatingConstructorCall4 = irDelegatingConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrDelegatingConstructorCall irDelegatingConstructorCall5 = irDelegatingConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitDelegatingConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irDelegatingConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(liveLiteralTransformer4, (Object) null);
                        }
                        return null;
                    }
                });
                irDelegatingConstructorCall4.setExtensionReceiver((IrExpression) enter2);
                int valueArgumentsCount = irDelegatingConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irDelegatingConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrDelegatingConstructorCall irDelegatingConstructorCall6 = irDelegatingConstructorCall;
                        final LiveLiteralTransformer liveLiteralTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitDelegatingConstructorCall$1.3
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
                                irDelegatingConstructorCall6.putValueArgument(i, valueArgument.transform(liveLiteralTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irDelegatingConstructorCall;
            }
        });
    }

    public IrExpression visitEnumConstructorCall(final IrEnumConstructorCall irEnumConstructorCall) {
        String asJvmFriendlyString = asJvmFriendlyString(irEnumConstructorCall.getSymbol().getOwner().getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrEnumConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitEnumConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrEnumConstructorCall invoke() {
                Object enter;
                Object enter2;
                IrEnumConstructorCall irEnumConstructorCall2 = irEnumConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrEnumConstructorCall irEnumConstructorCall3 = irEnumConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitEnumConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irEnumConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(liveLiteralTransformer2, (Object) null);
                        }
                        return null;
                    }
                });
                irEnumConstructorCall2.setDispatchReceiver((IrExpression) enter);
                IrEnumConstructorCall irEnumConstructorCall4 = irEnumConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrEnumConstructorCall irEnumConstructorCall5 = irEnumConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitEnumConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irEnumConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(liveLiteralTransformer4, (Object) null);
                        }
                        return null;
                    }
                });
                irEnumConstructorCall4.setExtensionReceiver((IrExpression) enter2);
                int valueArgumentsCount = irEnumConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irEnumConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrEnumConstructorCall irEnumConstructorCall6 = irEnumConstructorCall;
                        final LiveLiteralTransformer liveLiteralTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitEnumConstructorCall$1.3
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
                                irEnumConstructorCall6.putValueArgument(i, valueArgument.transform(liveLiteralTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irEnumConstructorCall;
            }
        });
    }

    public IrExpression visitConstructorCall(final IrConstructorCall irConstructorCall) {
        IrDeclaration irDeclaration = (IrConstructor) irConstructorCall.getSymbol().getOwner();
        if (IrUtilsKt.isAnnotationClass(IrUtilsKt.getParentAsClass(irDeclaration))) {
            return (IrExpression) irConstructorCall;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irDeclaration.getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrConstructorCall invoke() {
                Object enter;
                Object enter2;
                IrConstructorCall irConstructorCall2 = irConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrConstructorCall irConstructorCall3 = irConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(liveLiteralTransformer2, (Object) null);
                        }
                        return null;
                    }
                });
                irConstructorCall2.setDispatchReceiver((IrExpression) enter);
                IrConstructorCall irConstructorCall4 = irConstructorCall;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrConstructorCall irConstructorCall5 = irConstructorCall;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(liveLiteralTransformer4, (Object) null);
                        }
                        return null;
                    }
                });
                irConstructorCall4.setExtensionReceiver((IrExpression) enter2);
                int valueArgumentsCount = irConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrConstructorCall irConstructorCall6 = irConstructorCall;
                        final LiveLiteralTransformer liveLiteralTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitConstructorCall$1.3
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
                                irConstructorCall6.putValueArgument(i, valueArgument.transform(liveLiteralTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irConstructorCall;
            }
        });
    }

    public IrExpression visitCall(final IrCall irCall) {
        String asJvmFriendlyString = asJvmFriendlyString(irCall.getSymbol().getOwner().getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrCall invoke() {
                Object enter;
                Object enter2;
                IrCall irCall2 = irCall;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrCall irCall3 = irCall;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(liveLiteralTransformer2, (Object) null);
                        }
                        return null;
                    }
                });
                irCall2.setDispatchReceiver((IrExpression) enter);
                IrCall irCall4 = irCall;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrCall irCall5 = irCall;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(liveLiteralTransformer4, (Object) null);
                        }
                        return null;
                    }
                });
                irCall4.setExtensionReceiver((IrExpression) enter2);
                int valueArgumentsCount = irCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrCall irCall6 = irCall;
                        final LiveLiteralTransformer liveLiteralTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitCall$1.3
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
                                irCall6.putValueArgument(i, valueArgument.transform(liveLiteralTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irCall;
            }
        });
    }

    public IrStatement visitEnumEntry(final IrEnumEntry irEnumEntry) {
        String asJvmFriendlyString = asJvmFriendlyString(irEnumEntry.getName());
        return (IrStatement) enter("entry-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitEnumEntry$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitEnumEntry;
                visitEnumEntry = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitEnumEntry(irEnumEntry);
                return visitEnumEntry;
            }
        });
    }

    public IrExpression visitVararg(final IrVararg irVararg) {
        return !(irVararg instanceof IrVarargImpl) ? (IrExpression) irVararg : (IrExpression) enter("vararg", new Function0<IrVarargImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitVararg$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrVarargImpl invoke() {
                Object enter;
                IrVararg irVararg2 = irVararg;
                final LiveLiteralTransformer liveLiteralTransformer = this;
                int i = 0;
                for (Object obj : irVararg.getElements()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final IrVarargElement irVarargElement = (IrVarargElement) obj;
                    List elements = irVararg2.getElements();
                    enter = liveLiteralTransformer.enter(String.valueOf(i), new Function0<IrVarargElement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitVararg$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final IrVarargElement invoke() {
                            IrVarargElement transform = irVarargElement.transform(liveLiteralTransformer, (Object) null);
                            Intrinsics.checkNotNull(transform, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrVarargElement");
                            return transform;
                        }
                    });
                    elements.set(i, enter);
                    i = i2;
                }
                return irVararg;
            }
        });
    }

    public IrStatement visitSimpleFunction(final IrSimpleFunction irSimpleFunction) {
        String str;
        if (hasNoLiveLiteralsAnnotation((IrAnnotationContainer) irSimpleFunction)) {
            return (IrStatement) irSimpleFunction;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irSimpleFunction.getName());
        if (Intrinsics.areEqual(asJvmFriendlyString, "<anonymous>")) {
            str = "lambda";
        } else {
            str = "fun-" + asJvmFriendlyString;
        }
        return (IrStatement) enter(str, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitSimpleFunction$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitSimpleFunction;
                visitSimpleFunction = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSimpleFunction(irSimpleFunction);
                return visitSimpleFunction;
            }
        });
    }

    public IrExpression visitLoop(final IrLoop irLoop) {
        IrStatementOrigin origin = irLoop.getOrigin();
        return Intrinsics.areEqual(origin, IrStatementOrigin.WHILE_LOOP.INSTANCE) ? true : Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE) ? (IrExpression) enter("loop", new Function0<IrLoop>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitLoop$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrLoop invoke() {
                Object enter;
                IrLoop irLoop2 = irLoop;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrLoop irLoop3 = irLoop;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter(TtmlNode.TAG_BODY, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitLoop$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression body = irLoop3.getBody();
                        if (body != null) {
                            return body.transform(liveLiteralTransformer2, (Object) null);
                        }
                        return null;
                    }
                });
                irLoop2.setBody((IrExpression) enter);
                return irLoop;
            }
        }) : (IrExpression) enter("loop", new Function0<IrLoop>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitLoop$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrLoop invoke() {
                Object enter;
                Object enter2;
                IrLoop irLoop2 = irLoop;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrLoop irLoop3 = irLoop;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("cond", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitLoop$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        return irLoop3.getCondition().transform(liveLiteralTransformer2, (Object) null);
                    }
                });
                irLoop2.setCondition((IrExpression) enter);
                IrLoop irLoop4 = irLoop;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrLoop irLoop5 = irLoop;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter(TtmlNode.TAG_BODY, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitLoop$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression body = irLoop5.getBody();
                        if (body != null) {
                            return body.transform(liveLiteralTransformer4, (Object) null);
                        }
                        return null;
                    }
                });
                irLoop4.setBody((IrExpression) enter2);
                return irLoop;
            }
        });
    }

    public IrExpression visitStringConcatenation(final IrStringConcatenation irStringConcatenation) {
        return !(irStringConcatenation instanceof IrStringConcatenationImpl) ? (IrExpression) irStringConcatenation : (IrExpression) enter("str", new Function0<IrStringConcatenationImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitStringConcatenation$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStringConcatenationImpl invoke() {
                Object siblings;
                LiveLiteralTransformer liveLiteralTransformer = LiveLiteralTransformer.this;
                final IrStringConcatenation irStringConcatenation2 = irStringConcatenation;
                final LiveLiteralTransformer liveLiteralTransformer2 = LiveLiteralTransformer.this;
                siblings = liveLiteralTransformer.siblings(new Function0<IrStringConcatenationImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitStringConcatenation$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrStringConcatenationImpl invoke() {
                        Object enter;
                        IrStringConcatenation irStringConcatenation3 = irStringConcatenation2;
                        final LiveLiteralTransformer liveLiteralTransformer3 = liveLiteralTransformer2;
                        int i = 0;
                        for (Object obj : irStringConcatenation2.getArguments()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final IrExpression irExpression = (IrExpression) obj;
                            List arguments = irStringConcatenation3.getArguments();
                            enter = liveLiteralTransformer3.enter(String.valueOf(i), new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitStringConcatenation$1$1$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final IrExpression invoke() {
                                    return irExpression.transform(liveLiteralTransformer3, (Object) null);
                                }
                            });
                            arguments.set(i, enter);
                            i = i2;
                        }
                        return irStringConcatenation2;
                    }
                });
                return (IrStringConcatenationImpl) siblings;
            }
        });
    }

    public IrExpression visitWhen(final IrWhen irWhen) {
        IrStatementOrigin origin = irWhen.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.ANDAND.INSTANCE)) {
            irWhen.getBranches().set(0, ((IrBranch) irWhen.getBranches().get(0)).transform((IrElementTransformer) this, (Object) null));
            return (IrExpression) irWhen;
        } else if (!Intrinsics.areEqual(origin, IrStatementOrigin.OROR.INSTANCE)) {
            return Intrinsics.areEqual(origin, IrStatementOrigin.IF.INSTANCE) ? (IrExpression) siblings("if", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitWhen$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitWhen;
                    visitWhen = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitWhen(irWhen);
                    return visitWhen;
                }
            }) : (IrExpression) siblings("when", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitWhen$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitWhen;
                    visitWhen = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitWhen(irWhen);
                    return visitWhen;
                }
            });
        } else {
            irWhen.getBranches().set(1, ((IrBranch) irWhen.getBranches().get(1)).transform((IrElementTransformer) this, (Object) null));
            return (IrExpression) irWhen;
        }
    }

    public IrStatement visitValueParameter(final IrValueParameter irValueParameter) {
        String asJvmFriendlyString = asJvmFriendlyString(irValueParameter.getName());
        return (IrStatement) enter("param-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitValueParameter$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitValueParameter;
                visitValueParameter = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitValueParameter(irValueParameter);
                return visitValueParameter;
            }
        });
    }

    public IrElseBranch visitElseBranch(final IrElseBranch irElseBranch) {
        return new IrElseBranchImpl(irElseBranch.getStartOffset(), irElseBranch.getEndOffset(), irElseBranch.getCondition(), (IrExpression) enter("else", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitElseBranch$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irElseBranch.getResult().transform(this, (Object) null);
            }
        }));
    }

    public IrBranch visitBranch(final IrBranch irBranch) {
        return new IrBranchImpl(irBranch.getStartOffset(), irBranch.getEndOffset(), (IrExpression) enter("cond", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitBranch$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irBranch.getCondition().transform(this, (Object) null);
            }
        }), (IrExpression) enter(Constants.AMP_PLAN_BRANCH, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitBranch$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irBranch.getResult().transform(this, (Object) null);
            }
        }));
    }

    public IrExpression visitComposite(final IrComposite irComposite) {
        return (IrExpression) siblings(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitComposite$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitComposite;
                visitComposite = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitComposite(irComposite);
                return visitComposite;
            }
        });
    }

    public IrExpression visitBlock(final IrBlock irBlock) {
        IrStatementOrigin origin = irBlock.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP.INSTANCE) ? true : Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE)) {
            List statements = irBlock.getStatements();
            IrStatement transform = ((IrStatement) irBlock.getStatements().get(1)).transform((IrElementTransformer) this, (Object) null);
            Intrinsics.checkNotNull(transform, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.IrStatement");
            statements.set(1, transform);
            return (IrExpression) irBlock;
        }
        return (IrExpression) siblings(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitBlock$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitBlock;
                visitBlock = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitBlock(irBlock);
                return visitBlock;
            }
        });
    }

    public IrExpression visitSetValue(final IrSetValue irSetValue) {
        IrValueDeclaration owner = irSetValue.getSymbol().getOwner();
        Name name = owner.getName();
        IrDeclarationOrigin origin = owner.getOrigin();
        if (!Intrinsics.areEqual(origin, IrDeclarationOrigin.FOR_LOOP_IMPLICIT_VARIABLE.INSTANCE) && !Intrinsics.areEqual(origin, IrDeclarationOrigin.IR_TEMPORARY_VARIABLE.INSTANCE) && !Intrinsics.areEqual(origin, IrDeclarationOrigin.FOR_LOOP_VARIABLE.INSTANCE)) {
            return (IrExpression) enter("set-" + name, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitSetValue$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitSetValue;
                    visitSetValue = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSetValue(irSetValue);
                    return visitSetValue;
                }
            });
        }
        return (IrExpression) irSetValue;
    }

    public IrExpression visitSetField(final IrSetField irSetField) {
        Name name = irSetField.getSymbol().getOwner().getName();
        return (IrExpression) enter("set-" + name, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitSetField$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitSetField;
                visitSetField = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSetField(irSetField);
                return visitSetField;
            }
        });
    }

    public IrBody visitBlockBody(final IrBlockBody irBlockBody) {
        return (IrBody) siblings(new Function0<IrBody>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitBlockBody$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrBody invoke() {
                IrBody visitBlockBody;
                visitBlockBody = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitBlockBody(irBlockBody);
                return visitBlockBody;
            }
        });
    }

    public IrStatement visitVariable(final IrVariable irVariable) {
        String asJvmFriendlyString = asJvmFriendlyString(irVariable.getName());
        return (IrStatement) enter("val-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitVariable$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitVariable;
                visitVariable = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitVariable(irVariable);
                return visitVariable;
            }
        });
    }

    public IrStatement visitProperty(final IrProperty irProperty) {
        if (hasNoLiveLiteralsAnnotation((IrAnnotationContainer) irProperty)) {
            return (IrStatement) irProperty;
        }
        final IrField backingField = irProperty.getBackingField();
        final IrSimpleFunction getter = irProperty.getGetter();
        final IrSimpleFunction setter = irProperty.getSetter();
        String asJvmFriendlyString = asJvmFriendlyString(irProperty.getName());
        return (IrStatement) enter("val-" + asJvmFriendlyString, new Function0<IrProperty>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitProperty$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrProperty invoke() {
                Object enter;
                Object enter2;
                irProperty.setBackingField(backingField);
                IrProperty irProperty2 = irProperty;
                LiveLiteralTransformer liveLiteralTransformer = this;
                final IrSimpleFunction irSimpleFunction = getter;
                final LiveLiteralTransformer liveLiteralTransformer2 = this;
                enter = liveLiteralTransformer.enter("get", new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitProperty$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        IrSimpleFunction irSimpleFunction2 = irSimpleFunction;
                        IrSimpleFunction transform = irSimpleFunction2 != null ? irSimpleFunction2.transform(liveLiteralTransformer2, (Object) null) : null;
                        if (transform instanceof IrSimpleFunction) {
                            return transform;
                        }
                        return null;
                    }
                });
                irProperty2.setGetter((IrSimpleFunction) enter);
                IrProperty irProperty3 = irProperty;
                LiveLiteralTransformer liveLiteralTransformer3 = this;
                final IrSimpleFunction irSimpleFunction2 = setter;
                final LiveLiteralTransformer liveLiteralTransformer4 = this;
                enter2 = liveLiteralTransformer3.enter("set", new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$visitProperty$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        IrSimpleFunction irSimpleFunction3 = irSimpleFunction2;
                        IrSimpleFunction transform = irSimpleFunction3 != null ? irSimpleFunction3.transform(liveLiteralTransformer4, (Object) null) : null;
                        if (transform instanceof IrSimpleFunction) {
                            return transform;
                        }
                        return null;
                    }
                });
                irProperty3.setSetter((IrSimpleFunction) enter2);
                return irProperty;
            }
        });
    }

    public static /* synthetic */ IrSimpleFunction addSetter$default(LiveLiteralTransformer liveLiteralTransformer, IrProperty irProperty, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSetter");
        }
        if ((i & 1) != 0) {
            function1 = new Function1<IrFunctionBuilder, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.LiveLiteralTransformer$addSetter$1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(IrFunctionBuilder irFunctionBuilder) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IrFunctionBuilder irFunctionBuilder) {
                    invoke2(irFunctionBuilder);
                    return Unit.INSTANCE;
                }
            };
        }
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        Name name = irProperty.getName();
        irFunctionBuilder.setName(Name.special("<set-" + name + ">"));
        function1.invoke(irFunctionBuilder);
        IrSimpleFunction buildFunction = liveLiteralTransformer.buildFunction(liveLiteralTransformer.getContext().getIrFactory(), irFunctionBuilder);
        irProperty.setSetter(buildFunction);
        buildFunction.setParent(irProperty.getParent());
        return buildFunction;
    }

    public final IrSimpleFunction addSetter(IrProperty irProperty, Function1<? super IrFunctionBuilder, Unit> function1) {
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        Name name = irProperty.getName();
        irFunctionBuilder.setName(Name.special("<set-" + name + ">"));
        function1.invoke(irFunctionBuilder);
        IrSimpleFunction buildFunction = buildFunction(getContext().getIrFactory(), irFunctionBuilder);
        irProperty.setSetter(buildFunction);
        buildFunction.setParent(irProperty.getParent());
        return buildFunction;
    }

    public final IrSimpleFunction buildFunction(IrFactory irFactory, IrFunctionBuilder irFunctionBuilder) {
        return irFactory.createFunction(irFunctionBuilder.getStartOffset(), irFunctionBuilder.getEndOffset(), irFunctionBuilder.getOrigin(), new IrSimpleFunctionSymbolImpl((FunctionDescriptor) null, 1, (DefaultConstructorMarker) null), irFunctionBuilder.getName(), irFunctionBuilder.getVisibility(), irFunctionBuilder.getModality(), irFunctionBuilder.getReturnType(), irFunctionBuilder.isInline(), irFunctionBuilder.isExternal(), irFunctionBuilder.isTailrec(), irFunctionBuilder.isSuspend(), irFunctionBuilder.isOperator(), irFunctionBuilder.isInfix(), irFunctionBuilder.isExpect(), irFunctionBuilder.isFakeOverride(), irFunctionBuilder.getContainerSource());
    }
}
