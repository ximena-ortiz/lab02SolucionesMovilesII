package androidx.compose.compiler.plugins.kotlin.lower.decoys;

import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.serialization.signature.IdSignatureSerializer;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.DumpIrTreeKt;
import org.jetbrains.kotlin.ir.util.IdSignature;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.util.KotlinMangler;
/* compiled from: RecordDecoySignaturesTransformer.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\f\u0010\u001e\u001a\u00020\u001f*\u00020 H\u0002R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/decoys/RecordDecoySignaturesTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/decoys/AbstractDecoysLowering;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "pluginContext", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "signatureBuilder", "Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "mangler", "Lorg/jetbrains/kotlin/ir/util/KotlinMangler$IrMangler;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;Lorg/jetbrains/kotlin/ir/util/KotlinMangler$IrMangler;)V", "getMangler", "()Lorg/jetbrains/kotlin/ir/util/KotlinMangler$IrMangler;", "getSignatureBuilder", "()Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;", "findNearestCommonSignature", "Lorg/jetbrains/kotlin/ir/util/IdSignature$CommonSignature;", "sig", "Lorg/jetbrains/kotlin/ir/util/IdSignature;", "lower", "", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "visitFunction", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "canBeLinkedAgainst", "", "Lorg/jetbrains/kotlin/ir/declarations/IrDeclaration;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RecordDecoySignaturesTransformer extends AbstractDecoysLowering implements ModuleLoweringPass {
    private final KotlinMangler.IrMangler mangler;
    private final IdSignatureSerializer signatureBuilder;

    @Override // androidx.compose.compiler.plugins.kotlin.lower.decoys.AbstractDecoysLowering, androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyTransformBase
    public IdSignatureSerializer getSignatureBuilder() {
        return this.signatureBuilder;
    }

    public final KotlinMangler.IrMangler getMangler() {
        return this.mangler;
    }

    public RecordDecoySignaturesTransformer(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, IdSignatureSerializer idSignatureSerializer, ModuleMetrics moduleMetrics, KotlinMangler.IrMangler irMangler) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics, idSignatureSerializer);
        this.signatureBuilder = idSignatureSerializer;
        this.mangler = irMangler;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        transformChildrenVoid((IrElement) irModuleFragment);
    }

    public IrStatement visitFunction(IrFunction irFunction) {
        IrDeclaration irDeclaration = (IrDeclaration) irFunction;
        if (!DecoyTransformBaseKt.isDecoy(irDeclaration) || !canBeLinkedAgainst(irDeclaration)) {
            return super.visitFunction(irFunction);
        }
        IrConstructorCall annotation = IrUtilsKt.getAnnotation((IrAnnotationContainer) irFunction, DecoyFqNames.INSTANCE.getDecoy());
        Intrinsics.checkNotNull(annotation);
        IdSignature computeSignature = getSignatureBuilder().computeSignature(getSymbolRemapper().getReferencedFunction(getComposableForDecoy(irFunction)).getOwner());
        IdSignature.CommonSignature findNearestCommonSignature = findNearestCommonSignature(computeSignature);
        if (findNearestCommonSignature != null) {
            annotation.putValueArgument(1, irVarargString(CollectionsKt.listOf((Object[]) new String[]{findNearestCommonSignature.getPackageFqName(), findNearestCommonSignature.getDeclarationFqName(), String.valueOf(findNearestCommonSignature.getId()), String.valueOf(findNearestCommonSignature.getMask())})));
            return super.visitFunction(irFunction);
        }
        String dump$default = DumpIrTreeKt.dump$default((IrElement) irFunction, false, false, 3, (Object) null);
        throw new IllegalStateException((dump$default + " produced unsupported signature " + computeSignature).toString());
    }

    private final IdSignature.CommonSignature findNearestCommonSignature(IdSignature idSignature) {
        if (idSignature instanceof IdSignature.CommonSignature) {
            return (IdSignature.CommonSignature) idSignature;
        }
        if (idSignature instanceof IdSignature.CompositeSignature) {
            return findNearestCommonSignature(((IdSignature.CompositeSignature) idSignature).getInner());
        }
        return null;
    }

    private final boolean canBeLinkedAgainst(IrDeclaration irDeclaration) {
        return this.mangler.isExported(irDeclaration, false);
    }
}
