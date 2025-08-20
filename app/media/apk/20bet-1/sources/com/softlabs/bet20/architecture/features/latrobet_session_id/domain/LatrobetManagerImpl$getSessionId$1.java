package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LatrobetManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl", f = "LatrobetManager.kt", i = {}, l = {67}, m = "getSessionId", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LatrobetManagerImpl$getSessionId$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LatrobetManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatrobetManagerImpl$getSessionId$1(LatrobetManagerImpl latrobetManagerImpl, Continuation<? super LatrobetManagerImpl$getSessionId$1> continuation) {
        super(continuation);
        this.this$0 = latrobetManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object sessionId;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sessionId = this.this$0.getSessionId(this);
        return sessionId;
    }
}
