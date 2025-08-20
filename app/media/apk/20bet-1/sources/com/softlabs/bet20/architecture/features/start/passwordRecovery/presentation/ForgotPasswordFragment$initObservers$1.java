package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import android.view.View;
import com.softlabs.bet20.architecture.core.view.dialogs.DefaultErrorDialog;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.databinding.FragmentForgotBinding;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForgotPasswordFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForgotPasswordFragment$initObservers$1 extends Lambda implements Function1<OperationStatus<? extends LoginConfigurationModel>, Unit> {
    final /* synthetic */ ForgotPasswordFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordFragment$initObservers$1(ForgotPasswordFragment forgotPasswordFragment) {
        super(1);
        this.this$0 = forgotPasswordFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OperationStatus<? extends LoginConfigurationModel> operationStatus) {
        invoke2((OperationStatus<LoginConfigurationModel>) operationStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(OperationStatus<LoginConfigurationModel> operationStatus) {
        FragmentForgotBinding binding;
        if (operationStatus instanceof OperationStatus.Success) {
            binding = this.this$0.getBinding();
            binding.progressBar.setVisibility(8);
            this.this$0.checkTokenExistence((LoginConfigurationModel) ((OperationStatus.Success) operationStatus).getData());
        } else if (operationStatus instanceof OperationStatus.Error) {
            new DefaultErrorDialog().show(this.this$0.requireFragmentManager(), "DefaultErrorDialog");
            DefaultErrorDialog defaultErrorDialog = new DefaultErrorDialog();
            final ForgotPasswordFragment forgotPasswordFragment = this.this$0;
            defaultErrorDialog.setCustomListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ForgotPasswordFragment$initObservers$1.invoke$lambda$0(ForgotPasswordFragment.this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(ForgotPasswordFragment this$0, View view) {
        PasswordRecoveryViewModel viewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        viewModel = this$0.getViewModel();
        viewModel.getOrLoadLoginConfig();
    }
}
