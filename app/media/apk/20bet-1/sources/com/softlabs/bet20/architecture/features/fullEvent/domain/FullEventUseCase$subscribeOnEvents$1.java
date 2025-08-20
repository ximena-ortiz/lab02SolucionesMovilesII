package com.softlabs.bet20.architecture.features.fullEvent.domain;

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
/* compiled from: FullEventUseCase.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase$subscribeOnEvents$1", f = "FullEventUseCase.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventUseCase$subscribeOnEvents$1 extends SuspendLambda implements Function2<OddsChangePayload, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $eventId;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$subscribeOnEvents$1(FullEventUseCase fullEventUseCase, long j, Continuation<? super FullEventUseCase$subscribeOnEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = fullEventUseCase;
        this.$eventId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullEventUseCase$subscribeOnEvents$1 fullEventUseCase$subscribeOnEvents$1 = new FullEventUseCase$subscribeOnEvents$1(this.this$0, this.$eventId, continuation);
        fullEventUseCase$subscribeOnEvents$1.L$0 = obj;
        return fullEventUseCase$subscribeOnEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OddsChangePayload oddsChangePayload, Continuation<? super Unit> continuation) {
        return ((FullEventUseCase$subscribeOnEvents$1) create(oddsChangePayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateOdds;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OddsChangePayload oddsChangePayload = (OddsChangePayload) this.L$0;
            this.label = 1;
            updateOdds = this.this$0.updateOdds(this.$eventId, MapToDomainKt.toFullEventMarketList(oddsChangePayload.getOdds()), oddsChangePayload.getEventType(), this);
            if (updateOdds == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
