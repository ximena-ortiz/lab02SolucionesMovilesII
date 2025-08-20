package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import java.util.HashMap;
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
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$validate$1", f = "RegistrationViewModel.kt", i = {0}, l = {325}, m = "invokeSuspend", n = {"errorList"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class RegistrationViewModel$validate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromGooglePlay;
    final /* synthetic */ Function1<HashMap<String, String>, Unit> $onError;
    final /* synthetic */ RegistrationPresentationModel $registrationPresentationModel;
    Object L$0;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RegistrationViewModel$validate$1(RegistrationPresentationModel registrationPresentationModel, RegistrationViewModel registrationViewModel, boolean z, Function1<? super HashMap<String, String>, Unit> function1, Continuation<? super RegistrationViewModel$validate$1> continuation) {
        super(2, continuation);
        this.$registrationPresentationModel = registrationPresentationModel;
        this.this$0 = registrationViewModel;
        this.$fromGooglePlay = z;
        this.$onError = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationViewModel$validate$1(this.$registrationPresentationModel, this.this$0, this.$fromGooglePlay, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RegistrationViewModel$validate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
        if (r2 != false) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.L$0
            java.util.HashMap r0 = (java.util.HashMap) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6b
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r7 = r6.$registrationPresentationModel
            java.util.HashMap r7 = r7.getFields()
            java.lang.String r1 = "estonianPersonalCode"
            java.lang.Object r1 = r7.get(r1)
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel r1 = (com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel) r1
            if (r1 != 0) goto L2f
            goto L38
        L2f:
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r3 = r6.$registrationPresentationModel
            boolean r3 = r3.getNationalitySwitchSelected()
            r1.setEnabled(r3)
        L38:
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r1 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider r1 = com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$getValidationsProvider$p(r1)
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r3 = r6.$registrationPresentationModel
            int r3 = r3.getScreenSteps()
            java.util.HashMap r7 = r1.validateFields(r7, r3)
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r1 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCase r1 = com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$getGetRegistrationConfigurationUseCase$p(r1)
            com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl$RegConfigParams r3 = new com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl$RegConfigParams
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r4 = r6.this$0
            int r4 = r4.getAuthRegistrationTypeId()
            boolean r5 = r6.$fromGooglePlay
            r3.<init>(r4, r5)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r1 = r1.execute(r3, r4)
            if (r1 != r0) goto L69
            return r0
        L69:
            r0 = r7
            r7 = r1
        L6b:
            com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration r7 = (com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration) r7
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r1 = r6.$registrationPresentationModel
            int r1 = r1.getScreenSteps()
            r3 = 2
            if (r1 == r3) goto L8a
            r1 = 0
            if (r7 == 0) goto L87
            java.lang.Integer r7 = r7.getRegistrationType()
            if (r7 != 0) goto L80
            goto L87
        L80:
            int r7 = r7.intValue()
            if (r7 != r2) goto L87
            goto L88
        L87:
            r2 = r1
        L88:
            if (r2 == 0) goto Lab
        L8a:
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r7 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r1 = r6.$registrationPresentationModel
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$passwordValidation(r7, r0, r1)
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r7 = r6.$registrationPresentationModel
            com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData r7 = r7.getPhoneData()
            boolean r7 = r7.getPhoneFieldEnabled()
            if (r7 == 0) goto Lab
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r7 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r1 = r6.$registrationPresentationModel
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$phoneValidation(r7, r0, r1)
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r7 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r1 = r6.$registrationPresentationModel
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$emailValidation(r7, r0, r1)
        Lab:
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel r7 = r6.this$0
            com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel r1 = r6.$registrationPresentationModel
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$validate$1$1 r2 = new com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$validate$1$1
            kotlin.jvm.functions.Function1<java.util.HashMap<java.lang.String, java.lang.String>, kotlin.Unit> r3 = r6.$onError
            r2.<init>()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel.access$checkValidationErrors(r7, r0, r1, r2)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$validate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
