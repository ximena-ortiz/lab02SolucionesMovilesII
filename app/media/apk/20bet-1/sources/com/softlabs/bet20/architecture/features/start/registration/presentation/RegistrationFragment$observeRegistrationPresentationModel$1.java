package com.softlabs.bet20.architecture.features.start.registration.presentation;

import android.view.View;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModel;
import com.softlabs.bet20.databinding.FragmentRegistrationBinding;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "registrationModel", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationPresentationModel;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationFragment$observeRegistrationPresentationModel$1 extends Lambda implements Function1<OperationStatus<? extends RegistrationPresentationModel>, Unit> {
    final /* synthetic */ RegistrationFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationFragment$observeRegistrationPresentationModel$1(RegistrationFragment registrationFragment) {
        super(1);
        this.this$0 = registrationFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OperationStatus<? extends RegistrationPresentationModel> operationStatus) {
        invoke2((OperationStatus<RegistrationPresentationModel>) operationStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(final OperationStatus<RegistrationPresentationModel> operationStatus) {
        FragmentRegistrationBinding binding;
        RegistrationViewModel model;
        FragmentRegistrationBinding binding2;
        FragmentRegistrationBinding binding3;
        if (operationStatus instanceof OperationStatus.Success) {
            binding2 = this.this$0.getBinding();
            GreenButtonView greenButtonView = binding2.registrationButton;
            final RegistrationFragment registrationFragment = this.this$0;
            greenButtonView.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationFragment$observeRegistrationPresentationModel$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RegistrationFragment$observeRegistrationPresentationModel$1.invoke$lambda$0(RegistrationFragment.this, operationStatus, view);
                }
            });
            OperationStatus.Success success = (OperationStatus.Success) operationStatus;
            this.this$0.initLiveDataAfterSuccessfulLoad((RegistrationPresentationModel) success.getData());
            this.this$0.initSteps((RegistrationPresentationModel) success.getData());
            binding3 = this.this$0.getBinding();
            LoaderModel loader = binding3.loader;
            Intrinsics.checkNotNullExpressionValue(loader, "loader");
            ViewUtilsKt.fadeOutAnimation$default(loader, 0L, 0.0f, 0.0f, 14, null);
        } else if ((operationStatus instanceof OperationStatus.Error) || !(operationStatus instanceof OperationStatus.Loading)) {
        } else {
            binding = this.this$0.getBinding();
            binding.loader.setVisibility(0);
            model = this.this$0.getModel();
            model.loadData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(RegistrationFragment this$0, OperationStatus operationStatus, View view) {
        FragmentRegistrationBinding binding;
        FragmentRegistrationBinding binding2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        binding = this$0.getBinding();
        binding.registrationButton.startAnimation();
        this$0.hideKeyboard();
        binding2 = this$0.getBinding();
        binding2.holder.requestFocus();
        this$0.validate((RegistrationPresentationModel) ((OperationStatus.Success) operationStatus).getData());
    }
}
