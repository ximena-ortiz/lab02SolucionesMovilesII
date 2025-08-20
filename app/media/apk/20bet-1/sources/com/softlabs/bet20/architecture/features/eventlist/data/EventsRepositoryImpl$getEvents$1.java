package com.softlabs.bet20.architecture.features.eventlist.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventsRepositoryImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.data.EventsRepositoryImpl", f = "EventsRepositoryImpl.kt", i = {0, 0, 0, 0}, l = {71, 76}, m = "getEvents", n = {"this", "outcomeClick", "withSocket", "emptyListIsNotError$iv"}, s = {"L$0", "L$1", "Z$0", "I$0"})
/* loaded from: classes5.dex */
public final class EventsRepositoryImpl$getEvents$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsRepositoryImpl$getEvents$1(EventsRepositoryImpl eventsRepositoryImpl, Continuation<? super EventsRepositoryImpl$getEvents$1> continuation) {
        super(continuation);
        this.this$0 = eventsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getEvents(null, false, null, this);
    }
}
