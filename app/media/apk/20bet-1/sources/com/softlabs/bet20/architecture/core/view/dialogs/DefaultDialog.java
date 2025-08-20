package com.softlabs.bet20.architecture.core.view.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.DialogFragment;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DescriptionText;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.DefaultDialogLayoutBinding;
import io.sentry.Session;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
/* compiled from: DefaultDialog.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/DefaultDialog;", "Landroidx/fragment/app/DialogFragment;", "dialogModel", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;", "(Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;)V", "binding", "Lcom/softlabs/bet20/databinding/DefaultDialogLayoutBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/DefaultDialogLayoutBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "getDialogModel", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;", Session.JsonKeys.INIT, "", "data", "onStart", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "updateView", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class DefaultDialog extends DialogFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DefaultDialog.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/DefaultDialogLayoutBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private final DefaultDialogModel dialogModel;

    public final DefaultDialogModel getDialogModel() {
        return this.dialogModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDialog(DefaultDialogModel dialogModel) {
        super(R.layout.default_dialog_layout);
        Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
        this.dialogModel = dialogModel;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(this, new Function1<DefaultDialog, DefaultDialogLayoutBinding>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final DefaultDialogLayoutBinding invoke(DefaultDialog fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return DefaultDialogLayoutBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
    }

    private final DefaultDialogLayoutBinding getBinding() {
        return (DefaultDialogLayoutBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.drawable.bg_dialog_invalid_inset);
        }
        updateView();
        init(this.dialogModel);
    }

    private final void updateView() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 81;
        window.setAttributes(layoutParams);
        window.getAttributes().windowAnimations = R.style.DefaultDialogAnimation;
    }

    private final void init(final DefaultDialogModel defaultDialogModel) {
        DefaultDialogLayoutBinding binding = getBinding();
        if (defaultDialogModel.getAnimationResource() == null) {
            FrameLayout animationHolder = binding.animationHolder;
            Intrinsics.checkNotNullExpressionValue(animationHolder, "animationHolder");
            animationHolder.setVisibility(8);
        } else {
            binding.animationImage.setAnimation(defaultDialogModel.getAnimationResource().intValue());
        }
        binding.titleDialog.setText(getString(defaultDialogModel.getMainTextResource()));
        DescriptionText descriptionTextResource = defaultDialogModel.getDescriptionTextResource();
        if (descriptionTextResource instanceof DescriptionText.DescriptionTextResource) {
            binding.descriptionDialog.setText(getString(((DescriptionText.DescriptionTextResource) defaultDialogModel.getDescriptionTextResource()).getDescriptionText()));
        } else if (descriptionTextResource instanceof DescriptionText.DescriptionTextString) {
            binding.descriptionDialog.setText(((DescriptionText.DescriptionTextString) defaultDialogModel.getDescriptionTextResource()).getDescriptionText());
        }
        if (defaultDialogModel.getCancelButton().isUpperCaseTextFormat()) {
            Button button = binding.noButton;
            String string = getString(defaultDialogModel.getCancelButton().getNameResource());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            button.setText(upperCase);
        } else {
            Button button2 = binding.noButton;
            String string2 = getString(defaultDialogModel.getCancelButton().getNameResource());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            button2.setText(DefaultDialogKt.capitalFirst(string2));
        }
        if (defaultDialogModel.getConfirmButton().isUpperCaseTextFormat()) {
            AppCompatButton appCompatButton = binding.yesButton;
            String string3 = getString(defaultDialogModel.getConfirmButton().getNameResource());
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String upperCase2 = string3.toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            appCompatButton.setText(upperCase2);
        } else {
            AppCompatButton appCompatButton2 = binding.yesButton;
            String string4 = getString(defaultDialogModel.getConfirmButton().getNameResource());
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            appCompatButton2.setText(DefaultDialogKt.capitalFirst(string4));
        }
        binding.noButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        binding.noButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultDialog.init$lambda$3$lambda$1(DefaultDialogModel.this, this, view);
            }
        });
        binding.yesButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        binding.yesButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultDialog.init$lambda$3$lambda$2(DefaultDialogModel.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3$lambda$1(DefaultDialogModel data, DefaultDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> onClick = data.getCancelButton().getOnClick();
        if (onClick != null) {
            onClick.invoke();
        }
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3$lambda$2(DefaultDialogModel data, DefaultDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> onClick = data.getConfirmButton().getOnClick();
        if (onClick != null) {
            onClick.invoke();
        }
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }
}
