package com.softlabs.domain.registrationIpData;

import com.softlabs.database.entities.RegistrationIpData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationIpDataManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManagerImpl;", "Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;", "saveRegistrationIpDataUseCase", "Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCase;", "getRegistrationIpDataUseCase", "Lcom/softlabs/domain/registrationIpData/GetRegistrationIpDataUseCase;", "(Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCase;Lcom/softlabs/domain/registrationIpData/GetRegistrationIpDataUseCase;)V", "getRegistrationIpData", "Lcom/softlabs/database/entities/RegistrationIpData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveRegistrationIpData", "", "registrationIpData", "(Lcom/softlabs/database/entities/RegistrationIpData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationIpDataManagerImpl implements RegistrationIpDataManager {
    private final GetRegistrationIpDataUseCase getRegistrationIpDataUseCase;
    private final SaveRegistrationIpDataUseCase saveRegistrationIpDataUseCase;

    public RegistrationIpDataManagerImpl(SaveRegistrationIpDataUseCase saveRegistrationIpDataUseCase, GetRegistrationIpDataUseCase getRegistrationIpDataUseCase) {
        Intrinsics.checkNotNullParameter(saveRegistrationIpDataUseCase, "saveRegistrationIpDataUseCase");
        Intrinsics.checkNotNullParameter(getRegistrationIpDataUseCase, "getRegistrationIpDataUseCase");
        this.saveRegistrationIpDataUseCase = saveRegistrationIpDataUseCase;
        this.getRegistrationIpDataUseCase = getRegistrationIpDataUseCase;
    }

    @Override // com.softlabs.domain.registrationIpData.RegistrationIpDataManager
    public Object getRegistrationIpData(Continuation<? super RegistrationIpData> continuation) {
        return this.getRegistrationIpDataUseCase.execute((GetRegistrationIpDataUseCase) Unit.INSTANCE, (Continuation) continuation);
    }

    @Override // com.softlabs.domain.registrationIpData.RegistrationIpDataManager
    public Object saveRegistrationIpData(RegistrationIpData registrationIpData, Continuation<? super Unit> continuation) {
        Object execute = this.saveRegistrationIpDataUseCase.execute(registrationIpData, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
