package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.socket.domain.model.payload.EventChangedPayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl$subscribeEventChanged$1", f = "EventsRepositoryImpl.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EventsRepositoryImpl$subscribeEventChanged$1 extends SuspendLambda implements Function2<EventChangedPayload, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<EventListDomainData.Outcome, Boolean, Unit> $outcomeClick;
    int label;
    final /* synthetic */ EventsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EventsRepositoryImpl$subscribeEventChanged$1(EventsRepositoryImpl eventsRepositoryImpl, Function2<? super EventListDomainData.Outcome, ? super Boolean, Unit> function2, Continuation<? super EventsRepositoryImpl$subscribeEventChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = eventsRepositoryImpl;
        this.$outcomeClick = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventsRepositoryImpl$subscribeEventChanged$1(this.this$0, this.$outcomeClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EventChangedPayload eventChangedPayload, Continuation<? super Unit> continuation) {
        return ((EventsRepositoryImpl$subscribeEventChanged$1) create(eventChangedPayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EventListRequestData eventListRequestData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            eventListRequestData = this.this$0.lastRequestData;
            if (eventListRequestData != null) {
                EventsRepositoryImpl eventsRepositoryImpl = this.this$0;
                Function2<EventListDomainData.Outcome, Boolean, Unit> function2 = this.$outcomeClick;
                this.label = 1;
                if (eventsRepositoryImpl.getEvents(eventListRequestData, false, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
