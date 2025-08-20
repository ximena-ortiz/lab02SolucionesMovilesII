package com.softlabs.bet20.architecture.features.configuration.domain;

import com.softlabs.bet20.architecture.features.configuration.data.LoadConfigRepository;
import com.softlabs.domain.userConfiguration.UserConfigurationManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadConfigurationUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadConfigurationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadConfigurationUseCase;", "loadConfigRepository", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoadConfigRepository;", "userConfigurationManager", "Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;", "mapper", "Lcom/softlabs/bet20/architecture/features/configuration/domain/UserConfigurationMapper;", "(Lcom/softlabs/bet20/architecture/features/configuration/data/LoadConfigRepository;Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;Lcom/softlabs/bet20/architecture/features/configuration/domain/UserConfigurationMapper;)V", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadConfigurationUseCaseImpl implements LoadConfigurationUseCase {
    public static final int $stable = 8;
    private final LoadConfigRepository loadConfigRepository;
    private final UserConfigurationMapper mapper;
    private final UserConfigurationManager userConfigurationManager;

    public LoadConfigurationUseCaseImpl(LoadConfigRepository loadConfigRepository, UserConfigurationManager userConfigurationManager, UserConfigurationMapper mapper) {
        Intrinsics.checkNotNullParameter(loadConfigRepository, "loadConfigRepository");
        Intrinsics.checkNotNullParameter(userConfigurationManager, "userConfigurationManager");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.loadConfigRepository = loadConfigRepository;
        this.userConfigurationManager = userConfigurationManager;
        this.mapper = mapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r7 = r8 instanceof com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl$execute$1
            if (r7 == 0) goto L14
            r7 = r8
            com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl$execute$1 r7 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl$execute$1) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r8 = r7.label
            int r8 = r8 - r1
            r7.label = r8
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl$execute$1 r7 = new com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl$execute$1
            r7.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L50
            if (r1 == r5) goto L48
            if (r1 == r4) goto L40
            if (r1 == r3) goto L3c
            if (r1 != r2) goto L34
            kotlin.ResultKt.throwOnFailure(r8)
            goto Laa
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L90
        L40:
            java.lang.Object r1 = r7.L$0
            com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl r1 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L48:
            java.lang.Object r1 = r7.L$0
            com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl r1 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L50:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.domain.userConfiguration.UserConfigurationManager r8 = r6.userConfigurationManager
            r7.L$0 = r6
            r7.label = r5
            java.lang.Object r8 = r8.deleteUserConfiguration(r7)
            if (r8 != r0) goto L60
            return r0
        L60:
            r1 = r6
        L61:
            com.softlabs.bet20.architecture.features.configuration.data.LoadConfigRepository r8 = r1.loadConfigRepository
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = r8.loadConfiguration(r7)
            if (r8 != r0) goto L6e
            return r0
        L6e:
            com.softlabs.network.retrofit.ApiResult r8 = (com.softlabs.network.retrofit.ApiResult) r8
            boolean r4 = r8 instanceof com.softlabs.network.retrofit.ApiResult.Success
            r5 = 0
            if (r4 == 0) goto L93
            com.softlabs.domain.userConfiguration.UserConfigurationManager r2 = r1.userConfigurationManager
            com.softlabs.bet20.architecture.features.configuration.domain.UserConfigurationMapper r1 = r1.mapper
            com.softlabs.network.retrofit.ApiResult$Success r8 = (com.softlabs.network.retrofit.ApiResult.Success) r8
            java.lang.Object r8 = r8.getValue()
            com.softlabs.network.model.response.configurations.ConfigData r8 = (com.softlabs.network.model.response.configurations.ConfigData) r8
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r8 = r1.map(r8)
            r7.L$0 = r5
            r7.label = r3
            java.lang.Object r7 = r2.saveUserConfiguration(r8, r7)
            if (r7 != r0) goto L90
            return r0
        L90:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L93:
            boolean r8 = r8 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r8 == 0) goto Lad
            com.softlabs.domain.userConfiguration.UserConfigurationManager r8 = r1.userConfigurationManager
            com.softlabs.bet20.architecture.features.configuration.domain.UserConfigurationMapper r1 = r1.mapper
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r1 = r1.map(r5)
            r7.L$0 = r5
            r7.label = r2
            java.lang.Object r7 = r8.saveUserConfiguration(r1, r7)
            if (r7 != r0) goto Laa
            return r0
        Laa:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lad:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
