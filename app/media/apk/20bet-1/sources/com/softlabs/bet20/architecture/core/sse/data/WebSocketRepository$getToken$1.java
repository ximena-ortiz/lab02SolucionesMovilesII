package com.softlabs.bet20.architecture.core.sse.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebSocketRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository", f = "WebSocketRepository.kt", i = {}, l = {26}, m = "getToken", n = {}, s = {})
/* loaded from: classes5.dex */
public final class WebSocketRepository$getToken$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebSocketRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketRepository$getToken$1(WebSocketRepository webSocketRepository, Continuation<? super WebSocketRepository$getToken$1> continuation) {
        super(continuation);
        this.this$0 = webSocketRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getToken(this);
    }
}
