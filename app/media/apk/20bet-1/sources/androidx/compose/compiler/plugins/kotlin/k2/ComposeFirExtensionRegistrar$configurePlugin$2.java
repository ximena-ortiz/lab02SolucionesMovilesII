package androidx.compose.compiler.plugins.kotlin.k2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.kotlin.fir.FirSession;
/* compiled from: ComposeFirExtensions.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
/* synthetic */ class ComposeFirExtensionRegistrar$configurePlugin$2 extends FunctionReferenceImpl implements Function1<FirSession, ComposeFirCheckersExtension> {
    public static final ComposeFirExtensionRegistrar$configurePlugin$2 INSTANCE = new ComposeFirExtensionRegistrar$configurePlugin$2();

    ComposeFirExtensionRegistrar$configurePlugin$2() {
        super(1, ComposeFirCheckersExtension.class, "<init>", "<init>(Lorg/jetbrains/kotlin/fir/FirSession;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ComposeFirCheckersExtension invoke(FirSession firSession) {
        return new ComposeFirCheckersExtension(firSession);
    }
}
