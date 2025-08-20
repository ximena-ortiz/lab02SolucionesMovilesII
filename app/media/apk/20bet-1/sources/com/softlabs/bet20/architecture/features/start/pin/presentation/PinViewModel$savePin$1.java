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
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$savePin$1", f = "PinViewModel.kt", i = {}, l = {86, 88, 91, 102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinViewModel$savePin$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<BiometricState, Unit> $initOnBiometricPrompt;
    final /* synthetic */ boolean $isBiometricAuthOnDevice;
    final /* synthetic */ boolean $isCreatePin;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function1<String, Unit> $onSuccessPinCreate;
    final /* synthetic */ String $pinCode;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$savePin$1(PinViewModel pinViewModel, boolean z, String str, Function1<? super String, Unit> function1, boolean z2, Function1<? super BiometricState, Unit> function12, Function1<? super Throwable, Unit> function13, Continuation<? super PinViewModel$savePin$1> continuation) {
        super(1, continuation);
        this.this$0 = pinViewModel;
        this.$isCreatePin = z;
        this.$pinCode = str;
        this.$onSuccessPinCreate = function1;
        this.$isBiometricAuthOnDevice = z2;
        this.$initOnBiometricPrompt = function12;
        this.$onError = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PinViewModel$savePin$1(this.this$0, this.$isCreatePin, this.$pinCode, this.$onSuccessPinCreate, this.$isBiometricAuthOnDevice, this.$initOnBiometricPrompt, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PinViewModel$savePin$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$savePin$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
