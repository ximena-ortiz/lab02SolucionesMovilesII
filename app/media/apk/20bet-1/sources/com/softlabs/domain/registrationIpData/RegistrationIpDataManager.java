package com.softlabs.domain.registrationIpData;

import com.softlabs.database.entities.RegistrationIpData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: RegistrationIpDataManager.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;", "", "getRegistrationIpData", "Lcom/softlabs/database/entities/RegistrationIpData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveRegistrationIpData", "", "registrationIpData", "(Lcom/softlabs/database/entities/RegistrationIpData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface RegistrationIpDataManager {
    Object getRegistrationIpData(Continuation<? super RegistrationIpData> continuation);

    Object saveRegistrationIpData(RegistrationIpData registrationIpData, Continuation<? super Unit> continuation);
}
