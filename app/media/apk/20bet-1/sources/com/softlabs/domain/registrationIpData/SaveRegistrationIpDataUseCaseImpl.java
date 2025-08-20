package com.softlabs.domain.registrationIpData;

import com.softlabs.data.UserRegistrationIpDataLocalRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveRegistrationIpDataUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCaseImpl;", "Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCase;", "userRegistrationIpDataLocalRepository", "Lcom/softlabs/data/UserRegistrationIpDataLocalRepository;", "(Lcom/softlabs/data/UserRegistrationIpDataLocalRepository;)V", "execute", "", "input", "Lcom/softlabs/database/entities/RegistrationIpData;", "(Lcom/softlabs/database/entities/RegistrationIpData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveRegistrationIpDataUseCaseImpl implements SaveRegistrationIpDataUseCase {
    private final UserRegistrationIpDataLocalRepository userRegistrationIpDataLocalRepository;

    public SaveRegistrationIpDataUseCaseImpl(UserRegistrationIpDataLocalRepository userRegistrationIpDataLocalRepository) {
        Intrinsics.checkNotNullParameter(userRegistrationIpDataLocalRepository, "userRegistrationIpDataLocalRepository");
        this.userRegistrationIpDataLocalRepository = userRegistrationIpDataLocalRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.database.entities.RegistrationIpData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl$execute$1 r0 = (com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl$execute$1 r0 = new com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.data.UserRegistrationIpDataLocalRepository r6 = r4.userRegistrationIpDataLocalRepository
            r0.label = r3
            java.lang.Object r5 = r6.saveRegistrationIpData(r5, r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl.execute(com.softlabs.database.entities.RegistrationIpData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
