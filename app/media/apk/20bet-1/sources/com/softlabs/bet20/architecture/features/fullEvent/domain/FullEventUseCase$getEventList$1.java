package com.softlabs.bet20.architecture.features.fullEvent.domain;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase", f = "FullEventUseCase.kt", i = {0, 0}, l = {Opcodes.I2S, Opcodes.LCMP, 150}, m = "getEventList", n = {"this", GlobalKt.ARG_EVENT_ID}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class FullEventUseCase$getEventList$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$getEventList$1(FullEventUseCase fullEventUseCase, Continuation<? super FullEventUseCase$getEventList$1> continuation) {
        super(continuation);
        this.this$0 = fullEventUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getEventList(0L, this);
    }
}
