package com.softlabs.bet20.architecture.features.start.verification.presentation;

import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.start.login.domain.LoginUseCase;
import com.softlabs.bet20.architecture.features.token.domain.FirebaseTokenUseCase;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.preferences.data.LoginType;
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
/* compiled from: VerificationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel$auth$1", f = "VerificationViewModel.kt", i = {}, l = {97, 119, 129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VerificationViewModel$auth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $confirmationCode;
    final /* synthetic */ String $email;
    final /* synthetic */ boolean $havePhone;
    final /* synthetic */ String $phone;
    int label;
    final /* synthetic */ VerificationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerificationViewModel$auth$1(VerificationViewModel verificationViewModel, boolean z, String str, String str2, String str3, Continuation<? super VerificationViewModel$auth$1> continuation) {
        super(2, continuation);
        this.this$0 = verificationViewModel;
        this.$havePhone = z;
        this.$email = str;
        this.$phone = str2;
        this.$confirmationCode = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VerificationViewModel$auth$1(this.this$0, this.$havePhone, this.$email, this.$phone, this.$confirmationCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VerificationViewModel$auth$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoginUseCase loginUseCase;
        FirebaseTokenUseCase firebaseTokenUseCase;
        Object auth;
        UserTokenManager userTokenManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            loginUseCase = this.this$0.loginUseCase;
            boolean z = this.$havePhone;
            String str = z ? null : this.$email;
            String str2 = z ? this.$phone : null;
            String prefix = z ? this.this$0.getCredentials().getPrefix() : null;
            String password = this.this$0.getCredentials().getPassword();
            int loginTypeId = (this.$havePhone ? LoginType.TYPE_PHONE : LoginType.TYPE_EMAIL).getLoginTypeId();
            firebaseTokenUseCase = this.this$0.firebaseTokenUseCase;
            String mainUrl = EnvironmentControl.Companion.getMainUrl();
            this.label = 1;
            auth = loginUseCase.auth(password, str, firebaseTokenUseCase.getFirebaseTokenFlow().getValue(), str2, this.$confirmationCode, prefix, Boxing.boxInt(loginTypeId), mainUrl, this);
            if (auth == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
            auth = obj;
        }
        BaseApiResponse baseApiResponse = (BaseApiResponse) auth;
        Integer code = baseApiResponse.getCode();
        if (code != null && code.intValue() == 403) {
            AuthResponse authResponse = (AuthResponse) baseApiResponse.getData();
            Integer boxInt = authResponse != null ? Boxing.boxInt(authResponse.getApiErrorCode()) : null;
            if (boxInt != null && boxInt.intValue() == 36) {
                this.this$0.getAuthError().postValue(Boxing.boxInt(4));
            } else if (boxInt != null && boxInt.intValue() == 4) {
                this.this$0.getAuthError().postValue(Boxing.boxInt(4));
            } else if (boxInt != null && boxInt.intValue() == 34) {
                this.this$0.getAuthError().postValue(Boxing.boxInt(34));
            } else if (boxInt != null && boxInt.intValue() == 35) {
                this.this$0.getAuthError().postValue(Boxing.boxInt(35));
            } else {
                this.label = 2;
                if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(String.valueOf(baseApiResponse.getCode())), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (code != null && code.intValue() == 200) {
            AuthResponse authResponse2 = (AuthResponse) baseApiResponse.getData();
            if (authResponse2 != null) {
                VerificationViewModel verificationViewModel = this.this$0;
                String atoken = authResponse2.getAtoken();
                userTokenManager = verificationViewModel.userTokenManager;
                userTokenManager.saveToken(atoken);
                verificationViewModel.getAuthToken().postValue(atoken);
            }
        } else {
            this.label = 3;
            if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(String.valueOf(baseApiResponse.getCode())), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
