package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.settings.domain.Credentials;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.RegistrationPreferences;
import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.RegistrationState;
import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.RegistrationUseCase;
import com.softlabs.core.extensions.CurrencyKt;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.network.model.request.registration.RegistrationRequestBody;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$register$1", f = "RegistrationViewModel.kt", i = {1}, l = {218, 230}, m = "invokeSuspend", n = {"registrationState"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class RegistrationViewModel$register$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RegistrationPresentationModel $presentationModel;
    final /* synthetic */ RegistrationRequestBody $requestBody;
    Object L$0;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationViewModel$register$1(RegistrationViewModel registrationViewModel, RegistrationRequestBody registrationRequestBody, RegistrationPresentationModel registrationPresentationModel, Continuation<? super RegistrationViewModel$register$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationViewModel;
        this.$requestBody = registrationRequestBody;
        this.$presentationModel = registrationPresentationModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationViewModel$register$1(this.this$0, this.$requestBody, this.$presentationModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RegistrationViewModel$register$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationUseCase registrationUseCase;
        RegistrationState registrationState;
        SettingsUseCase settingsUseCase;
        RegistrationPreferences registrationPreferences;
        UserTokenManager userTokenManager;
        UserCurrencyCodeManager userCurrencyCodeManager;
        RegistrationState registrationState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            registrationUseCase = this.this$0.registrationUseCase;
            this.label = 1;
            obj = registrationUseCase.registerAndReceiveToken(this.$requestBody, this.$presentationModel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                registrationState2 = (RegistrationState) this.L$0;
                ResultKt.throwOnFailure(obj);
                registrationState = registrationState2;
                this.this$0.getRegistrationLiveData().postValue(registrationState);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        registrationState = (RegistrationState) obj;
        if (registrationState instanceof RegistrationState.Success) {
            Credentials credentials = new Credentials(this.$requestBody.getEmail(), this.$requestBody.getPassword(), this.$requestBody.getPhone(), this.$requestBody.getPrefix(), Boxing.boxInt(this.this$0.getAuthRegistrationTypeId()));
            settingsUseCase = this.this$0.settingsUseCase;
            settingsUseCase.saveCredentials(credentials);
            registrationPreferences = this.this$0.registrationPreferences;
            registrationPreferences.clearCache();
            userTokenManager = this.this$0.userTokenManager;
            userTokenManager.saveToken(((RegistrationState.Success) registrationState).getData().getToken());
            userCurrencyCodeManager = this.this$0.userCurrencyCodeManager;
            this.L$0 = registrationState;
            this.label = 2;
            if (userCurrencyCodeManager.save(CurrencyKt.orEuro(this.$requestBody.getCurrency()), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            registrationState2 = registrationState;
            registrationState = registrationState2;
        }
        this.this$0.getRegistrationLiveData().postValue(registrationState);
        return Unit.INSTANCE;
    }
}
