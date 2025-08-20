package com.softlabs.bet20.architecture.features.eventlist.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventListUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase", f = "EventListUseCase.kt", i = {0}, l = {Opcodes.I2C}, m = "getTopPrematchEventsCount", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class EventListUseCase$getTopPrematchEventsCount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventListUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventListUseCase$getTopPrematchEventsCount$1(EventListUseCase eventListUseCase, Continuation<? super EventListUseCase$getTopPrematchEventsCount$1> continuation) {
        super(continuation);
        this.this$0 = eventListUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTopPrematchEventsCount(false, null, this);
    }
}
