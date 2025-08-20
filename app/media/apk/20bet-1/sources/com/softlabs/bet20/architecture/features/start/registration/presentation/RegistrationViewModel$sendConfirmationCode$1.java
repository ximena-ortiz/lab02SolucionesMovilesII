package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$sendConfirmationCode$1", f = "RegistrationViewModel.kt", i = {0, 0, 0}, l = {252, 262}, m = "invokeSuspend", n = {"prefix", "phone", "email"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class RegistrationViewModel$sendConfirmationCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromGooglePlay;
    final /* synthetic */ Function1<Boolean, Unit> $onSuccessEmailSend;
    final /* synthetic */ Function1<Boolean, Unit> $onSuccessPhoneSend;
    final /* synthetic */ RegistrationPresentationModel $registrationPresentationModel;
    final /* synthetic */ int $requestType;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RegistrationViewModel$sendConfirmationCode$1(RegistrationPresentationModel registrationPresentationModel, int i, RegistrationViewModel registrationViewModel, boolean z, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super RegistrationViewModel$sendConfirmationCode$1> continuation) {
        super(2, continuation);
        this.$registrationPresentationModel = registrationPresentationModel;
        this.$requestType = i;
        this.this$0 = registrationViewModel;
        this.$fromGooglePlay = z;
        this.$onSuccessEmailSend = function1;
        this.$onSuccessPhoneSend = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationViewModel$sendConfirmationCode$1(this.$registrationPresentationModel, this.$requestType, this.this$0, this.$fromGooglePlay, this.$onSuccessEmailSend, this.$onSuccessPhoneSend, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RegistrationViewModel$sendConfirmationCode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
        if (r2 == null) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0159  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$sendConfirmationCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
