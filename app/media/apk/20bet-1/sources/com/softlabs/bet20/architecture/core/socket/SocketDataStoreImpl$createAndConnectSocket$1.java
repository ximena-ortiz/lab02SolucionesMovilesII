package com.softlabs.bet20.architecture.core.socket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl", f = "SocketDataStore.kt", i = {0, 1}, l = {129, 134, 135}, m = "createAndConnectSocket", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$createAndConnectSocket$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SocketDataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketDataStoreImpl$createAndConnectSocket$1(SocketDataStoreImpl socketDataStoreImpl, Continuation<? super SocketDataStoreImpl$createAndConnectSocket$1> continuation) {
        super(continuation);
        this.this$0 = socketDataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createAndConnectSocket;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createAndConnectSocket = this.this$0.createAndConnectSocket(this);
        return createAndConnectSocket;
    }
}
