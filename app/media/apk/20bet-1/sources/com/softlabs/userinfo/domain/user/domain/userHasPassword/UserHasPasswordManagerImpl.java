package com.softlabs.userinfo.domain.user.domain.userHasPassword;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserHasPasswordManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManager;", "getUserHasPasswordUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/GetUserHasPasswordUseCase;", "saveUserHasPasswordUseCase", "Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/SaveUserHasPasswordUseCase;", "(Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/GetUserHasPasswordUseCase;Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/SaveUserHasPasswordUseCase;)V", "getUserHasPassword", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "userHasPassword", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserHasPasswordManagerImpl implements UserHasPasswordManager {
    private final GetUserHasPasswordUseCase getUserHasPasswordUseCase;
    private final SaveUserHasPasswordUseCase saveUserHasPasswordUseCase;

    public UserHasPasswordManagerImpl(GetUserHasPasswordUseCase getUserHasPasswordUseCase, SaveUserHasPasswordUseCase saveUserHasPasswordUseCase) {
        Intrinsics.checkNotNullParameter(getUserHasPasswordUseCase, "getUserHasPasswordUseCase");
        Intrinsics.checkNotNullParameter(saveUserHasPasswordUseCase, "saveUserHasPasswordUseCase");
        this.getUserHasPasswordUseCase = getUserHasPasswordUseCase;
        this.saveUserHasPasswordUseCase = saveUserHasPasswordUseCase;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager
    public Object getUserHasPassword(Continuation<? super Boolean> continuation) {
        return this.getUserHasPasswordUseCase.execute(Unit.INSTANCE, continuation);
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager
    public Object save(boolean z, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserHasPasswordUseCase.execute(Boxing.boxBoolean(z), continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
