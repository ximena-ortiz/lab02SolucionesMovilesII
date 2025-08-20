package com.softlabs.socket.manager;

import com.softlabs.socket.SoftLabSocket;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
/* compiled from: SocketManager.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.socket.manager.SocketManagerImpl$subscribeForSportStatusChanged$1", f = "SocketManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class SocketManagerImpl$subscribeForSportStatusChanged$1 extends SuspendLambda implements Function3<FlowCollector<? super SportStatusChangedPayload>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $autoDispose;
    final /* synthetic */ String $channelName;
    int label;
    final /* synthetic */ SocketManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketManagerImpl$subscribeForSportStatusChanged$1(boolean z, SocketManagerImpl socketManagerImpl, String str, Continuation<? super SocketManagerImpl$subscribeForSportStatusChanged$1> continuation) {
        super(3, continuation);
        this.$autoDispose = z;
        this.this$0 = socketManagerImpl;
        this.$channelName = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super SportStatusChangedPayload> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new SocketManagerImpl$subscribeForSportStatusChanged$1(this.$autoDispose, this.this$0, this.$channelName, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SoftLabSocket softLabSocket;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$autoDispose) {
                softLabSocket = this.this$0.socket;
                softLabSocket.disposeChannel(this.$channelName);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
