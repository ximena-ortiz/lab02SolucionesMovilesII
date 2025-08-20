package com.softlabs.userinfo.domain.ipData.domain;

import com.softlabs.database.entities.PromoBlockers;
import com.softlabs.database.entities.RegistrationIpData;
import com.softlabs.domain.promoBlockers.SavePromoBlockersUseCase;
import com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCase;
import com.softlabs.network.model.response.userInfo.IPData;
import com.softlabs.network.model.response.userInfo.InternalCountry;
import com.softlabs.userinfo.domain.common.data.IpDataRemoteRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadIpDataUseCase.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e*\u0004\u0018\u00010\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u0011*\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/userinfo/domain/ipData/domain/LoadIpDataUseCaseImpl;", "Lcom/softlabs/userinfo/domain/ipData/domain/LoadIpDataUseCase;", "savePromoBlockersUseCase", "Lcom/softlabs/domain/promoBlockers/SavePromoBlockersUseCase;", "saveRegistrationIpDataUseCase", "Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCase;", "remoteRepository", "Lcom/softlabs/userinfo/domain/common/data/IpDataRemoteRepository;", "(Lcom/softlabs/domain/promoBlockers/SavePromoBlockersUseCase;Lcom/softlabs/domain/registrationIpData/SaveRegistrationIpDataUseCase;Lcom/softlabs/userinfo/domain/common/data/IpDataRemoteRepository;)V", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toPromoBlockersModel", "Lcom/softlabs/database/entities/PromoBlockers;", "Lcom/softlabs/network/model/response/userInfo/IPData;", "toRegistrationIpDataModel", "Lcom/softlabs/database/entities/RegistrationIpData;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadIpDataUseCaseImpl implements LoadIpDataUseCase {
    private final IpDataRemoteRepository remoteRepository;
    private final SavePromoBlockersUseCase savePromoBlockersUseCase;
    private final SaveRegistrationIpDataUseCase saveRegistrationIpDataUseCase;

    public LoadIpDataUseCaseImpl(SavePromoBlockersUseCase savePromoBlockersUseCase, SaveRegistrationIpDataUseCase saveRegistrationIpDataUseCase, IpDataRemoteRepository remoteRepository) {
        Intrinsics.checkNotNullParameter(savePromoBlockersUseCase, "savePromoBlockersUseCase");
        Intrinsics.checkNotNullParameter(saveRegistrationIpDataUseCase, "saveRegistrationIpDataUseCase");
        Intrinsics.checkNotNullParameter(remoteRepository, "remoteRepository");
        this.savePromoBlockersUseCase = savePromoBlockersUseCase;
        this.saveRegistrationIpDataUseCase = saveRegistrationIpDataUseCase;
        this.remoteRepository = remoteRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[RETURN] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r8 = r9 instanceof com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl$execute$1
            if (r8 == 0) goto L14
            r8 = r9
            com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl$execute$1 r8 = (com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl$execute$1) r8
            int r0 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r9 = r8.label
            int r9 = r9 - r1
            r8.label = r9
            goto L19
        L14:
            com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl$execute$1 r8 = new com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl$execute$1
            r8.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r8.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L4d
            if (r1 == r4) goto L45
            if (r1 == r3) goto L39
            if (r1 != r2) goto L31
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9a
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            java.lang.Object r1 = r8.L$1
            com.softlabs.network.model.response.userInfo.IPData r1 = (com.softlabs.network.model.response.userInfo.IPData) r1
            java.lang.Object r3 = r8.L$0
            com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl r3 = (com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl) r3
            kotlin.ResultKt.throwOnFailure(r9)
            goto L87
        L45:
            java.lang.Object r1 = r8.L$0
            com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl r1 = (com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5e
        L4d:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.userinfo.domain.common.data.IpDataRemoteRepository r9 = r7.remoteRepository
            r8.L$0 = r7
            r8.label = r4
            java.lang.Object r9 = r9.getIpData(r8)
            if (r9 != r0) goto L5d
            return r0
        L5d:
            r1 = r7
        L5e:
            com.softlabs.network.retrofit.ApiResult r9 = (com.softlabs.network.retrofit.ApiResult) r9
            boolean r4 = r9 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r4 == 0) goto L6d
            com.softlabs.network.retrofit.ApiResult$Success r9 = (com.softlabs.network.retrofit.ApiResult.Success) r9
            java.lang.Object r9 = r9.getValue()
            com.softlabs.network.model.response.userInfo.IPData r9 = (com.softlabs.network.model.response.userInfo.IPData) r9
            goto L72
        L6d:
            boolean r9 = r9 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r9 == 0) goto L9d
            r9 = r5
        L72:
            com.softlabs.domain.promoBlockers.SavePromoBlockersUseCase r4 = r1.savePromoBlockersUseCase
            com.softlabs.database.entities.PromoBlockers r6 = r1.toPromoBlockersModel(r9)
            r8.L$0 = r1
            r8.L$1 = r9
            r8.label = r3
            java.lang.Object r3 = r4.execute(r6, r8)
            if (r3 != r0) goto L85
            return r0
        L85:
            r3 = r1
            r1 = r9
        L87:
            com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCase r9 = r3.saveRegistrationIpDataUseCase
            com.softlabs.database.entities.RegistrationIpData r1 = r3.toRegistrationIpDataModel(r1)
            r8.L$0 = r5
            r8.L$1 = r5
            r8.label = r2
            java.lang.Object r8 = r9.execute(r1, r8)
            if (r8 != r0) goto L9a
            return r0
        L9a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L9d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PromoBlockers toPromoBlockersModel(IPData iPData) {
        InternalCountry internalCountry;
        InternalCountry internalCountry2;
        InternalCountry internalCountry3;
        return new PromoBlockers(0L, (iPData == null || (internalCountry3 = iPData.getInternalCountry()) == null) ? true : internalCountry3.isBlockedCasino(), (iPData == null || (internalCountry2 = iPData.getInternalCountry()) == null) ? false : internalCountry2.isBlockedPromotions(), (iPData == null || (internalCountry = iPData.getInternalCountry()) == null) ? false : internalCountry.isBlockedVip(), 1, null);
    }

    private final RegistrationIpData toRegistrationIpDataModel(IPData iPData) {
        boolean z;
        InternalCountry internalCountry;
        InternalCountry internalCountry2;
        String str = (iPData == null || (str = iPData.getCountryCode()) == null) ? "" : "";
        String str2 = (iPData == null || (str2 = iPData.getCountryName()) == null) ? "" : "";
        String str3 = (iPData == null || (str3 = iPData.getCountryCallingCode()) == null) ? "" : "";
        String str4 = (iPData == null || (str4 = iPData.getCurrency()) == null) ? "" : "";
        boolean isBlockedCasino = (iPData == null || (internalCountry2 = iPData.getInternalCountry()) == null) ? false : internalCountry2.isBlockedCasino();
        String str5 = (iPData == null || (str5 = iPData.getCountryCodeIso3()) == null) ? "" : "";
        if (((iPData == null || (internalCountry = iPData.getInternalCountry()) == null) ? 0 : internalCountry.getBlocked()) == 0) {
            if (!(iPData != null ? iPData.getProvinceBlocked() : false)) {
                z = false;
                return new RegistrationIpData(0L, str, str2, str3, str4, isBlockedCasino, str5, z, 1, null);
            }
        }
        z = true;
        return new RegistrationIpData(0L, str, str2, str3, str4, isBlockedCasino, str5, z, 1, null);
    }
}
