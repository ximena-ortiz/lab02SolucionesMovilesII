package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.RegistrationUseCase;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.network.model.request.registration.ConfirmationVerificationData;
import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: RegistrationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$sendConfirmationCode$1$response$1", f = "RegistrationViewModel.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class RegistrationViewModel$sendConfirmationCode$1$response$1 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<Object>>, Object> {
    final /* synthetic */ String $countryCode;
    final /* synthetic */ String $email;
    final /* synthetic */ String $fullPhone;
    final /* synthetic */ ApplicationLanguageData $locale;
    final /* synthetic */ int $requestType;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationViewModel$sendConfirmationCode$1$response$1(RegistrationViewModel registrationViewModel, int i, String str, String str2, String str3, ApplicationLanguageData applicationLanguageData, Continuation<? super RegistrationViewModel$sendConfirmationCode$1$response$1> continuation) {
        super(1, continuation);
        this.this$0 = registrationViewModel;
        this.$requestType = i;
        this.$fullPhone = str;
        this.$email = str2;
        this.$countryCode = str3;
        this.$locale = applicationLanguageData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RegistrationViewModel$sendConfirmationCode$1$response$1(this.this$0, this.$requestType, this.$fullPhone, this.$email, this.$countryCode, this.$locale, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<Object>> continuation) {
        return ((RegistrationViewModel$sendConfirmationCode$1$response$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationUseCase registrationUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            registrationUseCase = this.this$0.registrationUseCase;
            int i2 = this.$requestType;
            String str = this.$fullPhone;
            String str2 = this.$email;
            String str3 = this.$countryCode;
            String fullLocale = this.$locale.getLocaleData().getFullLocale();
            if (fullLocale == null) {
                fullLocale = "en_GB";
            }
            this.label = 1;
            obj = registrationUseCase.sendVerificationData(new ConfirmationVerificationData(i2, str, str2, str3, fullLocale), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
