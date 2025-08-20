package com.softlabs.bet20.architecture.features.start.pin.presentation;

import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1", f = "PinViewModel.kt", i = {}, l = {274, 276, 283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinViewModel$getSecretByBiometric$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Cipher $cipher;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<String, Unit> $onSuccess;
    Object L$0;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$getSecretByBiometric$1(PinViewModel pinViewModel, Cipher cipher, Function1<? super String, Unit> function1, Function0<Unit> function0, Continuation<? super PinViewModel$getSecretByBiometric$1> continuation) {
        super(1, continuation);
        this.this$0 = pinViewModel;
        this.$cipher = cipher;
        this.$onSuccess = function1;
        this.$onError = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PinViewModel$getSecretByBiometric$1(this.this$0, this.$cipher, this.$onSuccess, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PinViewModel$getSecretByBiometric$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb0
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1f:
            java.lang.Object r1 = r9.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L85
        L25:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L50
            goto L41
        L29:
            kotlin.ResultKt.throwOnFailure(r10)
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r10 = r9.this$0
            javax.crypto.Cipher r1 = r9.$cipher
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L48
            com.softlabs.secure.domain.usecase.GetSecretByBiometricUseCase r10 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getGetSecretByBiometricUseCase$p(r10)     // Catch: java.lang.Throwable -> L50
            r9.label = r5     // Catch: java.lang.Throwable -> L50
            java.lang.Object r10 = r10.execute(r1, r9)     // Catch: java.lang.Throwable -> L50
            if (r10 != r0) goto L41
            return r0
        L41:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L50
            java.lang.Object r10 = kotlin.Result.m7703constructorimpl(r10)     // Catch: java.lang.Throwable -> L50
            goto L5b
        L48:
            java.lang.Exception r10 = new java.lang.Exception     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = "Cipher not be null"
            r10.<init>(r1)     // Catch: java.lang.Throwable -> L50
            throw r10     // Catch: java.lang.Throwable -> L50
        L50:
            r10 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m7703constructorimpl(r10)
        L5b:
            r1 = r10
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r10 = r9.this$0
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r9.$onSuccess
            boolean r6 = kotlin.Result.m7710isSuccessimpl(r1)
            if (r6 == 0) goto L85
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            com.softlabs.core.dispatchers.AppDispatchers r7 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getDispatchers$p(r10)
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1$2$1 r8 = new com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1$2$1
            r8.<init>(r10, r5, r6, r2)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9.L$0 = r1
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r9)
            if (r10 != r0) goto L85
            return r0
        L85:
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r10 = r9.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r9.$onError
            java.lang.Throwable r5 = kotlin.Result.m7706exceptionOrNullimpl(r1)
            if (r5 == 0) goto Lb0
            timber.log.Timber$Forest r6 = timber.log.Timber.Forest
            r6.e(r5)
            com.softlabs.core.dispatchers.AppDispatchers r10 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getDispatchers$p(r10)
            kotlinx.coroutines.CoroutineDispatcher r10 = r10.getMain()
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1$3$1 r5 = new com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1$3$1
            r5.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r9.L$0 = r1
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r5, r9)
            if (r10 != r0) goto Lb0
            return r0
        Lb0:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$getSecretByBiometric$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
