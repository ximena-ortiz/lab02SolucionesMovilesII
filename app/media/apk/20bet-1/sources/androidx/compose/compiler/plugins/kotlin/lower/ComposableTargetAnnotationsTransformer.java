package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.compose.compiler.plugins.kotlin.KtxNameConventions;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.WeakBindingTraceKt;
import androidx.compose.compiler.plugins.kotlin.analysis.ComposeWritableSlices;
import androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer;
import androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter;
import androidx.compose.compiler.plugins.kotlin.inference.Item;
import androidx.compose.compiler.plugins.kotlin.inference.LazyScheme;
import androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage;
import androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter;
import androidx.compose.compiler.plugins.kotlin.inference.NodeKind;
import androidx.compose.compiler.plugins.kotlin.inference.Open;
import androidx.compose.compiler.plugins.kotlin.inference.Scheme;
import androidx.compose.compiler.plugins.kotlin.inference.SchemeKt;
import androidx.compose.compiler.plugins.kotlin.inference.Token;
import androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrLocalDelegatedProperty;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody;
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression;
import org.jetbrains.kotlin.ir.expressions.IrGetField;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrReturn;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSymbol;
import org.jetbrains.kotlin.ir.symbols.IrValueParameterSymbol;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.IrTypeProjection;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DumpIrTreeKt;
import org.jetbrains.kotlin.ir.util.IrTypeUtilsKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
/* compiled from: ComposableTargetAnnotationsTransformer.kt */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\nH\u0002J\u001c\u00109\u001a\b\u0012\u0004\u0012\u000203022\f\u0010:\u001a\b\u0012\u0004\u0012\u00020302H\u0002J\u000e\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0010J\u000e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020$J\u0012\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020DH\u0002J\u0012\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0016J\u0014\u0010L\u001a\u0004\u0018\u00010\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010N\u001a\b\u0012\u0004\u0012\u000203022\f\u0010:\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00100\u001a\u000201J\"\u0010N\u001a\b\u0012\u0004\u0012\u000203022\f\u0010:\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010,\u001a\u00020-J\u0010\u0010O\u001a\u00020P2\u0006\u0010M\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\u000eH\u0016J\u0010\u0010T\u001a\u00020U2\u0006\u0010S\u001a\u00020\u0010H\u0016J\u0010\u0010V\u001a\u00020U2\u0006\u0010S\u001a\u00020WH\u0016J\u0010\u0010X\u001a\u00020U2\u0006\u0010S\u001a\u00020YH\u0016J\u000e\u0010Z\u001a\u0004\u0018\u00010[*\u00020\u0017H\u0002J\f\u0010\\\u001a\u00020\"*\u00020QH\u0002J\f\u0010]\u001a\u00020\"*\u00020\u0010H\u0002J\n\u0010^\u001a\u00020\"*\u00020\u0010J\u0011\u0010_\u001a\u00020\"*\u00020QH\u0000¢\u0006\u0002\b`J\f\u0010a\u001a\u00020\"*\u00020[H\u0002J\u0011\u0010b\u001a\u00020[*\u00020QH\u0000¢\u0006\u0002\bcJ\u000e\u0010d\u001a\u0004\u0018\u000103*\u000201H\u0002J\u0012\u0010e\u001a\b\u0012\u0004\u0012\u00020302*\u000201H\u0002J\u0012\u0010e\u001a\b\u0012\u0004\u0012\u00020302*\u00020-H\u0002J\u0012\u0010f\u001a\u00020-*\u00020$2\u0006\u0010g\u001a\u000201J\u0011\u0010h\u001a\u00020[*\u00020\u0017H\u0000¢\u0006\u0002\biR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001b0\u001a0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020 0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010!\u001a\u00020\"*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010#R\u0018\u0010!\u001a\u00020\"*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010%R\u001a\u0010&\u001a\u00020\"*\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0018\u0010&\u001a\u00020\"*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010%R\u001a\u0010(\u001a\u00020\"*\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010'R\u0018\u0010)\u001a\u00020\"*\u00020$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010%R\u0018\u0010+\u001a\u00020\"*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0017\u0010,\u001a\u0004\u0018\u00010-*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001b\u00100\u001a\u000201*\b\u0012\u0004\u0012\u000203028F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006j"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableTargetAnnotationsTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableSymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Landroidx/compose/compiler/plugins/kotlin/lower/ComposableSymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "ComposableInferredTargetClass", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "ComposableOpenTargetClass", "ComposableTargetClass", "currentFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "currentOwner", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "infer", "Landroidx/compose/compiler/plugins/kotlin/inference/ApplierInferencer;", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceFunction;", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceNode;", "ownerMap", "", "Lorg/jetbrains/kotlin/ir/IrElement;", "parameterOwners", "Lorg/jetbrains/kotlin/ir/symbols/IrSymbol;", "Lkotlin/Pair;", "", "transformer", "getTransformer", "()Landroidx/compose/compiler/plugins/kotlin/lower/ComposableTargetAnnotationsTransformer;", "variableDeclarations", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceVariable;", "isComposable", "", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)Z", "Lorg/jetbrains/kotlin/ir/types/IrType;", "(Lorg/jetbrains/kotlin/ir/types/IrType;)Z", "isComposableLambda", "(Lorg/jetbrains/kotlin/ir/IrElement;)Z", "isComposableParameter", "isOrHasComposableLambda", "isOrHasComposableLambda$compiler_hosted", "isSamComposable", "scheme", "Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "getScheme", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", TypedValues.AttributesType.S_TARGET, "Landroidx/compose/compiler/plugins/kotlin/inference/Item;", "", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "getTarget", "(Ljava/util/List;)Landroidx/compose/compiler/plugins/kotlin/inference/Item;", "annotation", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrConstructorCallImpl;", "classSymbol", "filteredAnnotations", "annotations", "inferenceFunctionOf", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceFunctionDeclaration;", SentryStackFrame.JsonKeys.FUNCTION, "inferenceFunctionTypeOf", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceFunctionType;", "type", "inferenceParameterOrNull", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceResolvedParameter;", "getValue", "Lorg/jetbrains/kotlin/ir/expressions/IrGetValue;", "lineInfoOf", "", "element", "lower", "", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "resolveExpressionOrNull", "expression", "updatedAnnotations", "visitCall", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "visitFile", "declaration", "visitFunction", "Lorg/jetbrains/kotlin/ir/IrStatement;", "visitLocalDelegatedProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrLocalDelegatedProperty;", "visitVariable", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "findTransformedLambda", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionExpression;", "hasComposableArguments", "hasComposableParameter", "hasSchemeSpecified", "hasTransformedLambda", "hasTransformedLambda$compiler_hosted", "isTransformedLambda", "singletonFunctionExpression", "singletonFunctionExpression$compiler_hosted", "toAnnotation", "toAnnotations", "toScheme", "defaultTarget", "transformedLambda", "transformedLambda$compiler_hosted", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposableTargetAnnotationsTransformer extends AbstractComposeLowering {
    private final IrClassSymbol ComposableInferredTargetClass;
    private final IrClassSymbol ComposableOpenTargetClass;
    private final IrClassSymbol ComposableTargetClass;
    private IrFile currentFile;
    private IrFunction currentOwner;
    private final ApplierInferencer<InferenceFunction, InferenceNode> infer;
    private final Map<IrElement, IrFunction> ownerMap;
    private final Map<IrSymbol, Pair<IrFunction, Integer>> parameterOwners;
    private final Map<IrSymbol, InferenceVariable> variableDeclarations;

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposableTargetAnnotationsTransformer getTransformer() {
        return this;
    }

    public ComposableTargetAnnotationsTransformer(IrPluginContext irPluginContext, ComposableSymbolRemapper composableSymbolRemapper, final ModuleMetrics moduleMetrics) {
        super(irPluginContext, composableSymbolRemapper, moduleMetrics);
        this.ComposableTargetClass = composableSymbolRemapper.getReferencedClassOrNull(getTopLevelClassOrNull(ComposeClassIds.INSTANCE.getComposableTarget()));
        this.ComposableOpenTargetClass = composableSymbolRemapper.getReferencedClassOrNull(getTopLevelClassOrNull(ComposeClassIds.INSTANCE.getComposableOpenTarget()));
        this.ComposableInferredTargetClass = composableSymbolRemapper.getReferencedClassOrNull(getTopLevelClassOrNull(ComposeClassIds.INSTANCE.getComposableInferredTarget()));
        this.ownerMap = new LinkedHashMap();
        this.parameterOwners = new LinkedHashMap();
        this.variableDeclarations = new LinkedHashMap();
        this.infer = new ApplierInferencer<>(new TypeAdapter<InferenceFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer$infer$1
            private final Map<InferenceFunction, Scheme> current = new LinkedHashMap();

            public final Map<InferenceFunction, Scheme> getCurrent() {
                return this.current;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
            public Scheme declaredSchemaOf(InferenceFunction inferenceFunction) {
                Scheme declaredScheme$default = InferenceFunction.toDeclaredScheme$default(inferenceFunction, null, 1, null);
                inferenceFunction.recordScheme(declaredScheme$default);
                return declaredScheme$default;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
            public Scheme currentInferredSchemeOf(InferenceFunction inferenceFunction) {
                if (inferenceFunction.getSchemeIsUpdatable()) {
                    Scheme scheme = this.current.get(inferenceFunction);
                    return scheme == null ? declaredSchemaOf(inferenceFunction) : scheme;
                }
                return null;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
            public void updatedInferredScheme(InferenceFunction inferenceFunction, Scheme scheme) {
                inferenceFunction.recordScheme(scheme);
                inferenceFunction.updateScheme(scheme);
                this.current.put(inferenceFunction, scheme);
            }
        }, new NodeAdapter<InferenceFunction, InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer$infer$2
            @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
            public InferenceNode containerOf(InferenceNode inferenceNode) {
                Map map;
                ComposableTargetAnnotationsTransformer transformer;
                map = ComposableTargetAnnotationsTransformer.this.ownerMap;
                IrElement irElement = (IrFunction) map.get(inferenceNode.getElement());
                if (irElement != null) {
                    transformer = ComposableTargetAnnotationsTransformer.this.getTransformer();
                    InferenceNode inferenceNodeOf = ComposableTargetAnnotationsTransformerKt.inferenceNodeOf(irElement, transformer);
                    if (inferenceNodeOf != null) {
                        return inferenceNodeOf;
                    }
                }
                InferenceResolvedParameter inferenceResolvedParameter = inferenceNode instanceof InferenceResolvedParameter ? (InferenceResolvedParameter) inferenceNode : null;
                return inferenceResolvedParameter != null ? inferenceResolvedParameter.getReferenceContainer() : inferenceNode;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
            public NodeKind kindOf(InferenceNode inferenceNode) {
                return inferenceNode.getKind();
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
            public int schemeParameterIndexOf(InferenceNode inferenceNode, InferenceNode inferenceNode2) {
                return inferenceNode.parameterIndex(inferenceNode2);
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
            public InferenceFunction typeOf(InferenceNode inferenceNode) {
                return inferenceNode.getFunction();
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
            public InferenceNode referencedContainerOf(InferenceNode inferenceNode) {
                return inferenceNode.getReferenceContainer();
            }
        }, new LazySchemeStorage<InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer$infer$3
            private final Map<InferenceNode, LazyScheme> map = new LinkedHashMap();

            public final Map<InferenceNode, LazyScheme> getMap() {
                return this.map;
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage
            public LazyScheme getLazyScheme(InferenceNode inferenceNode) {
                return this.map.get(inferenceNode);
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage
            public void storeLazyScheme(InferenceNode inferenceNode, LazyScheme lazyScheme) {
                this.map.put(inferenceNode, lazyScheme);
            }
        }, new ErrorReporter<InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer$infer$4
            @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
            public void reportCallError(InferenceNode inferenceNode, String str, String str2) {
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
            public void reportParameterError(InferenceNode inferenceNode, int i, String str, String str2) {
            }

            @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
            public void log(InferenceNode inferenceNode, String str) {
                String lineInfoOf;
                IrElement element = inferenceNode != null ? inferenceNode.getElement() : null;
                if (ModuleMetrics.this.isEmpty()) {
                    return;
                }
                ModuleMetrics moduleMetrics2 = ModuleMetrics.this;
                lineInfoOf = this.lineInfoOf(element);
                moduleMetrics2.log("applier inference" + lineInfoOf + ": " + str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String lineInfoOf(IrElement irElement) {
        IrFile irFile = this.currentFile;
        if (irElement == null || irFile == null) {
            return "";
        }
        String name = IrDeclarationsKt.getName(irFile);
        return " " + name + ":" + (irFile.getFileEntry().getLineNumber(irElement.getStartOffset()) + 1) + ":" + (irFile.getFileEntry().getColumnNumber(irElement.getStartOffset()) + 1);
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        if (this.ComposableTargetClass == null || this.ComposableInferredTargetClass == null || this.ComposableOpenTargetClass == null) {
            return;
        }
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, this);
    }

    public IrFile visitFile(IrFile irFile) {
        try {
            this.currentFile = irFile;
            IrFile visitFile = super.visitFile(irFile);
            this.currentFile = null;
            return visitFile;
        } catch (ProcessCanceledException e) {
            throw e;
        } catch (Exception e2) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e2);
        }
    }

    public IrStatement visitFunction(IrFunction irFunction) {
        if (hasSchemeSpecified(irFunction) || ((!isComposable(irFunction) && !hasComposableParameter(irFunction)) || ComposableTargetAnnotationsTransformerKt.access$hasOverlyWideParameters(irFunction) || ComposableTargetAnnotationsTransformerKt.access$hasOpenTypeParameters(irFunction))) {
            return super.visitFunction(irFunction);
        }
        IrFunction irFunction2 = this.currentOwner;
        this.currentOwner = irFunction;
        Ref.IntRef intRef = new Ref.IntRef();
        for (IrValueParameter irValueParameter : irFunction.getValueParameters()) {
            visitFunction$recordParameter(this, irFunction, intRef, irValueParameter);
        }
        IrValueParameter extensionReceiverParameter = irFunction.getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            visitFunction$recordParameter(this, irFunction, intRef, extensionReceiverParameter);
        }
        IrStatement visitFunction = super.visitFunction(irFunction);
        this.currentOwner = irFunction2;
        return visitFunction;
    }

    private static final void visitFunction$recordParameter(ComposableTargetAnnotationsTransformer composableTargetAnnotationsTransformer, IrFunction irFunction, Ref.IntRef intRef, IrValueParameter irValueParameter) {
        if (composableTargetAnnotationsTransformer.isOrHasComposableLambda$compiler_hosted(irValueParameter.getType())) {
            Map<IrSymbol, Pair<IrFunction, Integer>> map = composableTargetAnnotationsTransformer.parameterOwners;
            IrValueParameterSymbol symbol = irValueParameter.getSymbol();
            int i = intRef.element;
            intRef.element = i + 1;
            map.put(symbol, TuplesKt.to(irFunction, Integer.valueOf(i)));
        }
    }

    public IrStatement visitVariable(IrVariable irVariable) {
        if (isOrHasComposableLambda$compiler_hosted(irVariable.getType())) {
            IrFunction irFunction = this.currentOwner;
            if (irFunction != null) {
                this.ownerMap.put(irVariable, irFunction);
            }
            IrExpression initializer = irVariable.getInitializer();
            if (initializer != null) {
                InferenceElementExpression resolveExpressionOrNull = resolveExpressionOrNull((IrElement) initializer);
                if (resolveExpressionOrNull == null) {
                    resolveExpressionOrNull = new InferenceElementExpression(getTransformer(), initializer);
                }
                InferenceVariable inferenceVariable = new InferenceVariable(this, irVariable);
                this.variableDeclarations.put(irVariable.getSymbol(), inferenceVariable);
                this.infer.visitVariable(inferenceVariable, resolveExpressionOrNull);
            }
        }
        return super.visitVariable(irVariable);
    }

    public IrStatement visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty) {
        InferenceVariable inferenceVariable;
        IrStatement visitLocalDelegatedProperty = super.visitLocalDelegatedProperty(irLocalDelegatedProperty);
        if (!isOrHasComposableLambda$compiler_hosted(irLocalDelegatedProperty.getType()) || (inferenceVariable = this.variableDeclarations.get(irLocalDelegatedProperty.getDelegate().getSymbol())) == null) {
            return visitLocalDelegatedProperty;
        }
        this.variableDeclarations.put(irLocalDelegatedProperty.getGetter().getSymbol(), inferenceVariable);
        return visitLocalDelegatedProperty;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.jetbrains.kotlin.ir.expressions.IrExpression visitCall(org.jetbrains.kotlin.ir.expressions.IrCall r14) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.visitCall(org.jetbrains.kotlin.ir.expressions.IrCall):org.jetbrains.kotlin.ir.expressions.IrExpression");
    }

    private static final void visitCall$recordArgument(ComposableTargetAnnotationsTransformer composableTargetAnnotationsTransformer, List<IrExpression> list, IrExpression irExpression) {
        if (irExpression != null) {
            IrElement irElement = (IrElement) irExpression;
            if (composableTargetAnnotationsTransformer.isComposableLambda(irElement) || composableTargetAnnotationsTransformer.isComposableParameter(irElement) || composableTargetAnnotationsTransformer.isOrHasComposableLambda$compiler_hosted(irExpression.getType())) {
                list.add(irExpression);
            }
        }
    }

    private final InferenceResolvedParameter inferenceParameterOrNull(IrGetValue irGetValue) {
        Pair<IrFunction, Integer> pair = this.parameterOwners.get(irGetValue.getSymbol());
        if (pair != null) {
            return new InferenceResolvedParameter(irGetValue, inferenceFunctionOf(pair.getFirst()), ComposableTargetAnnotationsTransformerKt.inferenceNodeOf(pair.getFirst(), this), pair.getSecond().intValue());
        }
        return null;
    }

    private final InferenceNode resolveExpressionOrNull(IrElement irElement) {
        if (irElement instanceof IrGetValue) {
            IrGetValue irGetValue = (IrGetValue) irElement;
            InferenceResolvedParameter inferenceParameterOrNull = inferenceParameterOrNull(irGetValue);
            return inferenceParameterOrNull != null ? inferenceParameterOrNull : this.variableDeclarations.get(irGetValue.getSymbol());
        } else if (irElement instanceof IrCall) {
            return this.variableDeclarations.get(((IrCall) irElement).getSymbol());
        } else {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
        if (r4 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.compiler.plugins.kotlin.inference.Item getTarget(java.util.List<? extends org.jetbrains.kotlin.ir.expressions.IrConstructorCall> r7) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.getTarget(java.util.List):androidx.compose.compiler.plugins.kotlin.inference.Item");
    }

    public final Scheme getScheme(IrFunction irFunction) {
        Object obj;
        String str;
        Iterator it = irFunction.getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (ComposableTargetAnnotationsTransformerKt.access$isComposableInferredTarget((IrConstructorCall) obj)) {
                break;
            }
        }
        IrConstructorCall irConstructorCall = (IrConstructorCall) obj;
        if (irConstructorCall != null) {
            if (irConstructorCall.getValueArgumentsCount() >= 1) {
                IrConst valueArgument = irConstructorCall.getValueArgument(0);
                IrConst irConst = valueArgument instanceof IrConst ? valueArgument : null;
                Object value = irConst != null ? irConst.getValue() : null;
                if (!(value instanceof String)) {
                    value = null;
                }
                str = (String) value;
            } else {
                str = null;
            }
            if (str != null) {
                return SchemeKt.deserializeScheme(str);
            }
            return null;
        }
        return null;
    }

    public final boolean hasSchemeSpecified(IrFunction irFunction) {
        boolean z;
        List<IrConstructorCall> annotations = irFunction.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        for (IrConstructorCall irConstructorCall : annotations) {
            if (ComposableTargetAnnotationsTransformerKt.access$isComposableTarget(irConstructorCall) || ComposableTargetAnnotationsTransformerKt.access$isComposableOpenTarget(irConstructorCall) || ComposableTargetAnnotationsTransformerKt.access$isComposableInferredTarget(irConstructorCall) || ComposableTargetAnnotationsTransformerKt.access$isComposableTargetMarked(irConstructorCall)) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final Scheme toScheme(IrType irType, Item item) {
        List arguments = ((irType instanceof IrSimpleType) && IrTypeUtilsKt.isFunction(irType)) ? ((IrSimpleType) irType).getArguments() : CollectionsKt.emptyList();
        Item target = getTarget(irType.getAnnotations());
        Item item2 = target.isUnspecified$compiler_hosted() ? item : target;
        ArrayList arrayList = new ArrayList();
        for (IrTypeArgument irTypeArgument : ComposableTargetAnnotationsTransformerKt.access$takeUpTo(arguments, arguments.size() - 1)) {
            Scheme scheme$lambda$27$toScheme = toScheme$lambda$27$toScheme(this, item, irTypeArgument);
            if (scheme$lambda$27$toScheme != null) {
                arrayList.add(scheme$lambda$27$toScheme);
            }
        }
        ArrayList arrayList2 = arrayList;
        IrTypeArgument irTypeArgument2 = (IrTypeArgument) CollectionsKt.lastOrNull((List<? extends Object>) arguments);
        return new Scheme(item2, arrayList2, irTypeArgument2 != null ? toScheme$lambda$27$toScheme(this, item, irTypeArgument2) : null, false, 8, null);
    }

    private static final Scheme toScheme$lambda$27$toScheme(ComposableTargetAnnotationsTransformer composableTargetAnnotationsTransformer, Item item, IrTypeArgument irTypeArgument) {
        if (irTypeArgument instanceof IrTypeProjection) {
            IrTypeProjection irTypeProjection = (IrTypeProjection) irTypeArgument;
            if (composableTargetAnnotationsTransformer.isOrHasComposableLambda$compiler_hosted(irTypeProjection.getType())) {
                return composableTargetAnnotationsTransformer.toScheme(irTypeProjection.getType(), item);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        if (hasTransformedLambda$compiler_hosted(r4) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        if ((r4 != null ? findTransformedLambda((org.jetbrains.kotlin.ir.IrElement) r4) : null) != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isComposableLambda(org.jetbrains.kotlin.ir.IrElement r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrFunctionExpression
            if (r0 == 0) goto L11
            org.jetbrains.kotlin.ir.expressions.IrFunctionExpression r4 = (org.jetbrains.kotlin.ir.expressions.IrFunctionExpression) r4
            org.jetbrains.kotlin.ir.declarations.IrSimpleFunction r4 = r4.getFunction()
            org.jetbrains.kotlin.ir.declarations.IrFunction r4 = (org.jetbrains.kotlin.ir.declarations.IrFunction) r4
            boolean r4 = r3.isComposable(r4)
            goto L49
        L11:
            boolean r0 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrCall
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L27
            org.jetbrains.kotlin.ir.expressions.IrCall r4 = (org.jetbrains.kotlin.ir.expressions.IrCall) r4
            boolean r0 = r3.isComposableSingletonGetter(r4)
            if (r0 != 0) goto L25
            boolean r4 = r3.hasTransformedLambda$compiler_hosted(r4)
            if (r4 == 0) goto L48
        L25:
            r4 = r1
            goto L49
        L27:
            boolean r0 = r4 instanceof org.jetbrains.kotlin.ir.expressions.IrGetField
            if (r0 == 0) goto L48
            org.jetbrains.kotlin.ir.expressions.IrGetField r4 = (org.jetbrains.kotlin.ir.expressions.IrGetField) r4
            org.jetbrains.kotlin.ir.symbols.IrFieldSymbol r4 = r4.getSymbol()
            org.jetbrains.kotlin.ir.declarations.IrSymbolOwner r4 = r4.getOwner()
            org.jetbrains.kotlin.ir.declarations.IrField r4 = (org.jetbrains.kotlin.ir.declarations.IrField) r4
            org.jetbrains.kotlin.ir.expressions.IrExpressionBody r4 = r4.getInitializer()
            if (r4 == 0) goto L44
            org.jetbrains.kotlin.ir.IrElement r4 = (org.jetbrains.kotlin.ir.IrElement) r4
            org.jetbrains.kotlin.ir.expressions.IrFunctionExpression r4 = r3.findTransformedLambda(r4)
            goto L45
        L44:
            r4 = 0
        L45:
            if (r4 == 0) goto L48
            goto L25
        L48:
            r4 = r2
        L49:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.isComposableLambda(org.jetbrains.kotlin.ir.IrElement):boolean");
    }

    private final boolean isComposableParameter(IrElement irElement) {
        if (irElement instanceof IrGetValue) {
            IrGetValue irGetValue = (IrGetValue) irElement;
            return this.parameterOwners.get(irGetValue.getSymbol()) != null && isComposable(irGetValue.getType());
        }
        return false;
    }

    public final boolean hasTransformedLambda$compiler_hosted(IrCall irCall) {
        return Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(getContext()).get(ComposeWritableSlices.INSTANCE.getHAS_TRANSFORMED_LAMBDA(), (IrAttributeContainer) irCall), (Object) true);
    }

    private final IrFunctionExpression findTransformedLambda(IrElement irElement) {
        IrFunctionExpression findTransformedLambda;
        if (irElement instanceof IrCall) {
            for (IrExpression irExpression : ComposableTargetAnnotationsTransformerKt.access$getArguments((IrCall) irElement)) {
                if (irExpression != null) {
                    findTransformedLambda = findTransformedLambda((IrElement) irExpression);
                    continue;
                } else {
                    findTransformedLambda = null;
                    continue;
                }
                if (findTransformedLambda != null) {
                }
            }
            return null;
        } else if (irElement instanceof IrGetField) {
            IrExpressionBody initializer = ((IrGetField) irElement).getSymbol().getOwner().getInitializer();
            if (initializer != null) {
                return findTransformedLambda((IrElement) initializer);
            }
            return null;
        } else if (irElement instanceof IrBody) {
            for (IrStatement irStatement : IrUtilsKt.getStatements((IrBody) irElement)) {
                findTransformedLambda = findTransformedLambda((IrElement) irStatement);
                if (findTransformedLambda != null) {
                }
            }
            return null;
        } else if (irElement instanceof IrReturn) {
            return findTransformedLambda((IrElement) ((IrReturn) irElement).getValue());
        } else {
            if (irElement instanceof IrFunctionExpression) {
                IrFunctionExpression irFunctionExpression = (IrFunctionExpression) irElement;
                if (isTransformedLambda(irFunctionExpression)) {
                    return irFunctionExpression;
                }
                return null;
            }
            return null;
        }
        return findTransformedLambda;
    }

    private final boolean isTransformedLambda(IrFunctionExpression irFunctionExpression) {
        return Intrinsics.areEqual(WeakBindingTraceKt.getIrTrace(getContext()).get(ComposeWritableSlices.INSTANCE.getIS_TRANSFORMED_LAMBDA(), (IrAttributeContainer) irFunctionExpression), (Object) true);
    }

    public final IrFunctionExpression transformedLambda$compiler_hosted(IrElement irElement) {
        IrFunctionExpression findTransformedLambda = findTransformedLambda(irElement);
        if (findTransformedLambda != null) {
            return findTransformedLambda;
        }
        String dump$default = DumpIrTreeKt.dump$default(irElement, false, false, 3, (Object) null);
        throw new IllegalStateException(("Could not find the lambda for " + dump$default).toString());
    }

    public final IrFunctionExpression singletonFunctionExpression$compiler_hosted(IrCall irCall) {
        IrFunctionExpression findTransformedLambda;
        IrBody body = irCall.getSymbol().getOwner().getBody();
        if (body == null || (findTransformedLambda = findTransformedLambda((IrElement) body)) == null) {
            String dump$default = DumpIrTreeKt.dump$default((IrElement) irCall, false, false, 3, (Object) null);
            throw new IllegalStateException(("Could not find the singleton lambda for " + dump$default).toString());
        }
        return findTransformedLambda;
    }

    private final IrConstructorCall toAnnotation(Item item) {
        IrClassSymbol irClassSymbol = this.ComposableTargetClass;
        IrConstructorCallImpl irConstructorCallImpl = null;
        if (irClassSymbol == null || this.ComposableOpenTargetClass == null) {
            return null;
        }
        if (item instanceof Token) {
            irConstructorCallImpl = annotation(irClassSymbol);
            irConstructorCallImpl.putValueArgument(0, irConst(((Token) item).getValue()));
        } else if (!(item instanceof Open)) {
            throw new NoWhenBranchMatchedException();
        } else {
            Open open = (Open) item;
            if (open.getIndex() >= 0) {
                irConstructorCallImpl = annotation(this.ComposableOpenTargetClass);
                irConstructorCallImpl.putValueArgument(0, irConst(open.getIndex()));
            }
        }
        return (IrConstructorCall) irConstructorCallImpl;
    }

    private final List<IrConstructorCall> toAnnotations(Item item) {
        List<IrConstructorCall> listOf;
        IrConstructorCall annotation = toAnnotation(item);
        return (annotation == null || (listOf = CollectionsKt.listOf(annotation)) == null) ? CollectionsKt.emptyList() : listOf;
    }

    private final List<IrConstructorCall> toAnnotations(Scheme scheme) {
        IrClassSymbol irClassSymbol = this.ComposableInferredTargetClass;
        if (irClassSymbol != null) {
            IrConstructorCallImpl annotation = annotation(irClassSymbol);
            annotation.putValueArgument(0, irConst(scheme.serialize()));
            return CollectionsKt.listOf(annotation);
        }
        return CollectionsKt.emptyList();
    }

    private final IrConstructorCallImpl annotation(IrClassSymbol irClassSymbol) {
        return new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType((IrClassifierSymbol) irClassSymbol), (IrConstructorSymbol) SequencesKt.first(IrUtilsKt.getConstructors(irClassSymbol)), 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 256, (DefaultConstructorMarker) null);
    }

    private final List<IrConstructorCall> filteredAnnotations(List<? extends IrConstructorCall> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IrConstructorCall irConstructorCall = (IrConstructorCall) obj;
            if ((ComposableTargetAnnotationsTransformerKt.access$isComposableTarget(irConstructorCall) || ComposableTargetAnnotationsTransformerKt.access$isComposableOpenTarget(irConstructorCall) || ComposableTargetAnnotationsTransformerKt.access$isComposableInferredTarget(irConstructorCall)) ? false : true) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<IrConstructorCall> updatedAnnotations(List<? extends IrConstructorCall> list, Item item) {
        return CollectionsKt.plus((Collection) filteredAnnotations(list), (Iterable) toAnnotations(item));
    }

    public final List<IrConstructorCall> updatedAnnotations(List<? extends IrConstructorCall> list, Scheme scheme) {
        return CollectionsKt.plus((Collection) filteredAnnotations(list), (Iterable) toAnnotations(scheme));
    }

    public final InferenceFunctionDeclaration inferenceFunctionOf(IrFunction irFunction) {
        return new InferenceFunctionDeclaration(this, irFunction);
    }

    public final InferenceFunctionType inferenceFunctionTypeOf(IrType irType) {
        return new InferenceFunctionType(this, irType);
    }

    private final boolean isComposable(IrFunction irFunction) {
        boolean z;
        List<IrValueParameter> valueParameters = irFunction.getValueParameters();
        if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
            for (IrValueParameter irValueParameter : valueParameters) {
                if (Intrinsics.areEqual(irValueParameter.getName(), KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return z || AdditionalIrUtilsKt.hasAnnotation(irFunction.getAnnotations(), ComposeFqNames.INSTANCE.getComposable());
    }

    private final boolean isSamComposable(IrType irType) {
        IrSimpleFunction access$samOwnerOrNull = ComposableTargetAnnotationsTransformerKt.access$samOwnerOrNull(irType);
        return access$samOwnerOrNull != null && isComposable((IrFunction) access$samOwnerOrNull);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isComposableLambda(org.jetbrains.kotlin.ir.types.IrType r6) {
        /*
            r5 = this;
            org.jetbrains.kotlin.name.FqName r0 = org.jetbrains.kotlin.ir.types.IrTypesKt.getClassFqName(r6)
            androidx.compose.compiler.plugins.kotlin.ComposeFqNames r1 = androidx.compose.compiler.plugins.kotlin.ComposeFqNames.INSTANCE
            org.jetbrains.kotlin.name.FqName r1 = r1.getComposableLambdaType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 1
            if (r0 != 0) goto L66
            boolean r0 = r6 instanceof org.jetbrains.kotlin.ir.types.IrSimpleType
            r2 = 0
            if (r0 == 0) goto L19
            org.jetbrains.kotlin.ir.types.IrSimpleType r6 = (org.jetbrains.kotlin.ir.types.IrSimpleType) r6
            goto L1a
        L19:
            r6 = r2
        L1a:
            r0 = 0
            if (r6 == 0) goto L61
            java.util.List r6 = r6.getArguments()
            if (r6 == 0) goto L61
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r3 = r6 instanceof java.util.Collection
            if (r3 == 0) goto L34
            r3 = r6
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L34
        L32:
            r6 = r0
            goto L5d
        L34:
            java.util.Iterator r6 = r6.iterator()
        L38:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r6.next()
            org.jetbrains.kotlin.ir.types.IrTypeArgument r3 = (org.jetbrains.kotlin.ir.types.IrTypeArgument) r3
            org.jetbrains.kotlin.ir.types.IrType r3 = org.jetbrains.kotlin.ir.types.IrTypesKt.getTypeOrNull(r3)
            if (r3 == 0) goto L4f
            org.jetbrains.kotlin.name.FqName r3 = org.jetbrains.kotlin.ir.types.IrTypesKt.getClassFqName(r3)
            goto L50
        L4f:
            r3 = r2
        L50:
            androidx.compose.compiler.plugins.kotlin.ComposeFqNames r4 = androidx.compose.compiler.plugins.kotlin.ComposeFqNames.INSTANCE
            org.jetbrains.kotlin.name.FqName r4 = r4.getComposer()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L38
            r6 = r1
        L5d:
            if (r6 != r1) goto L61
            r6 = r1
            goto L62
        L61:
            r6 = r0
        L62:
            if (r6 == 0) goto L65
            goto L66
        L65:
            r1 = r0
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.isComposableLambda(org.jetbrains.kotlin.ir.types.IrType):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isOrHasComposableLambda$compiler_hosted(org.jetbrains.kotlin.ir.types.IrType r4) {
        /*
            r3 = this;
            boolean r0 = r3.isComposableLambda(r4)
            r1 = 1
            if (r0 != 0) goto L5a
            boolean r0 = r3.isSamComposable(r4)
            if (r0 != 0) goto L5a
            boolean r0 = r4 instanceof org.jetbrains.kotlin.ir.types.IrSimpleType
            if (r0 == 0) goto L14
            org.jetbrains.kotlin.ir.types.IrSimpleType r4 = (org.jetbrains.kotlin.ir.types.IrSimpleType) r4
            goto L15
        L14:
            r4 = 0
        L15:
            r0 = 0
            if (r4 == 0) goto L55
            java.util.List r4 = r4.getArguments()
            if (r4 == 0) goto L55
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r2 = r4 instanceof java.util.Collection
            if (r2 == 0) goto L2f
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2f
        L2d:
            r4 = r0
            goto L51
        L2f:
            java.util.Iterator r4 = r4.iterator()
        L33:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()
            org.jetbrains.kotlin.ir.types.IrTypeArgument r2 = (org.jetbrains.kotlin.ir.types.IrTypeArgument) r2
            org.jetbrains.kotlin.ir.types.IrType r2 = org.jetbrains.kotlin.ir.types.IrTypesKt.getTypeOrNull(r2)
            if (r2 == 0) goto L4d
            boolean r2 = r3.isOrHasComposableLambda$compiler_hosted(r2)
            if (r2 != r1) goto L4d
            r2 = r1
            goto L4e
        L4d:
            r2 = r0
        L4e:
            if (r2 == 0) goto L33
            r4 = r1
        L51:
            if (r4 != r1) goto L55
            r4 = r1
            goto L56
        L55:
            r4 = r0
        L56:
            if (r4 == 0) goto L59
            goto L5a
        L59:
            r1 = r0
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.isOrHasComposableLambda$compiler_hosted(org.jetbrains.kotlin.ir.types.IrType):boolean");
    }

    private final boolean isComposable(IrType irType) {
        return isComposableLambda(irType) || isSamComposable(irType);
    }

    private final boolean hasComposableParameter(IrFunction irFunction) {
        List<IrValueParameter> valueParameters = irFunction.getValueParameters();
        if ((valueParameters instanceof Collection) && valueParameters.isEmpty()) {
            return false;
        }
        for (IrValueParameter irValueParameter : valueParameters) {
            if (isComposable(irValueParameter.getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean hasComposableArguments(org.jetbrains.kotlin.ir.expressions.IrCall r5) {
        /*
            r4 = this;
            java.util.List r5 = androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformerKt.access$getArguments(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r0 = r5 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L15
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            goto L46
        L15:
            java.util.Iterator r5 = r5.iterator()
        L19:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r5.next()
            org.jetbrains.kotlin.ir.expressions.IrExpression r0 = (org.jetbrains.kotlin.ir.expressions.IrExpression) r0
            r2 = 1
            if (r0 == 0) goto L42
            org.jetbrains.kotlin.ir.types.IrType r0 = r0.getType()
            if (r0 == 0) goto L42
            boolean r3 = r4.isOrHasComposableLambda$compiler_hosted(r0)
            if (r3 != 0) goto L3d
            boolean r0 = r4.isSamComposable(r0)
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r1
            goto L3e
        L3d:
            r0 = r2
        L3e:
            if (r0 != r2) goto L42
            r0 = r2
            goto L43
        L42:
            r0 = r1
        L43:
            if (r0 == 0) goto L19
            r1 = r2
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposableTargetAnnotationsTransformer.hasComposableArguments(org.jetbrains.kotlin.ir.expressions.IrCall):boolean");
    }
}
