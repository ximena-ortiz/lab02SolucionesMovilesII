package com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance;

import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserBalanceWithBonusBalanceManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/GetUserBalanceWithBonusBalanceUseCaseImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/GetUserBalanceWithBonusBalanceUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/preferences/AppPrefs;)V", "execute", "", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetUserBalanceWithBonusBalanceUseCaseImpl implements GetUserBalanceWithBonusBalanceUseCase {
    private final AppPrefs appPrefs;

    public GetUserBalanceWithBonusBalanceUseCaseImpl(AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.appPrefs = appPrefs;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super Float> continuation) {
        return this.appPrefs.getUserBalanceWithBonusBalance().get();
    }
}
