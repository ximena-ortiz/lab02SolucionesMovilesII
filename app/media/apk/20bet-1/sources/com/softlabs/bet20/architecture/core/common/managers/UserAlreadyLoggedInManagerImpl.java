package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.core.dispatchers.AppDispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
/* compiled from: UserAlreadyLoggedInManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManagerImpl;", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInUseCase;", "appDispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "isAuth", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserAlreadyLoggedInManagerImpl implements UserAlreadyLoggedInManager {
    public static final int $stable = 8;
    private final AppDispatchers appDispatchers;
    private final UserAlreadyLoggedInUseCase userAlreadyLoggedInUseCase;

    public UserAlreadyLoggedInManagerImpl(UserAlreadyLoggedInUseCase userAlreadyLoggedInUseCase, AppDispatchers appDispatchers) {
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInUseCase, "userAlreadyLoggedInUseCase");
        Intrinsics.checkNotNullParameter(appDispatchers, "appDispatchers");
        this.userAlreadyLoggedInUseCase = userAlreadyLoggedInUseCase;
        this.appDispatchers = appDispatchers;
    }

    @Override // com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager
    public boolean isAuth() {
        return ((Boolean) BuildersKt.runBlocking(this.appDispatchers.getIo(), new UserAlreadyLoggedInManagerImpl$isAuth$1(this, null))).booleanValue();
    }
}
