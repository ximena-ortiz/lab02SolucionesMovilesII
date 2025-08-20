package com.softlabs.bet20.architecture.core.socket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$reconnectSocket$1", f = "SocketDataStore.kt", i = {0, 1, 2}, l = {Opcodes.IF_ICMPLT, Opcodes.IF_ICMPLE, Opcodes.IF_ACMPEQ}, m = "invokeSuspend$tryReconnect", n = {"this$0", "this$0", "this$0"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$reconnectSocket$1$tryReconnect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocketDataStoreImpl$reconnectSocket$1$tryReconnect$1(Continuation<? super SocketDataStoreImpl$reconnectSocket$1$tryReconnect$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object invokeSuspend$tryReconnect;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        invokeSuspend$tryReconnect = SocketDataStoreImpl$reconnectSocket$1.invokeSuspend$tryReconnect(null, this);
        return invokeSuspend$tryReconnect;
    }
}
