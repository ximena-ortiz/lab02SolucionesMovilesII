package com.softlabs.data;

import com.softlabs.database.AppDataBaseProvider;
import com.softlabs.database.entities.RegistrationIpData;
import com.softlabs.database.entities.RegistrationIpDataDao;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserRegistrationIpDataLocalRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/data/UserRegistrationIpDataLocalRepository;", "", "dataBase", "Lcom/softlabs/database/AppDataBaseProvider;", "(Lcom/softlabs/database/AppDataBaseProvider;)V", "registrationIpDataDao", "Lcom/softlabs/database/entities/RegistrationIpDataDao;", "getRegistrationIpData", "Lcom/softlabs/database/entities/RegistrationIpData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveRegistrationIpData", "", "registrationIpData", "(Lcom/softlabs/database/entities/RegistrationIpData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserRegistrationIpDataLocalRepository {
    private final AppDataBaseProvider dataBase;
    private final RegistrationIpDataDao registrationIpDataDao;

    public UserRegistrationIpDataLocalRepository(AppDataBaseProvider dataBase) {
        Intrinsics.checkNotNullParameter(dataBase, "dataBase");
        this.dataBase = dataBase;
        this.registrationIpDataDao = dataBase.getDb().registrationIpDataDao();
    }

    public final Object getRegistrationIpData(Continuation<? super RegistrationIpData> continuation) {
        return RegistrationIpDataDao.DefaultImpls.getIpData$default(this.registrationIpDataDao, 0L, continuation, 1, null);
    }

    public final Object saveRegistrationIpData(RegistrationIpData registrationIpData, Continuation<? super Unit> continuation) {
        Object ipData = this.registrationIpDataDao.setIpData(registrationIpData, continuation);
        return ipData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? ipData : Unit.INSTANCE;
    }
}
