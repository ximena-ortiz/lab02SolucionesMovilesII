package com.softlabs.bet20.architecture.features.eventlist.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventListUseCase.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase$getEventList$3", f = "EventListUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EventListUseCase$getEventList$3 extends SuspendLambda implements Function2<EventState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EventListUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventListUseCase$getEventList$3(EventListUseCase eventListUseCase, Continuation<? super EventListUseCase$getEventList$3> continuation) {
        super(2, continuation);
        this.this$0 = eventListUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EventListUseCase$getEventList$3 eventListUseCase$getEventList$3 = new EventListUseCase$getEventList$3(this.this$0, continuation);
        eventListUseCase$getEventList$3.L$0 = obj;
        return eventListUseCase$getEventList$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EventState eventState, Continuation<? super Unit> continuation) {
        return ((EventListUseCase$getEventList$3) create(eventState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EventState eventState = (EventState) this.L$0;
        if (eventState != null) {
            this.this$0.getEventListStateFlow().setValue(eventState);
        }
        return Unit.INSTANCE;
    }
}
