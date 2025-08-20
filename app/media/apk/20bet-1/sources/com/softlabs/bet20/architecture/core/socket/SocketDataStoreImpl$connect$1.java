package com.softlabs.bet20.architecture.core.socket;

import io.sentry.android.okhttp.SentryOkHttpEventListener;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl", f = "SocketDataStore.kt", i = {0, 0}, l = {Opcodes.F2L, Opcodes.D2I}, m = SentryOkHttpEventListener.CONNECT_EVENT, n = {"this", "$this$connect"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$connect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SocketDataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketDataStoreImpl$connect$1(SocketDataStoreImpl socketDataStoreImpl, Continuation<? super SocketDataStoreImpl$connect$1> continuation) {
        super(continuation);
        this.this$0 = socketDataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object connect;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        connect = this.this$0.connect(null, this);
        return connect;
    }
}
