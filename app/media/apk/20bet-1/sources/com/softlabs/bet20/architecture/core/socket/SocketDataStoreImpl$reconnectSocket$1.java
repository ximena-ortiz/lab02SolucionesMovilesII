package com.softlabs.bet20.architecture.core.socket;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$reconnectSocket$1", f = "SocketDataStore.kt", i = {}, l = {Opcodes.GETSTATIC}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$reconnectSocket$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SocketDataStoreImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketDataStoreImpl$reconnectSocket$1(SocketDataStoreImpl socketDataStoreImpl, Continuation<? super SocketDataStoreImpl$reconnectSocket$1> continuation) {
        super(2, continuation);
        this.this$0 = socketDataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocketDataStoreImpl$reconnectSocket$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SocketDataStoreImpl$reconnectSocket$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (invokeSuspend$tryReconnect(this.this$0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(1:(1:(4:12|13|14|15)(2:17|18))(6:19|20|21|(1:23)|14|15))(2:24|25))(3:35|36|(1:38))|26|(1:28)|29|(6:31|(1:33)|21|(0)|14|15)(3:34|14|15)))|46|6|7|(0)(0)|26|(0)|29|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
        r0 = r10.socketLogger;
        r1 = r11.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b6, code lost:
        if (r1 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
        r0.showCommonLog("reconnectSocket onError: " + r4);
        timber.log.Timber.Forest.e(r11);
        com.softlabs.bet20.architecture.core.socket.SocketDataStore.DefaultImpls.restartConnection$default(r10, false, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00db, code lost:
        timber.log.Timber.Forest.e(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071 A[Catch: Exception -> 0x00ad, CancellationException -> 0x00da, TryCatch #2 {CancellationException -> 0x00da, Exception -> 0x00ad, blocks: (B:14:0x0034, B:19:0x0045, B:36:0x0087, B:22:0x004d, B:28:0x0063, B:31:0x0068, B:33:0x0071, B:39:0x0092, B:25:0x0054), top: B:51:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[Catch: Exception -> 0x00ad, CancellationException -> 0x00da, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00da, Exception -> 0x00ad, blocks: (B:14:0x0034, B:19:0x0045, B:36:0x0087, B:22:0x004d, B:28:0x0063, B:31:0x0068, B:33:0x0071, B:39:0x0092, B:25:0x0054), top: B:51:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invokeSuspend$tryReconnect(com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$reconnectSocket$1.invokeSuspend$tryReconnect(com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
