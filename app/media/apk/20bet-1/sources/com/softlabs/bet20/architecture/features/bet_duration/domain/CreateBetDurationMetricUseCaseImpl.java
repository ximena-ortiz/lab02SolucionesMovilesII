package com.softlabs.bet20.architecture.features.bet_duration.domain;

import com.softlabs.domain.registrationIpData.RegistrationIpDataManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CreateBetDurationMetricUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_duration/domain/CreateBetDurationMetricUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/bet_duration/domain/CreateBetDurationMetricUseCase;", "registrationIpDataManager", "Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;", "(Lcom/softlabs/domain/registrationIpData/RegistrationIpDataManager;)V", "execute", "Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;", "input", "Lcom/softlabs/bet20/architecture/features/bet_duration/domain/BetDurationDTO;", "(Lcom/softlabs/bet20/architecture/features/bet_duration/domain/BetDurationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CreateBetDurationMetricUseCaseImpl implements CreateBetDurationMetricUseCase {
    public static final int $stable = 8;
    private final RegistrationIpDataManager registrationIpDataManager;

    public CreateBetDurationMetricUseCaseImpl(RegistrationIpDataManager registrationIpDataManager) {
        Intrinsics.checkNotNullParameter(registrationIpDataManager, "registrationIpDataManager");
        this.registrationIpDataManager = registrationIpDataManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.bet_duration.domain.BetDurationDTO r13, kotlin.coroutines.Continuation<? super com.softlabs.network.model.request.bet_duration.BetDurationRequestModel> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r14
            com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl$execute$1
            r0.<init>(r12, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r13 = r0.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.bet_duration.domain.BetDurationDTO r0 = (com.softlabs.bet20.architecture.features.bet_duration.domain.BetDurationDTO) r0
            kotlin.ResultKt.throwOnFailure(r14)
            r1 = r13
            r13 = r0
            goto L92
        L34:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3c:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.List r14 = r13.getBets()
            if (r14 == 0) goto L71
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            boolean r2 = r14 instanceof java.util.Collection
            r4 = 0
            if (r2 == 0) goto L56
            r2 = r14
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L56
            goto L72
        L56:
            java.util.Iterator r14 = r14.iterator()
        L5a:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L72
            java.lang.Object r2 = r14.next()
            com.softlabs.network.model.response.coupon.CouponBet r2 = (com.softlabs.network.model.response.coupon.CouponBet) r2
            java.lang.Integer r2 = r2.getRejectCode()
            if (r2 == 0) goto L6e
            r2 = r3
            goto L6f
        L6e:
            r2 = r4
        L6f:
            if (r2 == 0) goto L5a
        L71:
            r4 = r3
        L72:
            if (r4 != 0) goto L7b
            com.softlabs.network.model.request.bet_duration.BetDurationStatusOfBet r14 = com.softlabs.network.model.request.bet_duration.BetDurationStatusOfBet.ACCEPTED
            java.lang.String r14 = r14.getTitle()
            goto L81
        L7b:
            com.softlabs.network.model.request.bet_duration.BetDurationStatusOfBet r14 = com.softlabs.network.model.request.bet_duration.BetDurationStatusOfBet.REJECTED
            java.lang.String r14 = r14.getTitle()
        L81:
            com.softlabs.domain.registrationIpData.RegistrationIpDataManager r2 = r12.registrationIpDataManager
            r0.L$0 = r13
            r0.L$1 = r14
            r0.label = r3
            java.lang.Object r0 = r2.getRegistrationIpData(r0)
            if (r0 != r1) goto L90
            return r1
        L90:
            r1 = r14
            r14 = r0
        L92:
            com.softlabs.database.entities.RegistrationIpData r14 = (com.softlabs.database.entities.RegistrationIpData) r14
            if (r14 == 0) goto L9c
            java.lang.String r14 = r14.getCountryCodeIso3()
            if (r14 != 0) goto L9e
        L9c:
            java.lang.String r14 = ""
        L9e:
            r2 = r14
            com.softlabs.network.model.request.bet_duration.BetDurationRequestModel r14 = new com.softlabs.network.model.request.bet_duration.BetDurationRequestModel
            r8 = 0
            long r9 = r13.getTime()
            com.softlabs.network.model.request.bet_duration.BetDurationLabels r11 = new com.softlabs.network.model.request.bet_duration.BetDurationLabels
            java.lang.String r3 = r13.getSportIds()
            com.softlabs.network.model.request.bet_duration.BetDurationBetType r13 = r13.getBetType()
            java.lang.String r4 = r13.getTitle()
            r5 = 0
            r6 = 16
            r7 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13 = 1
            r0 = 0
            r3 = r14
            r4 = r8
            r5 = r9
            r7 = r11
            r8 = r13
            r9 = r0
            r3.<init>(r4, r5, r7, r8, r9)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.bet_duration.domain.CreateBetDurationMetricUseCaseImpl.execute(com.softlabs.bet20.architecture.features.bet_duration.domain.BetDurationDTO, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
