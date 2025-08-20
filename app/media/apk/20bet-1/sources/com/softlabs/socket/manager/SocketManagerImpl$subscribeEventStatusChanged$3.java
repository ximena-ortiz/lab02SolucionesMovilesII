package com.softlabs.socket.manager;

import com.softlabs.socket.domain.events.SocketEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import timber.log.Timber;
/* compiled from: SocketManager.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/softlabs/socket/domain/events/SocketEvent;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$3", f = "SocketManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class SocketManagerImpl$subscribeEventStatusChanged$3 extends SuspendLambda implements Function3<FlowCollector<? super SocketEvent>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocketManagerImpl$subscribeEventStatusChanged$3(Continuation<? super SocketManagerImpl$subscribeEventStatusChanged$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super SocketEvent> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        SocketManagerImpl$subscribeEventStatusChanged$3 socketManagerImpl$subscribeEventStatusChanged$3 = new SocketManagerImpl$subscribeEventStatusChanged$3(continuation);
        socketManagerImpl$subscribeEventStatusChanged$3.L$0 = th;
        return socketManagerImpl$subscribeEventStatusChanged$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Timber.Forest.e((Throwable) this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
