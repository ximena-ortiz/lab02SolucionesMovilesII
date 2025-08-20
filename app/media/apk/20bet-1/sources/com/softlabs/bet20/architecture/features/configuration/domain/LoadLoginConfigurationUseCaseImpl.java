package com.softlabs.bet20.architecture.features.configuration.domain;

import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.configuration.data.LoadLoginConfigurationRepository;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.domain.registrationIpData.RegistrationIpDataManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadLoginConfigurationUseCaseImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadLoginConfigurationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadLoginConfigurationUseCase;", "loadLoginConfigurationRepository", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoadLoginConfigurationRepository;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "registrationIpDataManager", "Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;", "(Lcom/softlabs/bet20/architecture/features/configuration/data/LoadLoginConfigurationRepository;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadLoginConfigurationUseCaseImpl implements LoadLoginConfigurationUseCase {
    public static final int $stable = 8;
    private final LoadLoginConfigurationRepository loadLoginConfigurationRepository;
    private final RegistrationIpDataManager registrationIpDataManager;
    private final ResourceProvider resourceProvider;

    public LoadLoginConfigurationUseCaseImpl(LoadLoginConfigurationRepository loadLoginConfigurationRepository, ResourceProvider resourceProvider, RegistrationIpDataManager registrationIpDataManager) {
        Intrinsics.checkNotNullParameter(loadLoginConfigurationRepository, "loadLoginConfigurationRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(registrationIpDataManager, "registrationIpDataManager");
        this.loadLoginConfigurationRepository = loadLoginConfigurationRepository;
        this.resourceProvider = resourceProvider;
        this.registrationIpDataManager = registrationIpDataManager;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super OperationStatus<? extends LoginConfigurationModel>> continuation) {
        return execute2(unit, (Continuation<? super OperationStatus<LoginConfigurationModel>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(kotlin.Unit r5, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel>> r6) {
        /*
            r4 = this;
            boolean r5 = r6 instanceof com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl$execute$1
            if (r5 == 0) goto L14
            r5 = r6
            com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl$execute$1 r5 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl$execute$1) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r6 = r5.label
            int r6 = r6 - r1
            r5.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl$execute$1 r5 = new com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl$execute$1
            r5.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L45
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r0 = r5.L$1
            com.softlabs.network.model.response.loginConfiguration.LoginConfigurationResponse r0 = (com.softlabs.network.model.response.loginConfiguration.LoginConfigurationResponse) r0
            java.lang.Object r5 = r5.L$0
            com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl r5 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L76
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            java.lang.Object r1 = r5.L$0
            com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl r1 = (com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L45:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.configuration.data.LoadLoginConfigurationRepository r6 = r4.loadLoginConfigurationRepository
            r5.L$0 = r4
            r5.label = r3
            java.lang.Object r6 = r6.loadLoginConfiguration(r5)
            if (r6 != r0) goto L55
            return r0
        L55:
            r1 = r4
        L56:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r3 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r3 == 0) goto L86
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.softlabs.network.model.response.loginConfiguration.LoginConfigurationResponse r6 = (com.softlabs.network.model.response.loginConfiguration.LoginConfigurationResponse) r6
            com.softlabs.domain.registrationIpData.RegistrationIpDataManager r3 = r1.registrationIpDataManager
            r5.L$0 = r1
            r5.L$1 = r6
            r5.label = r2
            java.lang.Object r5 = r3.getRegistrationIpData(r5)
            if (r5 != r0) goto L73
            return r0
        L73:
            r0 = r6
            r6 = r5
            r5 = r1
        L76:
            com.softlabs.database.entities.RegistrationIpData r6 = (com.softlabs.database.entities.RegistrationIpData) r6
            com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider r5 = r5.resourceProvider
            com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel r5 = com.softlabs.bet20.architecture.features.configuration.map.MapLoginConfigurationKt.mapLoginConfigurationModel(r0, r5, r6)
            com.softlabs.core.domain.OperationStatus$Success r6 = new com.softlabs.core.domain.OperationStatus$Success
            r6.<init>(r5)
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
            goto L98
        L86:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L99
            com.softlabs.core.domain.OperationStatus$Error r5 = new com.softlabs.core.domain.OperationStatus$Error
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r6)
            r6 = r5
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
        L98:
            return r6
        L99:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl.execute2(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
