package com.softlabs.domain.registrationIpData;

import com.softlabs.core.domain.UseCase;
import com.softlabs.data.UserRegistrationIpDataLocalRepository;
import com.softlabs.database.entities.RegistrationIpData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetRegistrationIpDataUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/domain/registrationIpData/GetRegistrationIpDataUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/database/entities/RegistrationIpData;", "userRegistrationIpDataLocalRepository", "Lcom/softlabs/data/UserRegistrationIpDataLocalRepository;", "(Lcom/softlabs/data/UserRegistrationIpDataLocalRepository;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetRegistrationIpDataUseCase implements UseCase<Unit, RegistrationIpData> {
    private final UserRegistrationIpDataLocalRepository userRegistrationIpDataLocalRepository;

    public GetRegistrationIpDataUseCase(UserRegistrationIpDataLocalRepository userRegistrationIpDataLocalRepository) {
        Intrinsics.checkNotNullParameter(userRegistrationIpDataLocalRepository, "userRegistrationIpDataLocalRepository");
        this.userRegistrationIpDataLocalRepository = userRegistrationIpDataLocalRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super RegistrationIpData> continuation) {
        return this.userRegistrationIpDataLocalRepository.getRegistrationIpData(continuation);
    }
}
