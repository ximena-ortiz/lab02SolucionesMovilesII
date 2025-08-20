package org.koin.compose.module;

import androidx.compose.runtime.RememberObserver;
import io.sentry.SentryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.annotation.KoinExperimentalAPI;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
/* compiled from: CompositionKoinModuleLoader.kt */
@KoinExperimentalAPI
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0017"}, d2 = {"Lorg/koin/compose/module/CompositionKoinModuleLoader;", "Landroidx/compose/runtime/RememberObserver;", SentryEvent.JsonKeys.MODULES, "", "Lorg/koin/core/module/Module;", "koin", "Lorg/koin/core/Koin;", "unloadOnForgotten", "", "unloadOnAbandoned", "(Ljava/util/List;Lorg/koin/core/Koin;ZZ)V", "getKoin", "()Lorg/koin/core/Koin;", "getModules", "()Ljava/util/List;", "getUnloadOnAbandoned", "()Z", "getUnloadOnForgotten", "onAbandoned", "", "onForgotten", "onRemembered", "unloadModules", "koin-compose"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CompositionKoinModuleLoader implements RememberObserver {
    public static final int $stable = 8;
    private final Koin koin;
    private final List<Module> modules;
    private final boolean unloadOnAbandoned;
    private final boolean unloadOnForgotten;

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
    }

    public CompositionKoinModuleLoader(List<Module> modules, Koin koin, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(koin, "koin");
        this.modules = modules;
        this.koin = koin;
        this.unloadOnForgotten = z;
        this.unloadOnAbandoned = z2;
        Logger logger = koin.getLogger();
        String str = this + " -> load modules";
        Level level = Level.DEBUG;
        if (logger.isAt(level)) {
            logger.display(level, str);
        }
        Koin.loadModules$default(koin, modules, false, 2, null);
    }

    public final List<Module> getModules() {
        return this.modules;
    }

    public final Koin getKoin() {
        return this.koin;
    }

    public final boolean getUnloadOnForgotten() {
        return this.unloadOnForgotten;
    }

    public final boolean getUnloadOnAbandoned() {
        return this.unloadOnAbandoned;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        if (this.unloadOnForgotten) {
            unloadModules();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        if (this.unloadOnAbandoned) {
            unloadModules();
        }
    }

    private final void unloadModules() {
        Logger logger = this.koin.getLogger();
        String str = this + " -> unload modules";
        Level level = Level.DEBUG;
        if (logger.isAt(level)) {
            logger.display(level, str);
        }
        this.koin.unloadModules(this.modules);
    }
}
