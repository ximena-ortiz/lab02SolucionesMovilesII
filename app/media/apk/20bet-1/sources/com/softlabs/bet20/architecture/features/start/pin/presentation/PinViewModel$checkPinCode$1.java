package com.softlabs.bet20.architecture.features.start.pin.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$checkPinCode$1", f = "PinViewModel.kt", i = {}, l = {119, 121, Opcodes.I2L}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinViewModel$checkPinCode$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<BiometricState, Unit> $initOnBiometricPrompt;
    final /* synthetic */ boolean $isChangePin;
    final /* synthetic */ Function2<Throwable, Boolean, Unit> $onError;
    final /* synthetic */ Function0<Unit> $onLogout;
    final /* synthetic */ Function1<String, Unit> $onSuccessCheckPin;
    final /* synthetic */ String $pinCode;
    Object L$0;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$checkPinCode$1(PinViewModel pinViewModel, String str, Function1<? super String, Unit> function1, boolean z, Function1<? super BiometricState, Unit> function12, Function0<Unit> function0, Function2<? super Throwable, ? super Boolean, Unit> function2, Continuation<? super PinViewModel$checkPinCode$1> continuation) {
        super(1, continuation);
        this.this$0 = pinViewModel;
        this.$pinCode = str;
        this.$onSuccessCheckPin = function1;
        this.$isChangePin = z;
        this.$initOnBiometricPrompt = function12;
        this.$onLogout = function0;
        this.$onError = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PinViewModel$checkPinCode$1(this.this$0, this.$pinCode, this.$onSuccessCheckPin, this.$isChangePin, this.$initOnBiometricPrompt, this.$onLogout, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PinViewModel$checkPinCode$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9e
        L16:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1e:
            java.lang.Object r1 = r13.L$0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L82
        L24:
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L45
            goto L3e
        L28:
            kotlin.ResultKt.throwOnFailure(r14)
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r14 = r13.this$0
            java.lang.String r1 = r13.$pinCode
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L45
            com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase r14 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getGetSecretByPinCodeUseCase$p(r14)     // Catch: java.lang.Throwable -> L45
            r13.label = r4     // Catch: java.lang.Throwable -> L45
            java.lang.Object r14 = r14.execute(r1, r13)     // Catch: java.lang.Throwable -> L45
            if (r14 != r0) goto L3e
            return r0
        L3e:
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Throwable -> L45
            java.lang.Object r14 = kotlin.Result.m7703constructorimpl(r14)     // Catch: java.lang.Throwable -> L45
            goto L50
        L45:
            r14 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r14 = kotlin.ResultKt.createFailure(r14)
            java.lang.Object r14 = kotlin.Result.m7703constructorimpl(r14)
        L50:
            r1 = r14
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r5 = r13.this$0
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r6 = r13.$onSuccessCheckPin
            boolean r7 = r13.$isChangePin
            kotlin.jvm.functions.Function1<com.softlabs.bet20.architecture.features.start.pin.presentation.BiometricState, kotlin.Unit> r9 = r13.$initOnBiometricPrompt
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r13.$onLogout
            boolean r14 = kotlin.Result.m7710isSuccessimpl(r1)
            if (r14 == 0) goto L82
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8
            com.softlabs.core.dispatchers.AppDispatchers r14 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getDispatchers$p(r5)
            kotlinx.coroutines.CoroutineDispatcher r14 = r14.getMain()
            kotlin.coroutines.CoroutineContext r14 = (kotlin.coroutines.CoroutineContext) r14
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$checkPinCode$1$2$1 r12 = new com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$checkPinCode$1$2$1
            r11 = 0
            r4 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r13.L$0 = r1
            r13.label = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r12, r13)
            if (r14 != r0) goto L82
            return r0
        L82:
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r14 = r13.this$0
            kotlin.jvm.functions.Function2<java.lang.Throwable, java.lang.Boolean, kotlin.Unit> r3 = r13.$onError
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r13.$onLogout
            java.lang.Throwable r5 = kotlin.Result.m7706exceptionOrNullimpl(r1)
            if (r5 == 0) goto L9e
            timber.log.Timber$Forest r6 = timber.log.Timber.Forest
            r6.e(r5)
            r13.L$0 = r1
            r13.label = r2
            java.lang.Object r14 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$checkPinCodeOnFailure(r14, r5, r3, r4, r13)
            if (r14 != r0) goto L9e
            return r0
        L9e:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$checkPinCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
