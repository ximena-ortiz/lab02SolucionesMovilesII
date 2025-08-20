package com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote;

import com.softlabs.bet20.architecture.features.start.registration.data.RegistrationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadRegistrationConfigUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCase;", "registrationRepository", "Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationRepository;", "(Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationRepository;)V", "execute", "Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "input", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCaseImpl$ConfigParams;", "(Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCaseImpl$ConfigParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ConfigParams", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadRegistrationConfigUseCaseImpl implements LoadRegistrationConfigUseCase {
    public static final int $stable = 8;
    private final RegistrationRepository registrationRepository;

    public LoadRegistrationConfigUseCaseImpl(RegistrationRepository registrationRepository) {
        Intrinsics.checkNotNullParameter(registrationRepository, "registrationRepository");
        this.registrationRepository = registrationRepository;
    }

    /* compiled from: LoadRegistrationConfigUseCaseImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCaseImpl$ConfigParams;", "", "provider", "", "fromGooglePlay", "", "(Ljava/lang/Integer;Z)V", "getFromGooglePlay", "()Z", "getProvider", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCaseImpl$ConfigParams;", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ConfigParams {
        public static final int $stable = 0;
        private final boolean fromGooglePlay;
        private final Integer provider;

        public static /* synthetic */ ConfigParams copy$default(ConfigParams configParams, Integer num, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                num = configParams.provider;
            }
            if ((i & 2) != 0) {
                z = configParams.fromGooglePlay;
            }
            return configParams.copy(num, z);
        }

        public final Integer component1() {
            return this.provider;
        }

        public final boolean component2() {
            return this.fromGooglePlay;
        }

        public final ConfigParams copy(Integer num, boolean z) {
            return new ConfigParams(num, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConfigParams) {
                ConfigParams configParams = (ConfigParams) obj;
                return Intrinsics.areEqual(this.provider, configParams.provider) && this.fromGooglePlay == configParams.fromGooglePlay;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            Integer num = this.provider;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            boolean z = this.fromGooglePlay;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode + i;
        }

        public String toString() {
            Integer num = this.provider;
            boolean z = this.fromGooglePlay;
            return "ConfigParams(provider=" + num + ", fromGooglePlay=" + z + ")";
        }

        public ConfigParams(Integer num, boolean z) {
            this.provider = num;
            this.fromGooglePlay = z;
        }

        public final Integer getProvider() {
            return this.provider;
        }

        public final boolean getFromGooglePlay() {
            return this.fromGooglePlay;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl.ConfigParams r6, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$execute$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$ConfigParams r6 = (com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl.ConfigParams) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.start.registration.data.RegistrationRepository r7 = r5.registrationRepository
            java.lang.Integer r2 = r6.getProvider()
            boolean r4 = r6.getFromGooglePlay()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.loadRegistrationConfigurations(r2, r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.softlabs.network.retrofit.ApiResult r7 = (com.softlabs.network.retrofit.ApiResult) r7
            boolean r0 = r7 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto L65
            com.softlabs.network.retrofit.ApiResult$Success r7 = (com.softlabs.network.retrofit.ApiResult.Success) r7
            java.lang.Object r7 = r7.getValue()
            com.softlabs.network.model.response.configurations.ConfigRegistrationChild r7 = (com.softlabs.network.model.response.configurations.ConfigRegistrationChild) r7
            java.lang.Integer r6 = r6.getProvider()
            com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration r6 = com.softlabs.bet20.architecture.features.start.registration.domain.MapToPresentationKt.mapConfigRegistrationChildToInternalRegistrationConfiguration(r7, r6)
            goto L6a
        L65:
            boolean r6 = r7 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r6 == 0) goto L6b
            r6 = 0
        L6a:
            return r6
        L6b:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl.execute(com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl$ConfigParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
