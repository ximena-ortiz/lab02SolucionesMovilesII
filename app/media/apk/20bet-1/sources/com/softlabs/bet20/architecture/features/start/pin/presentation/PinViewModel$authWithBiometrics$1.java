package com.softlabs.bet20.architecture.features.start.pin.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$authWithBiometrics$1", f = "PinViewModel.kt", i = {}, l = {364, 366}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinViewModel$authWithBiometrics$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<byte[], Unit> $onSuccess;
    Object L$0;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$authWithBiometrics$1(PinViewModel pinViewModel, Function1<? super byte[], Unit> function1, Continuation<? super PinViewModel$authWithBiometrics$1> continuation) {
        super(1, continuation);
        this.this$0 = pinViewModel;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PinViewModel$authWithBiometrics$1(this.this$0, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PinViewModel$authWithBiometrics$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L73
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3d
            goto L36
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r8 = r7.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L3d
            com.softlabs.secure.domain.usecase.GetSecretIVUseCase r8 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getGetSecretIVUseCase$p(r8)     // Catch: java.lang.Throwable -> L3d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            r7.label = r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r8 = r8.execute(r1, r7)     // Catch: java.lang.Throwable -> L3d
            if (r8 != r0) goto L36
            return r0
        L36:
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r8 = kotlin.Result.m7703constructorimpl(r8)     // Catch: java.lang.Throwable -> L3d
            goto L48
        L3d:
            r8 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m7703constructorimpl(r8)
        L48:
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r1 = r7.this$0
            kotlin.jvm.functions.Function1<byte[], kotlin.Unit> r3 = r7.$onSuccess
            boolean r4 = kotlin.Result.m7710isSuccessimpl(r8)
            if (r4 == 0) goto L74
            r4 = r8
            byte[] r4 = (byte[]) r4
            com.softlabs.core.dispatchers.AppDispatchers r1 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getDispatchers$p(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = r1.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$authWithBiometrics$1$2$1 r5 = new com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$authWithBiometrics$1$2$1
            r6 = 0
            r5.<init>(r3, r4, r6)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r7)
            if (r1 != r0) goto L72
            return r0
        L72:
            r0 = r8
        L73:
            r8 = r0
        L74:
            java.lang.Throwable r8 = kotlin.Result.m7706exceptionOrNullimpl(r8)
            if (r8 == 0) goto L7f
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r8)
        L7f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$authWithBiometrics$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
