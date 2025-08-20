package com.softlabs.domain.userConfiguration;

import com.softlabs.data.UserConfigurationLocalRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetUserConfigurationUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/domain/userConfiguration/GetUserConfigurationUseCaseImpl;", "Lcom/softlabs/domain/userConfiguration/GetUserConfigurationUseCase;", "localRepository", "Lcom/softlabs/data/UserConfigurationLocalRepository;", "mapper", "Lcom/softlabs/domain/userConfiguration/UserConfigurationFromEntityMapper;", "(Lcom/softlabs/data/UserConfigurationLocalRepository;Lcom/softlabs/domain/userConfiguration/UserConfigurationFromEntityMapper;)V", "execute", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetUserConfigurationUseCaseImpl implements GetUserConfigurationUseCase {
    private final UserConfigurationLocalRepository localRepository;
    private final UserConfigurationFromEntityMapper mapper;

    public GetUserConfigurationUseCaseImpl(UserConfigurationLocalRepository localRepository, UserConfigurationFromEntityMapper mapper) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.localRepository = localRepository;
        this.mapper = mapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r5, kotlin.coroutines.Continuation<? super com.softlabs.database.entities.userConfiguration.UserConfigurationEntity> r6) {
        /*
            r4 = this;
            boolean r5 = r6 instanceof com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl$execute$1
            if (r5 == 0) goto L14
            r5 = r6
            com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl$execute$1 r5 = (com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl$execute$1) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r6 = r5.label
            int r6 = r6 - r1
            r5.label = r6
            goto L19
        L14:
            com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl$execute$1 r5 = new com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl$execute$1
            r5.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r5 = r5.L$0
            com.softlabs.domain.userConfiguration.UserConfigurationFromEntityMapper r5 = (com.softlabs.domain.userConfiguration.UserConfigurationFromEntityMapper) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.domain.userConfiguration.UserConfigurationFromEntityMapper r6 = r4.mapper
            com.softlabs.data.UserConfigurationLocalRepository r1 = r4.localRepository
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r5 = r1.getUserConfiguration(r5)
            if (r5 != r0) goto L48
            return r0
        L48:
            r3 = r6
            r6 = r5
            r5 = r3
        L4b:
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r6 = (com.softlabs.database.entities.userConfiguration.UserConfigurationEntity) r6
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r5 = r5.map(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
