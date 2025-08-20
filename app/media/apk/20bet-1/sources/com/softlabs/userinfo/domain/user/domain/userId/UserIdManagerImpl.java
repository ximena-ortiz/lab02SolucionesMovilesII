package com.softlabs.userinfo.domain.user.domain.userId;

import com.softlabs.core.dispatchers.AppDispatchers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
/* compiled from: UserIdManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;", "saveUserIdUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userId/SaveUserIdUseCase;", "getUserIdUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userId/GetUserIdUseCase;", "appDispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/userinfo/domain/user/domain/userId/SaveUserIdUseCase;Lcom/softlabs/userinfo/domain/user/domain/userId/GetUserIdUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "getUserId", "", "save", "", "userId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserIdManagerImpl implements UserIdManager {
    private final AppDispatchers appDispatchers;
    private final GetUserIdUseCase getUserIdUseCase;
    private final SaveUserIdUseCase saveUserIdUseCase;

    public UserIdManagerImpl(SaveUserIdUseCase saveUserIdUseCase, GetUserIdUseCase getUserIdUseCase, AppDispatchers appDispatchers) {
        Intrinsics.checkNotNullParameter(saveUserIdUseCase, "saveUserIdUseCase");
        Intrinsics.checkNotNullParameter(getUserIdUseCase, "getUserIdUseCase");
        Intrinsics.checkNotNullParameter(appDispatchers, "appDispatchers");
        this.saveUserIdUseCase = saveUserIdUseCase;
        this.getUserIdUseCase = getUserIdUseCase;
        this.appDispatchers = appDispatchers;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userId.UserIdManager
    public long getUserId() {
        return ((Number) BuildersKt.runBlocking(this.appDispatchers.getIo(), new UserIdManagerImpl$getUserId$1(this, null))).longValue();
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userId.UserIdManager
    public Object save(long j, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserIdUseCase.execute(Boxing.boxLong(j), continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
