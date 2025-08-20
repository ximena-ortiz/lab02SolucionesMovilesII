package org.koin.compose.scope;

import androidx.compose.runtime.RememberObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.annotation.KoinExperimentalAPI;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.scope.Scope;
/* compiled from: CompositionKoinScopeLoader.kt */
@KoinExperimentalAPI
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lorg/koin/compose/scope/CompositionKoinScopeLoader;", "Landroidx/compose/runtime/RememberObserver;", "scope", "Lorg/koin/core/scope/Scope;", "koin", "Lorg/koin/core/Koin;", "(Lorg/koin/core/scope/Scope;Lorg/koin/core/Koin;)V", "getKoin", "()Lorg/koin/core/Koin;", "getScope", "()Lorg/koin/core/scope/Scope;", "close", "", "onAbandoned", "onForgotten", "onRemembered", "koin-compose"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CompositionKoinScopeLoader implements RememberObserver {
    public static final int $stable = 8;
    private final Koin koin;
    private final Scope scope;

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
    }

    public CompositionKoinScopeLoader(Scope scope, Koin koin) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(koin, "koin");
        this.scope = scope;
        this.koin = koin;
    }

    public final Scope getScope() {
        return this.scope;
    }

    public final Koin getKoin() {
        return this.koin;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        close();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        close();
    }

    private final void close() {
        Logger logger = this.koin.getLogger();
        String str = this + " -> close scope id: '" + this.scope.getId() + '\'';
        Level level = Level.DEBUG;
        if (logger.isAt(level)) {
            logger.display(level, str);
        }
        this.scope.close();
    }
}
