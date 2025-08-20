package com.softlabs.bet20.architecture.features.fullEvent.domain;

import com.softlabs.socket.domain.model.payload.EventStatusData;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/EventStatusData;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase$subscribeOnEvents$3", f = "FullEventUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventUseCase$subscribeOnEvents$3 extends SuspendLambda implements Function2<EventStatusData, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$subscribeOnEvents$3(FullEventUseCase fullEventUseCase, Continuation<? super FullEventUseCase$subscribeOnEvents$3> continuation) {
        super(2, continuation);
        this.this$0 = fullEventUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullEventUseCase$subscribeOnEvents$3 fullEventUseCase$subscribeOnEvents$3 = new FullEventUseCase$subscribeOnEvents$3(this.this$0, continuation);
        fullEventUseCase$subscribeOnEvents$3.L$0 = obj;
        return fullEventUseCase$subscribeOnEvents$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EventStatusData eventStatusData, Continuation<? super Unit> continuation) {
        return ((FullEventUseCase$subscribeOnEvents$3) create(eventStatusData, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventStatusData eventStatusData = (EventStatusData) this.L$0;
            this.this$0.eventStatusChanged(eventStatusData.getEventId(), eventStatusData.getEventStatus(), eventStatusData.getEventType());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
