package com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote;

import com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager;
import com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadVipCasinoWidgetUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainRemote/LoadVipCasinoWidgetUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainRemote/LoadVipCasinoWidgetUseCase;", "vipWidgetRepository", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetRepository;", "vipWidgetManager", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;", "(Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetRepository;Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;)V", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadVipCasinoWidgetUseCaseImpl implements LoadVipCasinoWidgetUseCase {
    public static final int $stable = 0;
    private final VipWidgetManager vipWidgetManager;
    private final VipWidgetRepository vipWidgetRepository;

    public LoadVipCasinoWidgetUseCaseImpl(VipWidgetRepository vipWidgetRepository, VipWidgetManager vipWidgetManager) {
        Intrinsics.checkNotNullParameter(vipWidgetRepository, "vipWidgetRepository");
        Intrinsics.checkNotNullParameter(vipWidgetManager, "vipWidgetManager");
        this.vipWidgetRepository = vipWidgetRepository;
        this.vipWidgetManager = vipWidgetManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r5 = r6 instanceof com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl$execute$1
            if (r5 == 0) goto L14
            r5 = r6
            com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl$execute$1 r5 = (com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl$execute$1) r5
            int r0 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r6 = r5.label
            int r6 = r6 - r1
            r5.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl$execute$1 r5 = new com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl$execute$1
            r5.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            java.lang.Object r1 = r5.L$0
            com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl r1 = (com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetRepository r6 = r4.vipWidgetRepository
            r5.L$0 = r4
            r5.label = r3
            java.lang.String r1 = "CASINO"
            java.lang.Object r6 = r6.getVipWidgetRemote(r1, r5)
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r1 = r4
        L50:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r3 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r3 == 0) goto L6f
            com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager r1 = r1.vipWidgetManager
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.softlabs.network.model.response.vipWidget.VipWidgetResponse r6 = (com.softlabs.network.model.response.vipWidget.VipWidgetResponse) r6
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            java.lang.Object r5 = r1.emitVipCasinoModel(r6, r5)
            if (r5 != r0) goto L6c
            return r0
        L6c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6f:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L7e
            com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState$Error r5 = new com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState$Error
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r6)
        L7e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipCasinoWidgetUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
