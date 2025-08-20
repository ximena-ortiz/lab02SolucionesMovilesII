package com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserBalanceWithBonusBalanceManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/UserBalanceWithBonusBalanceManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/UserBalanceWithBonusBalanceManager;", "saveUserBalanceWithBonusBalanceUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/SaveUserBalanceWithBonusBalanceUseCase;", "getUserBalanceWithBonusBalanceUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/GetUserBalanceWithBonusBalanceUseCase;", "(Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/SaveUserBalanceWithBonusBalanceUseCase;Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/GetUserBalanceWithBonusBalanceUseCase;)V", "getBalanceWithBonusBalance", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "balanceWithBonusBalanceAmount", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserBalanceWithBonusBalanceManagerImpl implements UserBalanceWithBonusBalanceManager {
    private final GetUserBalanceWithBonusBalanceUseCase getUserBalanceWithBonusBalanceUseCase;
    private final SaveUserBalanceWithBonusBalanceUseCase saveUserBalanceWithBonusBalanceUseCase;

    public UserBalanceWithBonusBalanceManagerImpl(SaveUserBalanceWithBonusBalanceUseCase saveUserBalanceWithBonusBalanceUseCase, GetUserBalanceWithBonusBalanceUseCase getUserBalanceWithBonusBalanceUseCase) {
        Intrinsics.checkNotNullParameter(saveUserBalanceWithBonusBalanceUseCase, "saveUserBalanceWithBonusBalanceUseCase");
        Intrinsics.checkNotNullParameter(getUserBalanceWithBonusBalanceUseCase, "getUserBalanceWithBonusBalanceUseCase");
        this.saveUserBalanceWithBonusBalanceUseCase = saveUserBalanceWithBonusBalanceUseCase;
        this.getUserBalanceWithBonusBalanceUseCase = getUserBalanceWithBonusBalanceUseCase;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManager
    public Object save(float f, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserBalanceWithBonusBalanceUseCase.execute(Boxing.boxFloat(f), continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManager
    public Object getBalanceWithBonusBalance(Continuation<? super Float> continuation) {
        return this.getUserBalanceWithBonusBalanceUseCase.execute(Unit.INSTANCE, continuation);
    }
}
