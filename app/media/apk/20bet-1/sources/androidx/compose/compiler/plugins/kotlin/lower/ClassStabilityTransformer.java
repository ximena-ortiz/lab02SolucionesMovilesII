package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.analysis.Stability;
import androidx.compose.compiler.plugins.kotlin.analysis.StabilityKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import org.jetbrains.kotlin.backend.common.ClassLoweringPass;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrTypeParameter;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrExpressionBodyImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.platform.jvm.JvmPlatformKt;
/* compiled from: ClassStabilityTransformer.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0014\u0010\u001b\u001a\u00020\u0011*\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ClassStabilityTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Lorg/jetbrains/kotlin/backend/common/ClassLoweringPass;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "STABLE", "", "StabilityInferredClass", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "UNSTABLE", "lower", "", "irClass", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "irFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "visitClass", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "addStabilityMarkerField", "stabilityExpression", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ClassStabilityTransformer extends AbstractComposeLowering implements ClassLoweringPass, ModuleLoweringPass {
    private final int STABLE;
    private final IrClassSymbol StabilityInferredClass;
    private final int UNSTABLE;

    public void lower(IrClass irClass) {
    }

    public ClassStabilityTransformer(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        this.StabilityInferredClass = getTopLevelClass(ComposeClassIds.INSTANCE.getStabilityInferred());
        this.UNSTABLE = StabilityBits.UNSTABLE.bitsForSlot(0);
        this.STABLE = StabilityBits.STABLE.bitsForSlot(0);
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, this);
    }

    public void lower(IrFile irFile) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irFile, this);
    }

    public IrStatement visitClass(IrClass irClass) {
        IrExpression irStableExpression$default;
        IrClass visitClass = super.visitClass(irClass);
        IrClass irClass2 = visitClass instanceof IrClass ? visitClass : null;
        if (irClass2 == null) {
            return visitClass;
        }
        if (!Intrinsics.areEqual(irClass2.getVisibility(), DescriptorVisibilities.PUBLIC) || IrUtilsKt.isEnumClass(irClass2) || IrUtilsKt.isEnumEntry(irClass2) || IrUtilsKt.isInterface(irClass2) || IrUtilsKt.isAnnotationClass(irClass2) || IrUtilsKt.isAnonymousObject(irClass2) || irClass2.isExpect() || irClass2.isInner() || IrUtilsKt.isFileClass((IrDeclaration) irClass2) || irClass2.isCompanion() || JvmIrTypeUtilsKt.isInlineClassType(IrUtilsKt.getDefaultType(irClass2))) {
            return (IrStatement) irClass2;
        }
        if (StabilityKt.hasStableMarker((IrAnnotationContainer) irClass)) {
            getMetrics().recordClass(irClass, true, Stability.Companion.getStable());
            addStabilityMarkerField(irClass2, (IrExpression) irConst(this.STABLE));
            return (IrStatement) irClass2;
        }
        Stability normalize = StabilityKt.normalize(StabilityKt.stabilityOf(IrUtilsKt.getDefaultType(irClass)));
        final Ref.IntRef intRef = new Ref.IntRef();
        if (!irClass2.getTypeParameters().isEmpty()) {
            List<IrTypeParameter> typeParameters = irClass2.getTypeParameters();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(typeParameters, 10));
            for (IrTypeParameter irTypeParameter : typeParameters) {
                arrayList.add(irTypeParameter.getSymbol());
            }
            final ArrayList arrayList2 = arrayList;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            StabilityKt.forEach(normalize, new Function1<Stability, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ClassStabilityTransformer$visitClass$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Stability stability) {
                    invoke2(stability);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(Stability stability) {
                    if (stability instanceof Stability.Parameter) {
                        int indexOf = arrayList2.indexOf(((Stability.Parameter) stability).getParameter().getSymbol());
                        if (indexOf != -1) {
                            Ref.IntRef intRef2 = intRef;
                            intRef2.element = (1 | intRef2.element) << indexOf;
                            return;
                        }
                        booleanRef.element = true;
                    }
                }
            });
            if (booleanRef.element) {
                irStableExpression$default = (IrExpression) irConst(this.UNSTABLE);
            } else {
                irStableExpression$default = irStableExpression(normalize, new Function1<IrTypeParameter, IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ClassStabilityTransformer$visitClass$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final IrExpression invoke(IrTypeParameter irTypeParameter2) {
                        int i;
                        ClassStabilityTransformer classStabilityTransformer = ClassStabilityTransformer.this;
                        i = classStabilityTransformer.STABLE;
                        return classStabilityTransformer.irConst(i);
                    }
                });
                if (irStableExpression$default == null) {
                    irStableExpression$default = (IrExpression) irConst(this.UNSTABLE);
                }
            }
        } else {
            irStableExpression$default = AbstractComposeLowering.irStableExpression$default(this, normalize, null, 1, null);
            if (irStableExpression$default == null) {
                irStableExpression$default = (IrExpression) irConst(this.UNSTABLE);
            }
        }
        getMetrics().recordClass(irClass, false, normalize);
        IrConstructorCallImpl irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType(this.StabilityInferredClass), (IrConstructorSymbol) SequencesKt.first(IrUtilsKt.getConstructors(this.StabilityInferredClass)), 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 256, (DefaultConstructorMarker) null);
        irConstructorCallImpl.putValueArgument(0, irConst(intRef.element));
        Unit unit = Unit.INSTANCE;
        irClass2.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCallImpl>) irClass2.getAnnotations(), irConstructorCallImpl));
        addStabilityMarkerField(irClass2, irStableExpression$default);
        return visitClass;
    }

    private final void addStabilityMarkerField(IrClass irClass, IrExpression irExpression) {
        IrField makeStabilityField = makeStabilityField();
        IrDeclarationParent irDeclarationParent = (IrDeclarationParent) irClass;
        makeStabilityField.setParent(irDeclarationParent);
        makeStabilityField.setInitializer(new IrExpressionBodyImpl(-1, -1, irExpression));
        if (JvmPlatformKt.isJvm(getContext().getPlatform())) {
            irClass.getDeclarations().add(makeStabilityField);
            return;
        }
        IrProperty makeStabilityProp = makeStabilityProp();
        makeStabilityProp.setParent(irDeclarationParent);
        makeStabilityProp.setBackingField(makeStabilityField);
        makeStabilityField.setCorrespondingPropertySymbol(makeStabilityProp.getSymbol());
        irClass.getDeclarations().add(makeStabilityProp);
    }
}
