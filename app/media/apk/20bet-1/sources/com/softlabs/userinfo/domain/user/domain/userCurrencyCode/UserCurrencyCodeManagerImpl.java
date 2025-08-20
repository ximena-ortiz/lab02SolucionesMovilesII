package com.softlabs.userinfo.domain.user.domain.userCurrencyCode;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserCurrencyCodeManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "saveUserCurrencyCodeUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/SaveUserCurrencyCodeUseCase;", "getUserCurrencyCodeUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/GetUserCurrencyCodeUseCase;", "(Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/SaveUserCurrencyCodeUseCase;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/GetUserCurrencyCodeUseCase;)V", "getUserCurrencyCode", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", AppsFlyerProperties.CURRENCY_CODE, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserCurrencyCodeManagerImpl implements UserCurrencyCodeManager {
    private final GetUserCurrencyCodeUseCase getUserCurrencyCodeUseCase;
    private final SaveUserCurrencyCodeUseCase saveUserCurrencyCodeUseCase;

    public UserCurrencyCodeManagerImpl(SaveUserCurrencyCodeUseCase saveUserCurrencyCodeUseCase, GetUserCurrencyCodeUseCase getUserCurrencyCodeUseCase) {
        Intrinsics.checkNotNullParameter(saveUserCurrencyCodeUseCase, "saveUserCurrencyCodeUseCase");
        Intrinsics.checkNotNullParameter(getUserCurrencyCodeUseCase, "getUserCurrencyCodeUseCase");
        this.saveUserCurrencyCodeUseCase = saveUserCurrencyCodeUseCase;
        this.getUserCurrencyCodeUseCase = getUserCurrencyCodeUseCase;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager
    public Object getUserCurrencyCode(Continuation<? super String> continuation) {
        return this.getUserCurrencyCodeUseCase.execute(Unit.INSTANCE, continuation);
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager
    public Object save(String str, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserCurrencyCodeUseCase.execute(str, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
