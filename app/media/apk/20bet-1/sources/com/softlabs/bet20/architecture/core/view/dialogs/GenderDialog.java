package com.softlabs.bet20.architecture.core.view.dialogs;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.DialogGenderBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GenderDialog.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0017J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/GenderDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "_binding", "Lcom/softlabs/bet20/databinding/DialogGenderBinding;", "binding", "getBinding", "()Lcom/softlabs/bet20/databinding/DialogGenderBinding;", "gender", "", "getGender", "()I", "setGender", "(I)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/view/dialogs/GenderDialog$OnGenderDoneListener;", "getListener", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/GenderDialog$OnGenderDoneListener;", "setListener", "(Lcom/softlabs/bet20/architecture/core/view/dialogs/GenderDialog$OnGenderDoneListener;)V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDestroy", "", "onStart", "selectFemale", "selectMale", "updateView", "OnGenderDoneListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GenderDialog extends DialogFragment {
    public static final int $stable = 8;
    private DialogGenderBinding _binding;
    private int gender = 1;
    private OnGenderDoneListener listener;

    /* compiled from: GenderDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/GenderDialog$OnGenderDoneListener;", "", "onDone", "", "gender", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnGenderDoneListener {
        void onDone(int i);
    }

    public final OnGenderDoneListener getListener() {
        return this.listener;
    }

    public final void setListener(OnGenderDoneListener onGenderDoneListener) {
        this.listener = onGenderDoneListener;
    }

    public final int getGender() {
        return this.gender;
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    private final DialogGenderBinding getBinding() {
        return this._binding;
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

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Button button;
        this._binding = DialogGenderBinding.inflate(LayoutInflater.from(getContext()));
        int i = this.gender;
        if (i == 1) {
            selectMale();
        } else if (i == 2) {
            selectFemale();
        }
        DialogGenderBinding binding = getBinding();
        if (binding != null) {
            binding.maleLayout.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            binding.maleLayout.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.GenderDialog$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenderDialog.onCreateDialog$lambda$5$lambda$1(GenderDialog.this, view);
                }
            });
            binding.femaleLayout.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            binding.femaleLayout.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.GenderDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenderDialog.onCreateDialog$lambda$5$lambda$2(GenderDialog.this, view);
                }
            });
            binding.noButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            DialogGenderBinding binding2 = getBinding();
            if (binding2 != null && (button = binding2.noButton) != null) {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.GenderDialog$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GenderDialog.onCreateDialog$lambda$5$lambda$3(GenderDialog.this, view);
                    }
                });
            }
            binding.yesButton.setText(R.string.done);
            binding.yesButton.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.GenderDialog$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenderDialog.onCreateDialog$lambda$5$lambda$4(GenderDialog.this, view);
                }
            });
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        DialogGenderBinding binding3 = getBinding();
        AlertDialog create = builder.setView(binding3 != null ? binding3.getRoot() : null).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$1(GenderDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.gender = 1;
        this$0.selectMale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$2(GenderDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.gender = 2;
        this$0.selectFemale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$3(GenderDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5$lambda$4(GenderDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnGenderDoneListener onGenderDoneListener = this$0.listener;
        if (onGenderDoneListener != null) {
            onGenderDoneListener.onDone(this$0.gender);
        }
        this$0.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.drawable.bg_dialog_invalid_inset);
        }
        updateView();
        View inflate = inflater.inflate(R.layout.dialog_gender, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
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

    private final void selectMale() {
        DialogGenderBinding binding = getBinding();
        if (binding != null) {
            binding.maleRadioButton.setChecked(true);
            binding.femaleRadioButton.setChecked(false);
            binding.maleTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.dtGreen));
            binding.femaleTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.dtGrayFont));
        }
    }

    private final void selectFemale() {
        DialogGenderBinding binding = getBinding();
        if (binding != null) {
            binding.femaleRadioButton.setChecked(true);
            binding.maleRadioButton.setChecked(false);
            binding.femaleTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.dtGreen));
            binding.maleTextView.setTextColor(ContextCompat.getColor(requireContext(), R.color.dtGrayFont));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }
}
