package com.softlabs.data;

import com.softlabs.database.AppDataBaseProvider;
import com.softlabs.database.entities.userConfiguration.UserConfigurationDao;
import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserConfigurationLocalRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0013\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/data/UserConfigurationLocalRepositoryImpl;", "Lcom/softlabs/data/UserConfigurationLocalRepository;", "dataBase", "Lcom/softlabs/database/AppDataBaseProvider;", "(Lcom/softlabs/database/AppDataBaseProvider;)V", "userConfigurationDao", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationDao;", "deleteUserConfiguration", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserConfiguration", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "saveUserConfiguration", "userConfiguration", "(Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserConfigurationLocalRepositoryImpl implements UserConfigurationLocalRepository {
    private final AppDataBaseProvider dataBase;
    private final UserConfigurationDao userConfigurationDao;

    public UserConfigurationLocalRepositoryImpl(AppDataBaseProvider dataBase) {
        Intrinsics.checkNotNullParameter(dataBase, "dataBase");
        this.dataBase = dataBase;
        this.userConfigurationDao = dataBase.getDb().userConfigurationDao();
    }

    @Override // com.softlabs.data.UserConfigurationLocalRepository
    public Object getUserConfiguration(Continuation<? super UserConfigurationEntity> continuation) {
        return this.userConfigurationDao.getUserConfiguration(continuation);
    }

    @Override // com.softlabs.data.UserConfigurationLocalRepository
    public Object saveUserConfiguration(UserConfigurationEntity userConfigurationEntity, Continuation<? super Unit> continuation) {
        Object userConfiguration = this.userConfigurationDao.setUserConfiguration(userConfigurationEntity, continuation);
        return userConfiguration == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? userConfiguration : Unit.INSTANCE;
    }

    @Override // com.softlabs.data.UserConfigurationLocalRepository
    public Object deleteUserConfiguration(Continuation<? super Unit> continuation) {
        Object deleteUserConfiguration = this.userConfigurationDao.deleteUserConfiguration(continuation);
        return deleteUserConfiguration == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteUserConfiguration : Unit.INSTANCE;
    }
}
