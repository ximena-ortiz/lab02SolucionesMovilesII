package com.softlabs.userinfo.domain.user.domain.userCountryData;

import com.softlabs.network.model.response.common.Country;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserCountryDataManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManager;", "saveUserCountryDataUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/SaveUserCountryDataUseCase;", "getUserCountryDataUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/GetUserCountryDataUseCase;", "(Lcom/softlabs/userinfo/domain/user/domain/userCountryData/SaveUserCountryDataUseCase;Lcom/softlabs/userinfo/domain/user/domain/userCountryData/GetUserCountryDataUseCase;)V", "getUserCountryData", "Lcom/softlabs/network/model/response/common/Country;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "country", "(Lcom/softlabs/network/model/response/common/Country;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserCountryDataManagerImpl implements UserCountryDataManager {
    private final GetUserCountryDataUseCase getUserCountryDataUseCase;
    private final SaveUserCountryDataUseCase saveUserCountryDataUseCase;

    public UserCountryDataManagerImpl(SaveUserCountryDataUseCase saveUserCountryDataUseCase, GetUserCountryDataUseCase getUserCountryDataUseCase) {
        Intrinsics.checkNotNullParameter(saveUserCountryDataUseCase, "saveUserCountryDataUseCase");
        Intrinsics.checkNotNullParameter(getUserCountryDataUseCase, "getUserCountryDataUseCase");
        this.saveUserCountryDataUseCase = saveUserCountryDataUseCase;
        this.getUserCountryDataUseCase = getUserCountryDataUseCase;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManager
    public Object getUserCountryData(Continuation<? super Country> continuation) {
        return this.getUserCountryDataUseCase.execute(Unit.INSTANCE, continuation);
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManager
    public Object save(Country country, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserCountryDataUseCase.execute(country, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
