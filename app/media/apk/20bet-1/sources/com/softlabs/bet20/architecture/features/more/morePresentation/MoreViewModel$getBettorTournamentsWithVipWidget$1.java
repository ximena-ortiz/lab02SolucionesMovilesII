package com.softlabs.bet20.architecture.features.more.morePresentation;

import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MoreViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel$getBettorTournamentsWithVipWidget$1", f = "MoreViewModel.kt", i = {1}, l = {111, 126, 128}, m = "invokeSuspend", n = {"bettorTournamentsWithVipWidget"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class MoreViewModel$getBettorTournamentsWithVipWidget$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActiveTournamentsResponse $activeTournamentsResponse;
    Object L$0;
    int label;
    final /* synthetic */ MoreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreViewModel$getBettorTournamentsWithVipWidget$1(MoreViewModel moreViewModel, ActiveTournamentsResponse activeTournamentsResponse, Continuation<? super MoreViewModel$getBettorTournamentsWithVipWidget$1> continuation) {
        super(2, continuation);
        this.this$0 = moreViewModel;
        this.$activeTournamentsResponse = activeTournamentsResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MoreViewModel$getBettorTournamentsWithVipWidget$1(this.this$0, this.$activeTournamentsResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MoreViewModel$getBettorTournamentsWithVipWidget$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc9
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            java.lang.Object r1 = r7.L$0
            com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState r1 = (com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto Laf
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L42
        L2b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel r8 = r7.this$0
            com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote.GetBettorTournamentsWithVipWidgetUseCase r8 = com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel.access$getGetBettorTournamentsWithVipWidgetUseCase$p(r8)
            com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse r1 = r7.$activeTournamentsResponse
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            java.lang.Object r8 = r8.execute(r1, r5)
            if (r8 != r0) goto L42
            return r0
        L42:
            r1 = r8
            com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState r1 = (com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState) r1
            boolean r8 = r1 instanceof com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState.BannerSuccess
            if (r8 == 0) goto L97
            r8 = r1
            com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState$BannerSuccess r8 = (com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState.BannerSuccess) r8
            java.util.List r8 = r8.getViewPagerPresentationModelList()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r8 = r8.iterator()
        L5d:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L6f
            java.lang.Object r5 = r8.next()
            boolean r6 = r5 instanceof com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model.ViewPagerPresentationModel.BettersTournamentsPresentationModel
            if (r6 == 0) goto L5d
            r4.add(r5)
            goto L5d
        L6f:
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.Iterator r4 = r4.iterator()
        L7e:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L94
            java.lang.Object r5 = r4.next()
            com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model.ViewPagerPresentationModel$BettersTournamentsPresentationModel r5 = (com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model.ViewPagerPresentationModel.BettersTournamentsPresentationModel) r5
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel r5 = r5.getTournament()
            if (r5 == 0) goto L7e
            r8.add(r5)
            goto L7e
        L94:
            java.util.List r8 = (java.util.List) r8
            goto L9b
        L97:
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L9b:
            com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel r4 = r7.this$0
            com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheUseCase r4 = com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel.access$getBettorTournamentsUpdateCacheUseCase$p(r4)
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r4.execute(r8, r5)
            if (r8 != r0) goto Laf
            return r0
        Laf:
            com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel r8 = r7.this$0
            androidx.lifecycle.MutableLiveData r8 = r8.getMoreScreenPresentationState()
            r8.postValue(r1)
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r1 = 0
            r7.L$0 = r1
            r7.label = r2
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r1, r8)
            if (r8 != r0) goto Lc9
            return r0
        Lc9:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.morePresentation.MoreViewModel$getBettorTournamentsWithVipWidget$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
