package com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal;

import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetVipCasinoUseCaseImpl.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipCasinoUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipCasinoUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "userCurrencyCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "(Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;)V", "execute", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipCasinoWidgetData;", "input", "Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "(Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetVipCasinoUseCaseImpl implements GetVipCasinoUseCase {
    public static final int $stable = 8;
    private final ResourceProvider resourceProvider;
    private final UserCurrencyCodeManager userCurrencyCodeManager;

    public GetVipCasinoUseCaseImpl(ResourceProvider resourceProvider, UserCurrencyCodeManager userCurrencyCodeManager) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(userCurrencyCodeManager, "userCurrencyCodeManager");
        this.resourceProvider = resourceProvider;
        this.userCurrencyCodeManager = userCurrencyCodeManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.network.model.response.vipWidget.VipWidgetResponse r6, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipCasinoWidgetData> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl$execute$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.L$1
            com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider r6 = (com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider) r6
            java.lang.Object r0 = r0.L$0
            com.softlabs.network.model.response.vipWidget.VipWidgetResponse r0 = (com.softlabs.network.model.response.vipWidget.VipWidgetResponse) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r4 = r7
            r7 = r6
            r6 = r0
            r0 = r4
            goto L52
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider r7 = r5.resourceProvider
            com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager r2 = r5.userCurrencyCodeManager
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r0 = r2.getUserCurrencyCode(r0)
            if (r0 != r1) goto L52
            return r1
        L52:
            java.lang.String r0 = (java.lang.String) r0
            com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipCasinoWidgetData r6 = com.softlabs.bet20.architecture.features.more.vipProgram.presentation.MapVipWidgetDataToPresentationKt.mapVipCasinoDataToPresentation(r6, r7, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal.GetVipCasinoUseCaseImpl.execute(com.softlabs.network.model.response.vipWidget.VipWidgetResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
