package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.features.fullEvent.domain.MapToDomainKt;
import com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueUseCase;
import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullLeagueViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueViewModel$subscribeOnOutright$1", f = "FullLeagueViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullLeagueViewModel$subscribeOnOutright$1 extends SuspendLambda implements Function2<OddsChangePayload, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullLeagueViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueViewModel$subscribeOnOutright$1(FullLeagueViewModel fullLeagueViewModel, Continuation<? super FullLeagueViewModel$subscribeOnOutright$1> continuation) {
        super(2, continuation);
        this.this$0 = fullLeagueViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullLeagueViewModel$subscribeOnOutright$1 fullLeagueViewModel$subscribeOnOutright$1 = new FullLeagueViewModel$subscribeOnOutright$1(this.this$0, continuation);
        fullLeagueViewModel$subscribeOnOutright$1.L$0 = obj;
        return fullLeagueViewModel$subscribeOnOutright$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OddsChangePayload oddsChangePayload, Continuation<? super Unit> continuation) {
        return ((FullLeagueViewModel$subscribeOnOutright$1) create(oddsChangePayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FullLeagueUseCase fullLeagueUseCase;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OddsChangePayload oddsChangePayload = (OddsChangePayload) this.L$0;
            fullLeagueUseCase = this.this$0.fullLeagueUseCase;
            fullLeagueUseCase.updateOdds(oddsChangePayload.getEventId(), MapToDomainKt.toFullEventMarketList(oddsChangePayload.getOdds()), oddsChangePayload.getEventType());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
