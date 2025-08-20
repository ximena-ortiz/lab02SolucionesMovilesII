package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeCallableIds;
import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.AbstractDecoysLowering;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.CreateDecoysTransformer;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyTransformBaseKt;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.serialization.signature.IdSignatureSerializer;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.Modality;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrFactory;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.impl.IrFunctionImpl;
import org.jetbrains.kotlin.ir.declarations.impl.IrVariableImpl;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrFunctionExpression;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.impl.IrBlockBodyImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrFunctionExpressionImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrFunctionReferenceImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrReturnTargetSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.impl.IrSimpleFunctionSymbolImpl;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.util.PatchDeclarationParentsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.name.CallableId;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.name.SpecialNames;
import org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedContainerSource;
/* compiled from: WrapJsComposableLambdaLowering.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0010\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0014H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006-"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/WrapJsComposableLambdaLowering;", "Landroidx/compose/compiler/plugins/kotlin/lower/decoys/AbstractDecoysLowering;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "signatureBuilder", "Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;", "decoysEnabled", "", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;Z)V", "rememberFunSymbol", "Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "getRememberFunSymbol", "()Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "rememberFunSymbol$delegate", "Lkotlin/Lazy;", "callRun", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "returnType", "Lorg/jetbrains/kotlin/ir/types/IrType;", "runBlock", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrFunctionExpressionImpl;", "createLambda0", "functionSymbol", "statements", "", "Lorg/jetbrains/kotlin/ir/IrStatement;", "functionReferenceForComposableLambda", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrFunctionReferenceImpl;", "lambda", "Lorg/jetbrains/kotlin/ir/expressions/IrFunctionExpression;", "dispatchReceiver", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "lower", "", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "transformComposableLambdaCall", "originalCall", "transformComposableLambdaInstanceCall", "visitCall", "expression", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WrapJsComposableLambdaLowering extends AbstractDecoysLowering {
    private final boolean decoysEnabled;
    private final Lazy rememberFunSymbol$delegate;

    public WrapJsComposableLambdaLowering(final IrPluginContext irPluginContext, final DeepCopySymbolRemapper deepCopySymbolRemapper, final ModuleMetrics moduleMetrics, final IdSignatureSerializer idSignatureSerializer, boolean z) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics, idSignatureSerializer);
        this.decoysEnabled = z;
        this.rememberFunSymbol$delegate = LazyKt.lazy(new Function0<IrSimpleFunctionSymbol>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.WrapJsComposableLambdaLowering$rememberFunSymbol$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrSimpleFunctionSymbol invoke() {
                boolean z2;
                boolean z3;
                boolean z4;
                IrSimpleFunction irSimpleFunction;
                IrPluginContext irPluginContext2 = irPluginContext;
                DeepCopySymbolRemapper deepCopySymbolRemapper2 = deepCopySymbolRemapper;
                z2 = this.decoysEnabled;
                ComposerParamTransformer composerParamTransformer = new ComposerParamTransformer(irPluginContext2, deepCopySymbolRemapper2, z2, moduleMetrics);
                DeepCopySymbolRemapper deepCopySymbolRemapper3 = deepCopySymbolRemapper;
                List<IrSimpleFunctionSymbol> topLevelFunctions = this.getTopLevelFunctions(ComposeCallableIds.INSTANCE.getRemember());
                ArrayList<IrSimpleFunction> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(topLevelFunctions, 10));
                for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : topLevelFunctions) {
                    arrayList.add(irSimpleFunctionSymbol.getOwner());
                }
                for (IrSimpleFunction irSimpleFunction2 : arrayList) {
                    if (irSimpleFunction2.getValueParameters().size() != 2 || AdditionalIrUtilsKt.isVararg((IrValueParameter) CollectionsKt.first((List<? extends Object>) irSimpleFunction2.getValueParameters()))) {
                        z3 = false;
                        continue;
                    } else {
                        z3 = true;
                        continue;
                    }
                    if (z3) {
                        IrSimpleFunction owner = deepCopySymbolRemapper3.getReferencedSimpleFunction(irSimpleFunction2.getSymbol()).getOwner();
                        WrapJsComposableLambdaLowering wrapJsComposableLambdaLowering = this;
                        IrPluginContext irPluginContext3 = irPluginContext;
                        DeepCopySymbolRemapper deepCopySymbolRemapper4 = deepCopySymbolRemapper;
                        IdSignatureSerializer idSignatureSerializer2 = idSignatureSerializer;
                        ModuleMetrics moduleMetrics2 = moduleMetrics;
                        IrSimpleFunction irSimpleFunction3 = owner;
                        z4 = wrapJsComposableLambdaLowering.decoysEnabled;
                        if (!z4) {
                            IrStatement visitSimpleFunction = composerParamTransformer.visitSimpleFunction(irSimpleFunction3);
                            Intrinsics.checkNotNull(visitSimpleFunction, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                            irSimpleFunction = (IrSimpleFunction) visitSimpleFunction;
                        } else if (!DecoyTransformBaseKt.isDecoy((IrDeclaration) irSimpleFunction3)) {
                            CreateDecoysTransformer createDecoysTransformer = new CreateDecoysTransformer(irPluginContext3, deepCopySymbolRemapper4, idSignatureSerializer2, moduleMetrics2);
                            Intrinsics.checkNotNull(createDecoysTransformer.visitSimpleFunction(irSimpleFunction3), "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                            createDecoysTransformer.updateParents();
                            IrFunction owner2 = wrapJsComposableLambdaLowering.getComposableForDecoy((IrFunction) irSimpleFunction3).getOwner();
                            Intrinsics.checkNotNull(owner2, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                            IrStatement visitSimpleFunction2 = composerParamTransformer.visitSimpleFunction((IrSimpleFunction) owner2);
                            Intrinsics.checkNotNull(visitSimpleFunction2, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                            irSimpleFunction = (IrSimpleFunction) visitSimpleFunction2;
                        } else {
                            IrSimpleFunction owner3 = wrapJsComposableLambdaLowering.getComposableForDecoy((IrFunction) irSimpleFunction3).getOwner();
                            Intrinsics.checkNotNull(owner3, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrSimpleFunction");
                            irSimpleFunction = owner3;
                        }
                        return irSimpleFunction.getSymbol();
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        });
    }

    private final IrSimpleFunctionSymbol getRememberFunSymbol() {
        return (IrSimpleFunctionSymbol) this.rememberFunSymbol$delegate.getValue();
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        IrElement irElement = (IrElement) irModuleFragment;
        IrElementTransformerVoidKt.transformChildrenVoid(irElement, this);
        PatchDeclarationParentsKt.patchDeclarationParents$default(irElement, (IrDeclarationParent) null, 1, (Object) null);
    }

    public IrExpression visitCall(IrCall irCall) {
        IrExpression visitCall = super.visitCall(irCall);
        Intrinsics.checkNotNull(visitCall, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrCall");
        IrExpression irExpression = (IrCall) visitCall;
        FqName fqNameForIrSerialization = AdditionalIrUtilsKt.getFqNameForIrSerialization(irCall.getSymbol().getOwner());
        if (Intrinsics.areEqual(fqNameForIrSerialization, ComposeCallableIds.INSTANCE.getComposableLambda().asSingleFqName())) {
            return transformComposableLambdaCall(irExpression);
        }
        if (Intrinsics.areEqual(fqNameForIrSerialization, ComposeCallableIds.INSTANCE.getComposableLambdaInstance().asSingleFqName())) {
            return transformComposableLambdaInstanceCall(irExpression);
        }
        return irExpression;
    }

    private final IrFunctionReferenceImpl functionReferenceForComposableLambda(IrFunctionExpression irFunctionExpression, IrExpression irExpression) {
        int size = irFunctionExpression.getFunction().getValueParameters().size() + (irFunctionExpression.getFunction().getExtensionReceiverParameter() != null ? 1 : 0);
        Object obj = null;
        boolean z = false;
        for (Object obj2 : IrUtilsKt.getFunctions(getSymbolRemapper().getReferencedClass(getTopLevelClass(ComposeClassIds.INSTANCE.getComposableLambda())))) {
            IrSimpleFunctionSymbol irSimpleFunctionSymbol = (IrSimpleFunctionSymbol) obj2;
            if (Intrinsics.areEqual(irSimpleFunctionSymbol.getOwner().getName().asString(), "invoke") && size == irSimpleFunctionSymbol.getOwner().getValueParameters().size()) {
                if (z) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z = true;
                obj = obj2;
            }
        }
        if (z) {
            IrFunctionSymbol irFunctionSymbol = (IrSimpleFunctionSymbol) obj;
            IrFunctionReferenceImpl irFunctionReferenceImpl = new IrFunctionReferenceImpl(-1, -1, irFunctionExpression.getType(), irFunctionSymbol, irFunctionSymbol.getOwner().getTypeParameters().size(), irFunctionSymbol.getOwner().getValueParameters().size(), (IrFunctionSymbol) null, (IrStatementOrigin) null, 192, (DefaultConstructorMarker) null);
            irFunctionReferenceImpl.setDispatchReceiver(irExpression);
            return irFunctionReferenceImpl;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    private final IrExpression transformComposableLambdaCall(IrCall irCall) {
        IrExpression valueArgument = irCall.getValueArgument(0);
        IrExpression valueArgument2 = irCall.getValueArgument(irCall.getValueArgumentsCount() - 1);
        Intrinsics.checkNotNull(valueArgument2, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrFunctionExpression");
        IrFunctionExpression irFunctionExpression = (IrFunctionExpression) valueArgument2;
        WrapJsComposableLambdaLowering wrapJsComposableLambdaLowering = this;
        IrVariableImpl irTemporary$default = AbstractComposeLowering.irTemporary$default(wrapJsComposableLambdaLowering, (IrExpression) irCall, "dispatchReceiver", null, false, null, 28, null);
        IrValueDeclaration irValueDeclaration = (IrValueDeclaration) irTemporary$default;
        IrExpression functionReferenceForComposableLambda = functionReferenceForComposableLambda(irFunctionExpression, irGet(irValueDeclaration));
        IrReturnTargetSymbol irSimpleFunctionSymbolImpl = new IrSimpleFunctionSymbolImpl((FunctionDescriptor) null, 1, (DefaultConstructorMarker) null);
        IrExpression createLambda0 = createLambda0(irFunctionExpression.getType(), (IrSimpleFunctionSymbol) irSimpleFunctionSymbolImpl, CollectionsKt.listOf(AbstractComposeLowering.irReturn$default(wrapJsComposableLambdaLowering, irSimpleFunctionSymbolImpl, functionReferenceForComposableLambda, null, 4, null)));
        IrExpression irCallImpl = new IrCallImpl(-2, -2, irFunctionExpression.getType(), getRememberFunSymbol(), 1, 4, (IrStatementOrigin) null, (IrClassSymbol) null, 192, (DefaultConstructorMarker) null);
        irCallImpl.putTypeArgument(0, irFunctionExpression.getType());
        irCallImpl.putValueArgument(0, irGet(irValueDeclaration));
        irCallImpl.putValueArgument(1, createLambda0);
        irCallImpl.putValueArgument(2, valueArgument);
        irCallImpl.putValueArgument(3, irConst(0));
        IrReturnTargetSymbol irSimpleFunctionSymbolImpl2 = new IrSimpleFunctionSymbolImpl((FunctionDescriptor) null, 1, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(irTemporary$default);
        arrayList.add(AbstractComposeLowering.irReturn$default(wrapJsComposableLambdaLowering, irSimpleFunctionSymbolImpl2, irCallImpl, null, 4, null));
        Unit unit = Unit.INSTANCE;
        return callRun(irFunctionExpression.getType(), createLambda0(irFunctionExpression.getType(), (IrSimpleFunctionSymbol) irSimpleFunctionSymbolImpl2, arrayList));
    }

    private final IrExpression transformComposableLambdaInstanceCall(IrCall irCall) {
        IrExpression valueArgument = irCall.getValueArgument(irCall.getValueArgumentsCount() - 1);
        Intrinsics.checkNotNull(valueArgument, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrFunctionExpression");
        return functionReferenceForComposableLambda((IrFunctionExpression) valueArgument, (IrExpression) irCall);
    }

    private final IrCall callRun(IrType irType, IrFunctionExpressionImpl irFunctionExpressionImpl) {
        IrCall irCallImpl = new IrCallImpl(-2, -2, irType, getTopLevelFunction(new CallableId(new FqName("kotlin"), Name.identifier("run"))), 1, 1, (IrStatementOrigin) null, (IrClassSymbol) null, 192, (DefaultConstructorMarker) null);
        irCallImpl.putTypeArgument(0, irType);
        irCallImpl.putValueArgument(0, (IrExpression) irFunctionExpressionImpl);
        return irCallImpl;
    }

    static /* synthetic */ IrFunctionExpressionImpl createLambda0$default(WrapJsComposableLambdaLowering wrapJsComposableLambdaLowering, IrType irType, IrSimpleFunctionSymbol irSimpleFunctionSymbol, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            irSimpleFunctionSymbol = (IrSimpleFunctionSymbol) new IrSimpleFunctionSymbolImpl((FunctionDescriptor) null, 1, (DefaultConstructorMarker) null);
        }
        return wrapJsComposableLambdaLowering.createLambda0(irType, irSimpleFunctionSymbol, list);
    }

    private final IrFunctionExpressionImpl createLambda0(IrType irType, IrSimpleFunctionSymbol irSimpleFunctionSymbol, List<? extends IrStatement> list) {
        IrType typeWith = IrTypesKt.typeWith(getContext().getIrBuiltIns().functionN(0), new IrType[]{irType});
        IrStatementOrigin irStatementOrigin = IrStatementOrigin.LAMBDA.INSTANCE;
        IrSimpleFunction irFunctionImpl = new IrFunctionImpl(-2, -2, IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA.INSTANCE, irSimpleFunctionSymbol, SpecialNames.ANONYMOUS, DescriptorVisibilities.LOCAL, Modality.FINAL, irType, true, false, false, false, false, false, false, false, (DeserializedContainerSource) null, (IrFactory) null, 229376, (DefaultConstructorMarker) null);
        irFunctionImpl.setBody(new IrBlockBodyImpl(-2, -2, list));
        return new IrFunctionExpressionImpl(-2, -2, typeWith, irFunctionImpl, irStatementOrigin);
    }
}
