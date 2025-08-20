package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import android.view.View;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.dialogs.DefaultErrorDialog;
import com.softlabs.bet20.databinding.FragmentForgotBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForgotPasswordFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$2", f = "ForgotPasswordFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ForgotPasswordFragment$initObservers$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ForgotPasswordFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordFragment$initObservers$2(ForgotPasswordFragment forgotPasswordFragment, Continuation<? super ForgotPasswordFragment$initObservers$2> continuation) {
        super(2, continuation);
        this.this$0 = forgotPasswordFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForgotPasswordFragment$initObservers$2 forgotPasswordFragment$initObservers$2 = new ForgotPasswordFragment$initObservers$2(this.this$0, continuation);
        forgotPasswordFragment$initObservers$2.L$0 = obj;
        return forgotPasswordFragment$initObservers$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((ForgotPasswordFragment$initObservers$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentForgotBinding binding;
        FragmentForgotBinding binding2;
        FragmentForgotBinding binding3;
        PasswordRecoveryViewModel viewModel;
        PasswordRecoveryViewModel viewModel2;
        NavigationUtil navigationUtil;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String text = ((ErrorMessageResourceType) this.L$0).getText();
        int hashCode = text.hashCode();
        if (hashCode != -988942480) {
            if (hashCode != -570394548) {
                if (hashCode == 1329037601 && text.equals(GlobalKt.PASSWORD_RECOVERY_TOKEN_ERROR)) {
                    viewModel = this.this$0.getViewModel();
                    if (viewModel.isUserRemembered()) {
                        navigationUtil = this.this$0.getNavigationUtil();
                        NavigationUtil.navigateToPin$default(navigationUtil, null, null, null, null, null, 31, null);
                    } else {
                        ForgotPasswordFragment forgotPasswordFragment = this.this$0;
                        viewModel2 = forgotPasswordFragment.getViewModel();
                        forgotPasswordFragment.showLinkExpired(viewModel2.getLoginConfigurationModel());
                    }
                }
            } else if (text.equals(GlobalKt.PASSWORD_RECOVERY_ERROR)) {
                binding3 = this.this$0.getBinding();
                binding3.resetBtn.endAnimation();
                DefaultErrorDialog defaultErrorDialog = new DefaultErrorDialog();
                final ForgotPasswordFragment forgotPasswordFragment2 = this.this$0;
                defaultErrorDialog.setCustomListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$2$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ForgotPasswordFragment$initObservers$2.invokeSuspend$lambda$0(ForgotPasswordFragment.this, view);
                    }
                });
                defaultErrorDialog.show(this.this$0.requireFragmentManager(), "DefaultErrorDialog");
            }
        } else if (text.equals(GlobalKt.PASSWORD_RECOVERY_SEND_ERROR)) {
            new DefaultErrorDialog().show(this.this$0.requireFragmentManager(), "DefaultErrorDialog");
        }
        binding = this.this$0.getBinding();
        binding.restoreBtn.endAnimation();
        binding2 = this.this$0.getBinding();
        binding2.resetBtn.endAnimation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(ForgotPasswordFragment forgotPasswordFragment, View view) {
        PasswordRecoveryViewModel viewModel;
        FragmentForgotBinding binding;
        viewModel = forgotPasswordFragment.getViewModel();
        binding = forgotPasswordFragment.getBinding();
        viewModel.resetPassword(String.valueOf(binding.repeatPasswordEditText.getText()));
    }
}
