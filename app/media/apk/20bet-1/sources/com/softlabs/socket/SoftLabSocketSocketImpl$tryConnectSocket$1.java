package com.softlabs.socket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SoftLabSocket.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.socket.SoftLabSocketSocketImpl", f = "SoftLabSocket.kt", i = {0}, l = {224, 225}, m = "tryConnectSocket", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SoftLabSocketSocketImpl$tryConnectSocket$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SoftLabSocketSocketImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoftLabSocketSocketImpl$tryConnectSocket$1(SoftLabSocketSocketImpl softLabSocketSocketImpl, Continuation<? super SoftLabSocketSocketImpl$tryConnectSocket$1> continuation) {
        super(continuation);
        this.this$0 = softLabSocketSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object tryConnectSocket;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        tryConnectSocket = this.this$0.tryConnectSocket(this);
        return tryConnectSocket;
    }
}
