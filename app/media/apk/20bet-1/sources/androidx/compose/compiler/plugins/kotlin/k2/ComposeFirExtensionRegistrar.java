package androidx.compose.compiler.plugins.kotlin.k2;

import kotlin.Metadata;
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrar;
/* compiled from: ComposeFirExtensions.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u0004*\u00060\u0005R\u00020\u0001H\u0014¨\u0006\u0006"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k2/ComposeFirExtensionRegistrar;", "Lorg/jetbrains/kotlin/fir/extensions/FirExtensionRegistrar;", "()V", "configurePlugin", "", "Lorg/jetbrains/kotlin/fir/extensions/FirExtensionRegistrar$ExtensionRegistrarContext;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposeFirExtensionRegistrar extends FirExtensionRegistrar {
    protected void configurePlugin(FirExtensionRegistrar.ExtensionRegistrarContext extensionRegistrarContext) {
        extensionRegistrarContext.plusFunctionTypeKindExtension(ComposeFirExtensionRegistrar$configurePlugin$1.INSTANCE);
        extensionRegistrarContext.plusAdditionalCheckersExtension(ComposeFirExtensionRegistrar$configurePlugin$2.INSTANCE);
    }
}
