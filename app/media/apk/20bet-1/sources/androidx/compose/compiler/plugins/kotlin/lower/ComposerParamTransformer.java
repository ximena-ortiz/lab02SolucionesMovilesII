package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.KtxNameConventions;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyTransformBaseKt;
import androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyTransformBaseKt$copyWithNewTypeParams$1$typeParamRemapper$1;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.ir.IrInlineUtilsKt;
import org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.builders.declarations.IrValueParameterBuilder;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrLocalDelegatedProperty;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrTypeParametersContainer;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrExpressionBody;
import org.jetbrains.kotlin.ir.expressions.IrExpressionsKt;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrLocalDelegatedPropertyReference;
import org.jetbrains.kotlin.ir.expressions.IrMemberAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrReturn;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrCompositeImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrGetValueImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrLocalDelegatedPropertyReferenceImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrReturnImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.impl.IrSimpleFunctionSymbolImpl;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypePredicatesKt;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopyIrTreeWithSymbols;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.DeepCopyTypeRemapper;
import org.jetbrains.kotlin.ir.util.DescriptorsRemapper;
import org.jetbrains.kotlin.ir.util.InlineClassesKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.util.PatchDeclarationParentsKt;
import org.jetbrains.kotlin.ir.util.SymbolRemapper;
import org.jetbrains.kotlin.ir.util.SymbolRenamer;
import org.jetbrains.kotlin.ir.util.TypeRemapper;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformer;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoid;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.ir.visitors.IrElementVisitorVoid;
import org.jetbrains.kotlin.ir.visitors.IrVisitorsKt;
import org.jetbrains.kotlin.load.java.JvmAbi;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.name.StandardClassIds;
import org.jetbrains.kotlin.platform.JsPlatformKt;
import org.jetbrains.kotlin.platform.jvm.JvmPlatformKt;
import org.jetbrains.kotlin.resolve.DescriptorUtils;
import org.jetbrains.kotlin.util.OperatorNameConventions;
/* compiled from: ComposerParamTransformer.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000fH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0014H\u0016J\f\u0010-\u001a\u00020\u0014*\u00020\u0014H\u0002J\f\u0010.\u001a\u00020\u0014*\u00020\u0014H\u0002J \u0010/\u001a\u00020\u001a*\u00020\r2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000201H\u0002J\f\u00103\u001a\u00020\b*\u000204H\u0002J\u0014\u00105\u001a\u00020\b*\u00020\u00142\u0006\u00106\u001a\u000201H\u0002J\f\u00107\u001a\u00020\u0014*\u00020\u0014H\u0002J\f\u00108\u001a\u00020\b*\u00020\u0014H\u0002J\f\u00109\u001a\u00020\u0014*\u00020\u0014H\u0002J\u0012\u00109\u001a\u00020:*\u00020:2\u0006\u0010;\u001a\u00020\u001cR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposerParamTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "decoysEnabled", "", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;ZLandroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "composerType", "Lorg/jetbrains/kotlin/ir/types/IrType;", "currentModule", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "inlineLambdaInfo", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposeInlineLambdaLocator;", "transformedFunctionSet", "", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "transformedFunctions", "", "createComposableAnnotation", "Lorg/jetbrains/kotlin/ir/expressions/impl/IrConstructorCallImpl;", "defaultArgumentFor", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "param", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "defaultParameterType", "jvmNameAnnotation", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "name", "", "lower", "", "module", "visitLocalDelegatedProperty", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrLocalDelegatedProperty;", "visitLocalDelegatedPropertyReference", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrLocalDelegatedPropertyReference;", "visitSimpleFunction", "copy", "copyWithComposerParam", "defaultValue", "startOffset", "", "endOffset", "externallyTransformed", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "hasDefaultExpressionDefinedForValueParameter", FirebaseAnalytics.Param.INDEX, "lambdaInvokeWithComposerParam", "requiresDefaultParameter", "withComposerParamIfNeeded", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "composerParam", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposerParamTransformer extends AbstractComposeLowering implements ModuleLoweringPass {
    private final IrType composerType;
    private IrModuleFragment currentModule;
    private final boolean decoysEnabled;
    private ComposeInlineLambdaLocator inlineLambdaInfo;
    private final Set<IrSimpleFunction> transformedFunctionSet;
    private final Map<IrSimpleFunction, IrSimpleFunction> transformedFunctions;

    public ComposerParamTransformer(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, boolean z, ModuleMetrics moduleMetrics) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        this.decoysEnabled = z;
        this.inlineLambdaInfo = new ComposeInlineLambdaLocator(irPluginContext);
        this.transformedFunctions = new LinkedHashMap();
        this.transformedFunctionSet = new LinkedHashSet();
        this.composerType = replaceArgumentsWithStarProjections((IrType) IrUtilsKt.getDefaultType(getComposerIrClass()));
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        this.currentModule = irModuleFragment;
        IrElement irElement = (IrElement) irModuleFragment;
        this.inlineLambdaInfo.scan(irElement);
        IrElementTransformerVoidKt.transformChildrenVoid(irElement, this);
        IrVisitorsKt.acceptVoid(irElement, getSymbolRemapper());
        ComposerTypeRemapper composerTypeRemapper = new ComposerTypeRemapper(getContext(), getSymbolRemapper(), this.composerType);
        IrElementTransformer deepCopyIrTreeWithRemappedComposableTypes = new DeepCopyIrTreeWithRemappedComposableTypes(getContext(), getSymbolRemapper(), composerTypeRemapper, null, 8, null);
        composerTypeRemapper.setDeepCopy((IrElementTransformerVoid) deepCopyIrTreeWithRemappedComposableTypes);
        irModuleFragment.transformChildren(deepCopyIrTreeWithRemappedComposableTypes, (Object) null);
        PatchDeclarationParentsKt.patchDeclarationParents$default(irElement, (IrDeclarationParent) null, 1, (Object) null);
    }

    public IrStatement visitSimpleFunction(IrSimpleFunction irSimpleFunction) {
        return super.visitSimpleFunction(withComposerParamIfNeeded(irSimpleFunction));
    }

    public IrExpression visitLocalDelegatedPropertyReference(IrLocalDelegatedPropertyReference irLocalDelegatedPropertyReference) {
        return super.visitLocalDelegatedPropertyReference((IrLocalDelegatedPropertyReference) new IrLocalDelegatedPropertyReferenceImpl(irLocalDelegatedPropertyReference.getStartOffset(), irLocalDelegatedPropertyReference.getEndOffset(), irLocalDelegatedPropertyReference.getType(), irLocalDelegatedPropertyReference.getSymbol(), irLocalDelegatedPropertyReference.getDelegate(), withComposerParamIfNeeded((IrSimpleFunction) irLocalDelegatedPropertyReference.getGetter().getOwner()).getSymbol(), irLocalDelegatedPropertyReference.getSetter(), irLocalDelegatedPropertyReference.getOrigin()));
    }

    public IrStatement visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty) {
        if (isComposableDelegatedAccessor((IrFunction) irLocalDelegatedProperty.getGetter())) {
            IrSimpleFunction getter = irLocalDelegatedProperty.getGetter();
            getter.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCallImpl>) getter.getAnnotations(), createComposableAnnotation()));
        }
        IrSimpleFunction setter = irLocalDelegatedProperty.getSetter();
        boolean z = false;
        if (setter != null && isComposableDelegatedAccessor((IrFunction) setter)) {
            z = true;
        }
        if (z) {
            IrSimpleFunction setter2 = irLocalDelegatedProperty.getSetter();
            Intrinsics.checkNotNull(setter2);
            setter2.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCallImpl>) setter2.getAnnotations(), createComposableAnnotation()));
        }
        return super.visitLocalDelegatedProperty(irLocalDelegatedProperty);
    }

    private final IrConstructorCallImpl createComposableAnnotation() {
        IrType defaultType = IrUtilsKt.getDefaultType(getComposableIrClass());
        IrConstructor primaryConstructor = IrUtilsKt.getPrimaryConstructor(getComposableIrClass());
        Intrinsics.checkNotNull(primaryConstructor);
        return new IrConstructorCallImpl(-2, -2, defaultType, primaryConstructor.getSymbol(), 0, 0, 0, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
    }

    public final IrCall withComposerParamIfNeeded(IrCall irCall, IrValueParameter irValueParameter) {
        IrFunction withComposerParamIfNeeded;
        boolean z;
        if (isComposableDelegatedAccessor(irCall.getSymbol().getOwner())) {
            if (!hasComposableAnnotation((IrAnnotationContainer) irCall.getSymbol().getOwner())) {
                IrSimpleFunction owner = irCall.getSymbol().getOwner();
                owner.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCallImpl>) owner.getAnnotations(), createComposableAnnotation()));
            }
            withComposerParamIfNeeded = withComposerParamIfNeeded((IrSimpleFunction) irCall.getSymbol().getOwner());
        } else if (isComposableLambdaInvoke(irCall)) {
            withComposerParamIfNeeded = lambdaInvokeWithComposerParam((IrSimpleFunction) irCall.getSymbol().getOwner());
        } else if (!hasComposableAnnotation((IrAnnotationContainer) irCall.getSymbol().getOwner())) {
            return irCall;
        } else {
            withComposerParamIfNeeded = withComposerParamIfNeeded((IrSimpleFunction) irCall.getSymbol().getOwner());
        }
        IrCall irCallImpl = new IrCallImpl(irCall.getStartOffset(), irCall.getEndOffset(), irCall.getType(), withComposerParamIfNeeded.getSymbol(), irCall.getTypeArgumentsCount(), withComposerParamIfNeeded.getValueParameters().size(), irCall.getOrigin(), irCall.getSuperQualifierSymbol());
        IrDeclarationsKt.copyAttributes((IrAttributeContainer) irCallImpl, (IrAttributeContainer) irCall);
        IrExpressionsKt.copyTypeArgumentsFrom$default((IrMemberAccessExpression) irCallImpl, (IrMemberAccessExpression) irCall, 0, 2, (Object) null);
        irCallImpl.setDispatchReceiver(irCall.getDispatchReceiver());
        irCallImpl.setExtensionReceiver(irCall.getExtensionReceiver());
        ArrayList arrayList = new ArrayList();
        int valueArgumentsCount = irCall.getValueArgumentsCount();
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= valueArgumentsCount) {
                break;
            }
            IrExpression valueArgument = irCall.getValueArgument(i);
            IrValueParameter irValueParameter2 = (IrValueParameter) withComposerParamIfNeeded.getValueParameters().get(i);
            arrayList.add(Boolean.valueOf((valueArgument == null && hasDefaultExpressionDefinedForValueParameter(withComposerParamIfNeeded, i)) ? false : false));
            if (valueArgument != null) {
                irCallImpl.putValueArgument(i, valueArgument);
            } else if (!AdditionalIrUtilsKt.isVararg(irValueParameter2)) {
                irCallImpl.putValueArgument(i, defaultArgumentFor(irValueParameter2));
            }
            i++;
        }
        int valueArgumentsCount2 = irCall.getValueArgumentsCount();
        int valueArgumentsCount3 = irCall.getValueArgumentsCount();
        int i2 = valueArgumentsCount3 + 1;
        irCallImpl.putValueArgument(valueArgumentsCount3, new IrGetValueImpl(-1, -1, irValueParameter.getSymbol(), (IrStatementOrigin) null, 8, (DefaultConstructorMarker) null));
        int changedParamCount = ComposableFunctionBodyTransformerKt.changedParamCount(valueArgumentsCount2 - withComposerParamIfNeeded.getContextReceiverParametersCount(), ComposableFunctionBodyTransformerKt.getThisParamCount(withComposerParamIfNeeded));
        int i3 = 0;
        while (i3 < changedParamCount) {
            if (i2 >= withComposerParamIfNeeded.getValueParameters().size()) {
                throw new IllegalStateException(("1. expected value parameter count to be higher: " + IrSourcePrinterKt.dumpSrc$default((IrElement) irCall, false, 1, null)).toString());
            }
            irCallImpl.putValueArgument(i2, irConst(0));
            i3++;
            i2++;
        }
        int defaultParamCount = ComposableFunctionBodyTransformerKt.defaultParamCount(valueArgumentsCount2);
        for (int i4 = 0; i4 < defaultParamCount; i4++) {
            int i5 = i4 * 31;
            int min = Math.min(i5 + 31, valueArgumentsCount2);
            if (i2 < withComposerParamIfNeeded.getValueParameters().size()) {
                boolean[] sliceArray = ArraysKt.sliceArray(CollectionsKt.toBooleanArray(arrayList), RangesKt.until(i5, min));
                irCallImpl.putValueArgument(i2, irConst(bitMask(Arrays.copyOf(sliceArray, sliceArray.length))));
                i2++;
            } else {
                ArrayList<Boolean> arrayList2 = arrayList;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    for (Boolean bool : arrayList2) {
                        if (bool.booleanValue()) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    throw new IllegalStateException(("2. expected value parameter count to be higher: " + IrSourcePrinterKt.dumpSrc$default((IrElement) irCall, false, 1, null)).toString());
                }
            }
        }
        return irCallImpl;
    }

    private final IrExpression defaultArgumentFor(IrValueParameter irValueParameter) {
        if (irValueParameter.getVarargElementType() != null) {
            return null;
        }
        IrExpression defaultValue$default = defaultValue$default(this, irValueParameter.getType(), 0, 0, 3, null);
        return new IrCompositeImpl(defaultValue$default.getStartOffset(), defaultValue$default.getEndOffset(), defaultValue$default.getType(), IrStatementOrigin.DEFAULT_VALUE.INSTANCE, CollectionsKt.listOf(defaultValue$default));
    }

    static /* synthetic */ IrExpression defaultValue$default(ComposerParamTransformer composerParamTransformer, IrType irType, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return composerParamTransformer.defaultValue(irType, i, i2);
    }

    private final IrExpression defaultValue(IrType irType, int i, int i2) {
        IrClassSymbol classOrNull = IrTypesKt.getClassOrNull(irType);
        if (!(irType instanceof IrSimpleType) || IrTypePredicatesKt.isMarkedNullable((IrSimpleType) irType) || !JvmIrTypeUtilsKt.isInlineClassType(irType)) {
            if (IrTypePredicatesKt.isMarkedNullable(irType)) {
                return IrConstImpl.Companion.constNull(i, i2, getContext().getIrBuiltIns().getNothingNType());
            }
            return IrConstImpl.Companion.defaultValueForType(i, i2, irType);
        } else if (JvmPlatformKt.isJvm(getContext().getPlatform())) {
            IrType unboxInlineClass = unboxInlineClass(irType);
            return coerceInlineClasses((IrExpression) IrConstImpl.Companion.defaultValueForType(i, i2, unboxInlineClass), unboxInlineClass, irType);
        } else {
            Intrinsics.checkNotNull(classOrNull);
            IrSimpleType inlineClassUnderlyingType = InlineClassesKt.getInlineClassUnderlyingType(classOrNull.getOwner());
            IrExpression irConstructorCallImpl = new IrConstructorCallImpl(i, i2, irType, (IrConstructorSymbol) SequencesKt.first(IrUtilsKt.getConstructors(classOrNull)), 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 256, (DefaultConstructorMarker) null);
            irConstructorCallImpl.putValueArgument(0, defaultValue((IrType) inlineClassUnderlyingType, i, i2));
            return irConstructorCallImpl;
        }
    }

    private final IrSimpleFunction withComposerParamIfNeeded(IrSimpleFunction irSimpleFunction) {
        if (this.transformedFunctionSet.contains(irSimpleFunction) || DecoyTransformBaseKt.isDecoy((IrDeclaration) irSimpleFunction) || externallyTransformed((IrFunction) irSimpleFunction) || !hasComposableAnnotation((IrAnnotationContainer) irSimpleFunction) || irSimpleFunction.isExpect()) {
            return irSimpleFunction;
        }
        IrSimpleFunction irSimpleFunction2 = this.transformedFunctions.get(irSimpleFunction);
        return irSimpleFunction2 == null ? copyWithComposerParam(irSimpleFunction) : irSimpleFunction2;
    }

    private final IrSimpleFunction lambdaInvokeWithComposerParam(IrSimpleFunction irSimpleFunction) {
        int size = irSimpleFunction.getValueParameters().size();
        for (IrSimpleFunction irSimpleFunction2 : IrUtilsKt.getFunctions(AbstractComposeLoweringKt.function(getContext(), size + ComposableFunctionBodyTransformerKt.composeSyntheticParamCount$default(size, 0, 2, null)).getOwner())) {
            if (Intrinsics.areEqual(irSimpleFunction2.getName(), OperatorNameConventions.INVOKE)) {
                return irSimpleFunction2;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    private final IrSimpleFunction copy(IrSimpleFunction irSimpleFunction) {
        IrBody irBody;
        IrExpressionBody irExpressionBody;
        IrFunction createFunction = getContext().getIrFactory().createFunction(irSimpleFunction.getStartOffset(), irSimpleFunction.getEndOffset(), irSimpleFunction.getOrigin(), new IrSimpleFunctionSymbolImpl((FunctionDescriptor) null, 1, (DefaultConstructorMarker) null), irSimpleFunction.getName(), irSimpleFunction.getVisibility(), irSimpleFunction.getModality(), irSimpleFunction.getReturnType(), irSimpleFunction.isInline(), irSimpleFunction.isExternal(), irSimpleFunction.isTailrec(), irSimpleFunction.isSuspend(), irSimpleFunction.isOperator(), irSimpleFunction.isInfix(), irSimpleFunction.isExpect(), irSimpleFunction.isFakeOverride(), irSimpleFunction.getContainerSource());
        IrDeclarationsKt.copyAttributes((IrAttributeContainer) createFunction, (IrAttributeContainer) irSimpleFunction);
        IrPropertySymbol correspondingPropertySymbol = irSimpleFunction.getCorrespondingPropertySymbol();
        if (correspondingPropertySymbol != null) {
            createFunction.setCorrespondingPropertySymbol(correspondingPropertySymbol);
            if (Intrinsics.areEqual(correspondingPropertySymbol.getOwner().getGetter(), irSimpleFunction)) {
                correspondingPropertySymbol.getOwner().setGetter(createFunction);
            }
            if (Intrinsics.areEqual(correspondingPropertySymbol.getOwner().getSetter(), irSimpleFunction)) {
                correspondingPropertySymbol.getOwner().setSetter(createFunction);
            }
        }
        createFunction.setParent(irSimpleFunction.getParent());
        IrUtilsKt.copyTypeParametersFrom$default((IrTypeParametersContainer) createFunction, (IrTypeParametersContainer) irSimpleFunction, (IrDeclarationOrigin) null, (Map) null, 6, (Object) null);
        createFunction.setReturnType(copy$lambda$7$remapTypeParameters(irSimpleFunction.getReturnType(), irSimpleFunction, createFunction));
        IrValueParameter dispatchReceiverParameter = irSimpleFunction.getDispatchReceiverParameter();
        createFunction.setDispatchReceiverParameter(dispatchReceiverParameter != null ? IrUtilsKt.copyTo$default(dispatchReceiverParameter, createFunction, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null) : null);
        IrValueParameter extensionReceiverParameter = irSimpleFunction.getExtensionReceiverParameter();
        createFunction.setExtensionReceiverParameter(extensionReceiverParameter != null ? IrUtilsKt.copyTo$default(extensionReceiverParameter, createFunction, (IrDeclarationOrigin) null, 0, 0, 0, (Name) null, (Map) null, (IrType) null, (IrType) null, (IrExpressionBody) null, false, false, false, 8190, (Object) null) : null);
        List<IrValueParameter> valueParameters = irSimpleFunction.getValueParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(valueParameters, 10));
        for (IrValueParameter irValueParameter : valueParameters) {
            Name dexSafeName = dexSafeName(irValueParameter.getName());
            IrType copy$lambda$7$remapTypeParameters = copy$lambda$7$remapTypeParameters(defaultParameterType(irValueParameter), irSimpleFunction, createFunction);
            boolean z = irValueParameter.getDefaultValue() != null;
            IrElement defaultValue = irValueParameter.getDefaultValue();
            if (defaultValue != null) {
                IrElement irElement = defaultValue;
                SymbolRemapper deepCopySymbolRemapper = new DeepCopySymbolRemapper((DescriptorsRemapper) null, 1, (DefaultConstructorMarker) null);
                IrVisitorsKt.acceptVoid(irElement, (IrElementVisitorVoid) deepCopySymbolRemapper);
                SymbolRemapper symbolRemapper = deepCopySymbolRemapper;
                DeepCopyTypeRemapper deepCopyTypeRemapper = (TypeRemapper) new DeepCopyTypeRemapper(symbolRemapper);
                IrFunction irFunction = createFunction;
                IrElementTransformer deepCopyPreservingMetadata = new DeepCopyPreservingMetadata(symbolRemapper, new DecoyTransformBaseKt$copyWithNewTypeParams$1$typeParamRemapper$1(deepCopyTypeRemapper, (IrFunction) irSimpleFunction, irFunction), SymbolRenamer.DEFAULT.INSTANCE);
                deepCopyTypeRemapper.setDeepCopy((DeepCopyIrTreeWithSymbols) deepCopyPreservingMetadata);
                IrElement patchDeclarationParents = PatchDeclarationParentsKt.patchDeclarationParents(irElement.transform((DeepCopyIrTreeWithSymbols) deepCopyPreservingMetadata, (Object) null), (IrDeclarationParent) irFunction);
                if (patchDeclarationParents != null) {
                    irExpressionBody = (IrExpressionBody) ((IrExpressionBody) patchDeclarationParents);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrExpressionBody");
                }
            } else {
                irExpressionBody = null;
            }
            arrayList.add(IrUtilsKt.copyTo$default(irValueParameter, createFunction, (IrDeclarationOrigin) null, 0, 0, 0, dexSafeName, (Map) null, copy$lambda$7$remapTypeParameters, (IrType) null, irExpressionBody, false, false, z, 3422, (Object) null));
        }
        createFunction.setValueParameters(arrayList);
        createFunction.setContextReceiverParametersCount(irSimpleFunction.getContextReceiverParametersCount());
        createFunction.setAnnotations(CollectionsKt.toList(irSimpleFunction.getAnnotations()));
        createFunction.setMetadata(irSimpleFunction.getMetadata());
        IrFunction irFunction2 = (IrFunction) irSimpleFunction;
        IrFunction irFunction3 = createFunction;
        IrElement moveBodyTo = IrInlineUtilsKt.moveBodyTo(irFunction2, irFunction3);
        if (moveBodyTo != null) {
            IrElement irElement2 = moveBodyTo;
            SymbolRemapper deepCopySymbolRemapper2 = new DeepCopySymbolRemapper((DescriptorsRemapper) null, 1, (DefaultConstructorMarker) null);
            IrVisitorsKt.acceptVoid(irElement2, (IrElementVisitorVoid) deepCopySymbolRemapper2);
            SymbolRemapper symbolRemapper2 = deepCopySymbolRemapper2;
            DeepCopyTypeRemapper deepCopyTypeRemapper2 = (TypeRemapper) new DeepCopyTypeRemapper(symbolRemapper2);
            IrElementTransformer deepCopyPreservingMetadata2 = new DeepCopyPreservingMetadata(symbolRemapper2, new DecoyTransformBaseKt$copyWithNewTypeParams$1$typeParamRemapper$1(deepCopyTypeRemapper2, irFunction2, irFunction3), SymbolRenamer.DEFAULT.INSTANCE);
            deepCopyTypeRemapper2.setDeepCopy((DeepCopyIrTreeWithSymbols) deepCopyPreservingMetadata2);
            IrElement patchDeclarationParents2 = PatchDeclarationParentsKt.patchDeclarationParents(irElement2.transform((DeepCopyIrTreeWithSymbols) deepCopyPreservingMetadata2, (Object) null), (IrDeclarationParent) irFunction3);
            if (patchDeclarationParents2 != null) {
                irBody = (IrBody) ((IrBody) patchDeclarationParents2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrBody");
            }
        } else {
            irBody = null;
        }
        createFunction.setBody(irBody);
        return createFunction;
    }

    private static final IrType copy$lambda$7$remapTypeParameters(IrType irType, IrSimpleFunction irSimpleFunction, IrSimpleFunction irSimpleFunction2) {
        return IrUtilsKt.remapTypeParameters$default(irType, (IrTypeParametersContainer) irSimpleFunction, (IrTypeParametersContainer) irSimpleFunction2, (Map) null, 4, (Object) null);
    }

    private final IrConstructorCall jvmNameAnnotation(String str) {
        IrClassSymbol topLevelClass = getTopLevelClass(StandardClassIds.Annotations.INSTANCE.getJvmName());
        for (IrConstructorSymbol irConstructorSymbol : IrUtilsKt.getConstructors(topLevelClass)) {
            if (irConstructorSymbol.getOwner().isPrimary()) {
                IrConstructorCall irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.createType(topLevelClass, false, CollectionsKt.emptyList()), irConstructorSymbol, 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
                irConstructorCallImpl.putValueArgument(0, IrConstImpl.Companion.string(-1, -1, getBuiltIns().getStringType(), str));
                return irConstructorCallImpl;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    private final boolean requiresDefaultParameter(IrSimpleFunction irSimpleFunction) {
        boolean z;
        boolean z2;
        boolean z3;
        List<IrValueParameter> valueParameters = irSimpleFunction.getValueParameters();
        if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
            for (IrValueParameter irValueParameter : valueParameters) {
                if (irValueParameter.getDefaultValue() != null) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        List<IrSimpleFunctionSymbol> overriddenSymbols = irSimpleFunction.getOverriddenSymbols();
        if (!(overriddenSymbols instanceof Collection) || !overriddenSymbols.isEmpty()) {
            for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : overriddenSymbols) {
                if (requiresDefaultParameter((IrSimpleFunction) irSimpleFunctionSymbol.getOwner())) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        return z3;
    }

    private final boolean hasDefaultExpressionDefinedForValueParameter(IrSimpleFunction irSimpleFunction, int i) {
        if (((IrValueParameter) irSimpleFunction.getValueParameters().get(i)).getDefaultValue() != null) {
            return true;
        }
        if (JsPlatformKt.isJs(getContext().getPlatform()) && DecoyTransformBaseKt.isDecoyImplementation((IrDeclaration) irSimpleFunction) && DecoyTransformBaseKt.didDecoyHaveDefaultForValueParameter((IrFunction) irSimpleFunction, i)) {
            return true;
        }
        List<IrSimpleFunctionSymbol> overriddenSymbols = irSimpleFunction.getOverriddenSymbols();
        if (!(overriddenSymbols instanceof Collection) || !overriddenSymbols.isEmpty()) {
            for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : overriddenSymbols) {
                if (hasDefaultExpressionDefinedForValueParameter((IrSimpleFunction) irSimpleFunctionSymbol.getOwner(), i)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final IrSimpleFunction copyWithComposerParam(final IrSimpleFunction irSimpleFunction) {
        String str;
        IrFunction irFunction = (IrFunction) irSimpleFunction;
        IrValueParameter irValueParameter = (IrValueParameter) CollectionsKt.lastOrNull((List<? extends Object>) IrUtilsKt.getExplicitParameters(irFunction));
        Intrinsics.areEqual(irValueParameter != null ? irValueParameter.getName() : null, KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER());
        final IrDeclaration copy = copy(irSimpleFunction);
        this.transformedFunctionSet.add(copy);
        this.transformedFunctions.put(irSimpleFunction, copy);
        List<IrSimpleFunctionSymbol> overriddenSymbols = irSimpleFunction.getOverriddenSymbols();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(overriddenSymbols, 10));
        for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : overriddenSymbols) {
            arrayList.add(withComposerParamIfNeeded((IrSimpleFunction) irSimpleFunctionSymbol.getOwner()).getSymbol());
        }
        copy.setOverriddenSymbols(arrayList);
        IrPropertySymbol correspondingPropertySymbol = copy.getCorrespondingPropertySymbol();
        if (correspondingPropertySymbol != null && !IrUtilsKt.hasAnnotation((IrAnnotationContainer) copy, DescriptorUtils.JVM_NAME)) {
            String identifier = correspondingPropertySymbol.getOwner().getName().getIdentifier();
            if (AdditionalIrUtilsKt.isGetter(copy)) {
                str = JvmAbi.getterName(identifier);
            } else {
                str = JvmAbi.setterName(identifier);
            }
            copy.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCall>) copy.getAnnotations(), jvmNameAnnotation(str)));
        }
        IrDeclarationParent irDeclarationParent = (IrFunction) copy;
        final Map map = MapsKt.toMap(CollectionsKt.zip(IrUtilsKt.getExplicitParameters(irFunction), IrUtilsKt.getExplicitParameters(irDeclarationParent)));
        int size = copy.getValueParameters().size();
        int contextReceiverParametersCount = size - copy.getContextReceiverParametersCount();
        IrValueParameterBuilder irValueParameterBuilder = new IrValueParameterBuilder();
        irValueParameterBuilder.setName(KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER());
        irValueParameterBuilder.setType(IrTypesKt.makeNullable(this.composerType));
        irValueParameterBuilder.setOrigin(IrDeclarationOrigin.DEFINED.INSTANCE);
        irValueParameterBuilder.setAssignable(true);
        if (irValueParameterBuilder.getIndex() == -1) {
            irValueParameterBuilder.setIndex(irDeclarationParent.getValueParameters().size());
        }
        final IrValueParameter buildValueParameter = DeclarationBuildersKt.buildValueParameter(irDeclarationParent.getFactory(), irValueParameterBuilder, irDeclarationParent);
        irDeclarationParent.setValueParameters(CollectionsKt.plus((Collection<? extends IrValueParameter>) irDeclarationParent.getValueParameters(), buildValueParameter));
        String identifier2 = KtxNameConventions.INSTANCE.getCHANGED_PARAMETER().getIdentifier();
        int changedParamCount = ComposableFunctionBodyTransformerKt.changedParamCount(contextReceiverParametersCount, ComposableFunctionBodyTransformerKt.getThisParamCount(irDeclarationParent));
        for (int i = 0; i < changedParamCount; i++) {
            DeclarationBuildersKt.addValueParameter$default(irDeclarationParent, i == 0 ? identifier2 : identifier2 + i, getContext().getIrBuiltIns().getIntType(), (IrDeclarationOrigin) null, 4, (Object) null);
        }
        if (requiresDefaultParameter(irSimpleFunction)) {
            String identifier3 = KtxNameConventions.INSTANCE.getDEFAULT_PARAMETER().getIdentifier();
            int defaultParamCount = ComposableFunctionBodyTransformerKt.defaultParamCount(size);
            for (int i2 = 0; i2 < defaultParamCount; i2++) {
                DeclarationBuildersKt.addValueParameter(irDeclarationParent, i2 == 0 ? identifier3 : identifier3 + i2, getContext().getIrBuiltIns().getIntType(), IrDeclarationOrigin.MASK_FOR_DEFAULT_FUNCTION.INSTANCE);
            }
        }
        IrElement irElement = (IrElement) copy;
        this.inlineLambdaInfo.scan(irElement);
        IrElementTransformerVoidKt.transformChildrenVoid(irElement, new IrElementTransformerVoid() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposerParamTransformer$copyWithComposerParam$2$3
            private boolean isNestedScope;

            public final boolean isNestedScope() {
                return this.isNestedScope;
            }

            public final void setNestedScope(boolean z) {
                this.isNestedScope = z;
            }

            public IrGetValue visitGetValue(IrGetValue irGetValue) {
                IrValueParameter irValueParameter2 = map.get(irGetValue.getSymbol().getOwner());
                return irValueParameter2 != null ? new IrGetValueImpl(irGetValue.getStartOffset(), irGetValue.getEndOffset(), irGetValue.getType(), irValueParameter2.getSymbol(), irGetValue.getOrigin()) : irGetValue;
            }

            public IrExpression visitReturn(IrReturn irReturn) {
                if (Intrinsics.areEqual(irReturn.getReturnTargetSymbol(), irSimpleFunction.getSymbol())) {
                    return super.visitReturn(new IrReturnImpl(irReturn.getStartOffset(), irReturn.getEndOffset(), irReturn.getType(), copy.getSymbol(), irReturn.getValue()));
                }
                return super.visitReturn(irReturn);
            }

            public IrStatement visitFunction(IrFunction irFunction2) {
                ComposeInlineLambdaLocator composeInlineLambdaLocator;
                boolean z;
                boolean z2 = this.isNestedScope;
                if (!z2) {
                    try {
                        composeInlineLambdaLocator = this.inlineLambdaInfo;
                        if (composeInlineLambdaLocator.isInlineLambda(irFunction2) && !this.hasComposableAnnotation((IrAnnotationContainer) irFunction2)) {
                            z = false;
                            this.isNestedScope = z;
                            IrStatement visitFunction = super.visitFunction(irFunction2);
                            this.isNestedScope = z2;
                            return visitFunction;
                        }
                    } catch (Throwable th) {
                        this.isNestedScope = z2;
                        throw th;
                    }
                }
                z = true;
                this.isNestedScope = z;
                IrStatement visitFunction2 = super.visitFunction(irFunction2);
                this.isNestedScope = z2;
                return visitFunction2;
            }

            public IrExpression visitCall(IrCall irCall) {
                if (!this.isNestedScope) {
                    irCall = this.withComposerParamIfNeeded(irCall, buildValueParameter);
                }
                return super.visitCall(irCall);
            }
        });
        return copy;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.jetbrains.kotlin.ir.types.IrType defaultParameterType(org.jetbrains.kotlin.ir.declarations.IrValueParameter r5) {
        /*
            r4 = this;
            org.jetbrains.kotlin.ir.types.IrType r0 = r5.getType()
            org.jetbrains.kotlin.ir.expressions.IrExpressionBody r5 = r5.getDefaultValue()
            if (r5 != 0) goto Lb
            return r0
        Lb:
            r5 = 0
            r1 = 1
            r2 = 0
            boolean r3 = org.jetbrains.kotlin.ir.types.IrTypePredicatesKt.isPrimitiveType$default(r0, r5, r1, r2)
            if (r3 != 0) goto L2c
            org.jetbrains.kotlin.ir.symbols.IrClassSymbol r3 = org.jetbrains.kotlin.ir.types.IrTypesKt.getClassOrNull(r0)
            if (r3 == 0) goto L27
            org.jetbrains.kotlin.ir.declarations.IrSymbolOwner r3 = r3.getOwner()
            org.jetbrains.kotlin.ir.declarations.IrClass r3 = (org.jetbrains.kotlin.ir.declarations.IrClass) r3
            if (r3 == 0) goto L27
            org.jetbrains.kotlin.ir.declarations.IrConstructor r3 = org.jetbrains.kotlin.ir.util.IrUtilsKt.getPrimaryConstructor(r3)
            goto L28
        L27:
            r3 = r2
        L28:
            if (r3 == 0) goto L2c
            r3 = r1
            goto L2d
        L2c:
            r3 = r5
        L2d:
            boolean r5 = org.jetbrains.kotlin.ir.types.IrTypePredicatesKt.isPrimitiveType$default(r0, r5, r1, r2)
            if (r5 == 0) goto L34
            goto L54
        L34:
            boolean r5 = org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt.isInlineClassType(r0)
            if (r5 == 0) goto L50
            org.jetbrains.kotlin.backend.common.extensions.IrPluginContext r5 = r4.getContext()
            org.jetbrains.kotlin.platform.TargetPlatform r5 = r5.getPlatform()
            boolean r5 = org.jetbrains.kotlin.platform.jvm.JvmPlatformKt.isJvm(r5)
            if (r5 != 0) goto L54
            if (r3 == 0) goto L4b
            goto L54
        L4b:
            org.jetbrains.kotlin.ir.types.IrType r0 = org.jetbrains.kotlin.ir.types.IrTypesKt.makeNullable(r0)
            goto L54
        L50:
            org.jetbrains.kotlin.ir.types.IrType r0 = org.jetbrains.kotlin.ir.types.IrTypesKt.makeNullable(r0)
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.lower.ComposerParamTransformer.defaultParameterType(org.jetbrains.kotlin.ir.declarations.IrValueParameter):org.jetbrains.kotlin.ir.types.IrType");
    }

    private final boolean externallyTransformed(IrFunction irFunction) {
        Object obj;
        if (this.decoysEnabled) {
            Iterator it = irFunction.getValueParameters().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((IrValueParameter) obj).getName(), KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER())) {
                    break;
                }
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }
}
