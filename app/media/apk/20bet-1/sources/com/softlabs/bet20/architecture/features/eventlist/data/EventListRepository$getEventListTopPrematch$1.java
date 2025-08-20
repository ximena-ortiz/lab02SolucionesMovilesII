package com.softlabs.bet20.architecture.features.eventlist.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventListRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository", f = "EventListRepository.kt", i = {0}, l = {22}, m = "getEventListTopPrematch", n = {"emptyListIsNotError$iv"}, s = {"I$0"})
/* loaded from: classes5.dex */
public final class EventListRepository$getEventListTopPrematch$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventListRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventListRepository$getEventListTopPrematch$1(EventListRepository eventListRepository, Continuation<? super EventListRepository$getEventListTopPrematch$1> continuation) {
        super(continuation);
        this.this$0 = eventListRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getEventListTopPrematch(null, this);
    }
}
