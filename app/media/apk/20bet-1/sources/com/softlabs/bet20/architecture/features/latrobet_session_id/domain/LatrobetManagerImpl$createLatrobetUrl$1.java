package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LatrobetManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl", f = "LatrobetManager.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {29, 33, 43}, m = "createLatrobetUrl", n = {"this", "latrobetSessionUrl", "lang", "oddsType", "latrobetSessionUrl", "lang", "oddsType"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class LatrobetManagerImpl$createLatrobetUrl$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LatrobetManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatrobetManagerImpl$createLatrobetUrl$1(LatrobetManagerImpl latrobetManagerImpl, Continuation<? super LatrobetManagerImpl$createLatrobetUrl$1> continuation) {
        super(continuation);
        this.this$0 = latrobetManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createLatrobetUrl(this);
    }
}
