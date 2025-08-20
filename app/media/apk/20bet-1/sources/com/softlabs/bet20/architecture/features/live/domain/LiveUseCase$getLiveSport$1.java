package com.softlabs.bet20.architecture.features.live.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LiveUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.live.domain.LiveUseCase", f = "LiveUseCase.kt", i = {0, 0}, l = {30}, m = "getLiveSport", n = {"this", "emptyListIsNotError$iv"}, s = {"L$0", "I$0"})
/* loaded from: classes5.dex */
public final class LiveUseCase$getLiveSport$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LiveUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveUseCase$getLiveSport$1(LiveUseCase liveUseCase, Continuation<? super LiveUseCase$getLiveSport$1> continuation) {
        super(continuation);
        this.this$0 = liveUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getLiveSport(this);
    }
}
