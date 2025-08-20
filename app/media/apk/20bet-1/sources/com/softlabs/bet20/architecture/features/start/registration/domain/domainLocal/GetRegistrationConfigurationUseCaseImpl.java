package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.softlabs.bet20.architecture.features.start.registration.data.RegistrationConfigurationCache;
import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetRegistrationConfigurationUseCaseImpl.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/GetRegistrationConfigurationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/GetRegistrationConfigurationUseCase;", "registrationConfigurationCache", "Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationConfigurationCache;", "loadRegistrationConfigUseCase", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCase;", "(Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationConfigurationCache;Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainRemote/LoadRegistrationConfigUseCase;)V", "execute", "Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "input", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/GetRegistrationConfigurationUseCaseImpl$RegConfigParams;", "(Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/GetRegistrationConfigurationUseCaseImpl$RegConfigParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RegConfigParams", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetRegistrationConfigurationUseCaseImpl implements GetRegistrationConfigurationUseCase {
    public static final int $stable = 0;
    private final LoadRegistrationConfigUseCase loadRegistrationConfigUseCase;
    private final RegistrationConfigurationCache registrationConfigurationCache;

    public GetRegistrationConfigurationUseCaseImpl(RegistrationConfigurationCache registrationConfigurationCache, LoadRegistrationConfigUseCase loadRegistrationConfigUseCase) {
        Intrinsics.checkNotNullParameter(registrationConfigurationCache, "registrationConfigurationCache");
        Intrinsics.checkNotNullParameter(loadRegistrationConfigUseCase, "loadRegistrationConfigUseCase");
        this.registrationConfigurationCache = registrationConfigurationCache;
        this.loadRegistrationConfigUseCase = loadRegistrationConfigUseCase;
    }

    /* compiled from: GetRegistrationConfigurationUseCaseImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/GetRegistrationConfigurationUseCaseImpl$RegConfigParams;", "", "type", "", "fromGooglePlay", "", "(IZ)V", "getFromGooglePlay", "()Z", "getType", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class RegConfigParams {
        public static final int $stable = 0;
        private final boolean fromGooglePlay;
        private final int type;

        public static /* synthetic */ RegConfigParams copy$default(RegConfigParams regConfigParams, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = regConfigParams.type;
            }
            if ((i2 & 2) != 0) {
                z = regConfigParams.fromGooglePlay;
            }
            return regConfigParams.copy(i, z);
        }

        public final int component1() {
            return this.type;
        }

        public final boolean component2() {
            return this.fromGooglePlay;
        }

        public final RegConfigParams copy(int i, boolean z) {
            return new RegConfigParams(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RegConfigParams) {
                RegConfigParams regConfigParams = (RegConfigParams) obj;
                return this.type == regConfigParams.type && this.fromGooglePlay == regConfigParams.fromGooglePlay;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int i = this.type * 31;
            boolean z = this.fromGooglePlay;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            return i + i2;
        }

        public String toString() {
            int i = this.type;
            boolean z = this.fromGooglePlay;
            return "RegConfigParams(type=" + i + ", fromGooglePlay=" + z + ")";
        }

        public RegConfigParams(int i, boolean z) {
            this.type = i;
            this.fromGooglePlay = z;
        }

        public final int getType() {
            return this.type;
        }

        public final boolean getFromGooglePlay() {
            return this.fromGooglePlay;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0117 A[PHI: r10 
      PHI: (r10v16 java.lang.Object) = (r10v15 java.lang.Object), (r10v1 java.lang.Object) binds: [B:44:0x0114, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl.RegConfigParams r9, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration> r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl.execute(com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl$RegConfigParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
