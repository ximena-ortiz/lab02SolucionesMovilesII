package com.softlabs.bet20.architecture.core.socket;

import com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$tokenRefreshCallback$1", f = "SocketDataStore.kt", i = {}, l = {Opcodes.F2D}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$connect$tokenRefreshCallback$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ SocketDataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketDataStoreImpl$connect$tokenRefreshCallback$1(SocketDataStoreImpl socketDataStoreImpl, Continuation<? super SocketDataStoreImpl$connect$tokenRefreshCallback$1> continuation) {
        super(1, continuation);
        this.this$0 = socketDataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SocketDataStoreImpl$connect$tokenRefreshCallback$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((SocketDataStoreImpl$connect$tokenRefreshCallback$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebSocketRepository webSocketRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            webSocketRepository = this.this$0.repository;
            this.label = 1;
            obj = webSocketRepository.getToken(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        return str == null ? "" : str;
    }
}
