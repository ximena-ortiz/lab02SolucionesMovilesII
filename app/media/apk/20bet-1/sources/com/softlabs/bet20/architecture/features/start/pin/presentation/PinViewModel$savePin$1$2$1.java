package com.softlabs.bet20.architecture.features.start.pin.presentation;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$savePin$1$2$1", f = "PinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class PinViewModel$savePin$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<BiometricState, Unit> $initOnBiometricPrompt;
    final /* synthetic */ boolean $isBiometricAuthOnDevice;
    final /* synthetic */ boolean $isCreatePin;
    final /* synthetic */ Function1<String, Unit> $onSuccessPinCreate;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$savePin$1$2$1(PinViewModel pinViewModel, boolean z, Function1<? super String, Unit> function1, boolean z2, Function1<? super BiometricState, Unit> function12, Continuation<? super PinViewModel$savePin$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = pinViewModel;
        this.$isCreatePin = z;
        this.$onSuccessPinCreate = function1;
        this.$isBiometricAuthOnDevice = z2;
        this.$initOnBiometricPrompt = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PinViewModel$savePin$1$2$1(this.this$0, this.$isCreatePin, this.$onSuccessPinCreate, this.$isBiometricAuthOnDevice, this.$initOnBiometricPrompt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PinViewModel$savePin$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.initSavePinOnSuccess(this.$isCreatePin, this.$onSuccessPinCreate, this.$isBiometricAuthOnDevice, this.$initOnBiometricPrompt);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
