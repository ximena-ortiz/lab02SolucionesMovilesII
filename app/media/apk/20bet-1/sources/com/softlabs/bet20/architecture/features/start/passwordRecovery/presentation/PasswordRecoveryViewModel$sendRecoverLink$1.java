package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.data.SendResetLinkRequest;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.SendResetLinkUseCase;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.preferences.data.LoginType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PasswordRecoveryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$sendRecoverLink$1", f = "PasswordRecoveryViewModel.kt", i = {}, l = {111, 121}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PasswordRecoveryViewModel$sendRecoverLink$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ String $phone;
    final /* synthetic */ boolean $resetTypeIsEmail;
    int label;
    final /* synthetic */ PasswordRecoveryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel$sendRecoverLink$1(PasswordRecoveryViewModel passwordRecoveryViewModel, boolean z, String str, String str2, Continuation<? super PasswordRecoveryViewModel$sendRecoverLink$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryViewModel;
        this.$resetTypeIsEmail = z;
        this.$email = str;
        this.$phone = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PasswordRecoveryViewModel$sendRecoverLink$1(this.this$0, this.$resetTypeIsEmail, this.$email, this.$phone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryViewModel$sendRecoverLink$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SendResetLinkUseCase sendResetLinkUseCase;
        LoginConfigurationModel loginConfigurationModel;
        PhoneData phoneData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sendResetLinkUseCase = this.this$0.sendResetLinkUseCase;
            boolean z = this.$resetTypeIsEmail;
            String str = null;
            String str2 = z ? this.$email : null;
            String str3 = z ? null : this.$phone;
            int loginTypeId = (z ? LoginType.TYPE_EMAIL : LoginType.TYPE_PHONE).getLoginTypeId();
            if (!this.$resetTypeIsEmail && (loginConfigurationModel = this.this$0.getLoginConfigurationModel()) != null && (phoneData = loginConfigurationModel.getPhoneData()) != null) {
                str = phoneData.getPrefix();
            }
            this.label = 1;
            obj = sendResetLinkUseCase.execute(new SendResetLinkRequest(str2, str3, loginTypeId, str), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        if (((OperationStatus) obj) instanceof OperationStatus.Success) {
            this.this$0.getSendStatus().postValue("200");
        } else {
            this.label = 2;
            if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(GlobalKt.PASSWORD_RECOVERY_SEND_ERROR), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
