package com.softlabs.bet20.architecture.core.common.workers;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RefreshTokenWorker.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.common.workers.RefreshTokenWorker", f = "RefreshTokenWorker.kt", i = {0}, l = {25}, m = "doWork", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class RefreshTokenWorker$doWork$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RefreshTokenWorker this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshTokenWorker$doWork$1(RefreshTokenWorker refreshTokenWorker, Continuation<? super RefreshTokenWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = refreshTokenWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doWork(this);
    }
}
