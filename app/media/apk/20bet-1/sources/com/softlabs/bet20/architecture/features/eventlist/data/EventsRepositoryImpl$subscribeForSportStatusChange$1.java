package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl$subscribeForSportStatusChange$1", f = "EventsRepositoryImpl.kt", i = {}, l = {216, 216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EventsRepositoryImpl$subscribeForSportStatusChange$1 extends SuspendLambda implements Function2<SportStatusChangedPayload, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $eventId;
    final /* synthetic */ int $eventType;
    final /* synthetic */ Function2<EventListDomainData.Outcome, Boolean, Unit> $outcomeClick;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EventsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EventsRepositoryImpl$subscribeForSportStatusChange$1(EventsRepositoryImpl eventsRepositoryImpl, long j, int i, Function2<? super EventListDomainData.Outcome, ? super Boolean, Unit> function2, Continuation<? super EventsRepositoryImpl$subscribeForSportStatusChange$1> continuation) {
        super(2, continuation);
        this.this$0 = eventsRepositoryImpl;
        this.$eventId = j;
        this.$eventType = i;
        this.$outcomeClick = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EventsRepositoryImpl$subscribeForSportStatusChange$1 eventsRepositoryImpl$subscribeForSportStatusChange$1 = new EventsRepositoryImpl$subscribeForSportStatusChange$1(this.this$0, this.$eventId, this.$eventType, this.$outcomeClick, continuation);
        eventsRepositoryImpl$subscribeForSportStatusChange$1.L$0 = obj;
        return eventsRepositoryImpl$subscribeForSportStatusChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SportStatusChangedPayload sportStatusChangedPayload, Continuation<? super Unit> continuation) {
        return ((EventsRepositoryImpl$subscribeForSportStatusChange$1) create(sportStatusChangedPayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
        r6 = r33.this$0.eventListData;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ee A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl$subscribeForSportStatusChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
