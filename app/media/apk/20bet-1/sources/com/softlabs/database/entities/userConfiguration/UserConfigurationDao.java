package com.softlabs.database.entities.userConfiguration;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: UserConfigurationEntity.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/database/entities/userConfiguration/UserConfigurationDao;", "", "deleteUserConfiguration", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserConfiguration", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "setUserConfiguration", "", "preferences", "(Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserConfigurationDao {
    Object deleteUserConfiguration(Continuation<? super Unit> continuation);

    Object getUserConfiguration(Continuation<? super UserConfigurationEntity> continuation);

    Object setUserConfiguration(UserConfigurationEntity userConfigurationEntity, Continuation<? super Long> continuation);
}
