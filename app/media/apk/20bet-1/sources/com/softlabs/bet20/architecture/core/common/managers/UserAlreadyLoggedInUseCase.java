package com.softlabs.bet20.architecture.core.common.managers;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.domain.provider.UserTokenManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserAlreadyLoggedInManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "userAlreadyCreatePinUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyCreatePinUseCase;", "(Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyCreatePinUseCase;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserAlreadyLoggedInUseCase implements UseCase<Unit, Boolean> {
    public static final int $stable = 8;
    private final UserAlreadyCreatePinUseCase userAlreadyCreatePinUseCase;
    private final UserTokenManager userTokenManager;

    public UserAlreadyLoggedInUseCase(UserTokenManager userTokenManager, UserAlreadyCreatePinUseCase userAlreadyCreatePinUseCase) {
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(userAlreadyCreatePinUseCase, "userAlreadyCreatePinUseCase");
        this.userTokenManager = userTokenManager;
        this.userAlreadyCreatePinUseCase = userAlreadyCreatePinUseCase;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super Boolean> continuation) {
        if (!(this.userTokenManager.getToken().length() > 0)) {
            return Boxing.boxBoolean(false);
        }
        return this.userAlreadyCreatePinUseCase.execute((UserAlreadyCreatePinUseCase) Unit.INSTANCE, (Continuation) continuation);
    }
}
