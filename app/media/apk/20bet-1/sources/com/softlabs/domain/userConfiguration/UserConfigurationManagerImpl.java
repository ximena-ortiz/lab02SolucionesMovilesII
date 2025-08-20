package com.softlabs.domain.userConfiguration;

import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserConfigurationManager.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/softlabs/domain/userConfiguration/UserConfigurationManagerImpl;", "Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;", "getUserConfigurationUseCase", "Lcom/softlabs/domain/userConfiguration/GetUserConfigurationUseCase;", "saveUserConfigurationUseCase", "Lcom/softlabs/domain/userConfiguration/SaveUserConfigurationUseCase;", "deleteUserConfigurationUseCase", "Lcom/softlabs/domain/userConfiguration/DeleteUserConfigurationUseCase;", "(Lcom/softlabs/domain/userConfiguration/GetUserConfigurationUseCase;Lcom/softlabs/domain/userConfiguration/SaveUserConfigurationUseCase;Lcom/softlabs/domain/userConfiguration/DeleteUserConfigurationUseCase;)V", "deleteUserConfiguration", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserConfiguration", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "saveUserConfiguration", "userConfiguration", "(Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserConfigurationManagerImpl implements UserConfigurationManager {
    private final DeleteUserConfigurationUseCase deleteUserConfigurationUseCase;
    private final GetUserConfigurationUseCase getUserConfigurationUseCase;
    private final SaveUserConfigurationUseCase saveUserConfigurationUseCase;

    public UserConfigurationManagerImpl(GetUserConfigurationUseCase getUserConfigurationUseCase, SaveUserConfigurationUseCase saveUserConfigurationUseCase, DeleteUserConfigurationUseCase deleteUserConfigurationUseCase) {
        Intrinsics.checkNotNullParameter(getUserConfigurationUseCase, "getUserConfigurationUseCase");
        Intrinsics.checkNotNullParameter(saveUserConfigurationUseCase, "saveUserConfigurationUseCase");
        Intrinsics.checkNotNullParameter(deleteUserConfigurationUseCase, "deleteUserConfigurationUseCase");
        this.getUserConfigurationUseCase = getUserConfigurationUseCase;
        this.saveUserConfigurationUseCase = saveUserConfigurationUseCase;
        this.deleteUserConfigurationUseCase = deleteUserConfigurationUseCase;
    }

    @Override // com.softlabs.domain.userConfiguration.UserConfigurationManager
    public Object getUserConfiguration(Continuation<? super UserConfigurationEntity> continuation) {
        return this.getUserConfigurationUseCase.execute(Unit.INSTANCE, continuation);
    }

    @Override // com.softlabs.domain.userConfiguration.UserConfigurationManager
    public Object saveUserConfiguration(UserConfigurationEntity userConfigurationEntity, Continuation<? super Unit> continuation) {
        Object execute = this.saveUserConfigurationUseCase.execute(userConfigurationEntity, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.softlabs.domain.userConfiguration.UserConfigurationManager
    public Object deleteUserConfiguration(Continuation<? super Unit> continuation) {
        Object execute = this.deleteUserConfigurationUseCase.execute(Unit.INSTANCE, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
