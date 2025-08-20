package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.data.ResetPasswordRequest;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.PasswordRecoveryUseCase;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PasswordRecoveryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$resetPassword$1", f = "PasswordRecoveryViewModel.kt", i = {}, l = {Opcodes.IINC, Opcodes.F2L}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PasswordRecoveryViewModel$resetPassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ PasswordRecoveryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel$resetPassword$1(PasswordRecoveryViewModel passwordRecoveryViewModel, String str, Continuation<? super PasswordRecoveryViewModel$resetPassword$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryViewModel;
        this.$password = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PasswordRecoveryViewModel$resetPassword$1(this.this$0, this.$password, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryViewModel$resetPassword$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PasswordRecoveryUseCase passwordRecoveryUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            passwordRecoveryUseCase = this.this$0.passwordRecoveryUseCase;
            String token = this.this$0.getToken();
            String str = this.$password;
            this.label = 1;
            obj = passwordRecoveryUseCase.execute(new ResetPasswordRequest(token, str, str), this);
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
            this.this$0.getResetStatus().postValue("200");
        } else {
            this.label = 2;
            if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(GlobalKt.PASSWORD_RECOVERY_ERROR), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
