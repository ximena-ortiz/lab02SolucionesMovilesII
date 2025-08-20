package com.softlabs.bet20.architecture.core.view.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DeleteBetDialog.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0017J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/DeleteBetDialog;", "Landroidx/fragment/app/DialogFragment;", "isDismiss", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/view/dialogs/DeleteBetDialog$OnDeleteDialogActionListener;", "getListener", "()Lcom/softlabs/bet20/architecture/core/view/dialogs/DeleteBetDialog$OnDeleteDialogActionListener;", "setListener", "(Lcom/softlabs/bet20/architecture/core/view/dialogs/DeleteBetDialog$OnDeleteDialogActionListener;)V", "noButton", "Landroid/widget/TextView;", "yesButton", "Landroid/widget/Button;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onStart", "updateView", "OnDeleteDialogActionListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DeleteBetDialog extends DialogFragment {
    public static final int $stable = 8;
    private final Function0<Unit> isDismiss;
    private OnDeleteDialogActionListener listener;
    private TextView noButton;
    private Button yesButton;

    /* compiled from: DeleteBetDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/DeleteBetDialog$OnDeleteDialogActionListener;", "", "onDelete", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnDeleteDialogActionListener {
        void onDelete();
    }

    public DeleteBetDialog(Function0<Unit> isDismiss) {
        Intrinsics.checkNotNullParameter(isDismiss, "isDismiss");
        this.isDismiss = isDismiss;
    }

    public final OnDeleteDialogActionListener getListener() {
        return this.listener;
    }

    public final void setListener(OnDeleteDialogActionListener onDeleteDialogActionListener) {
        this.listener = onDeleteDialogActionListener;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.drawable.bg_dialog_delete_bet_inset);
        }
        updateView();
        View inflate = inflater.inflate(R.layout.dialog_delete_bet, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.noButton);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        TextView textView = (TextView) findViewById;
        this.noButton = textView;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noButton");
            textView = null;
        }
        textView.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        TextView textView2 = this.noButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noButton");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.DeleteBetDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeleteBetDialog.onCreateView$lambda$1(DeleteBetDialog.this, view);
            }
        });
        View findViewById2 = inflate.findViewById(R.id.yesButton);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        Button button2 = (Button) findViewById2;
        this.yesButton = button2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yesButton");
            button2 = null;
        }
        button2.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        Button button3 = this.yesButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("yesButton");
        } else {
            button = button3;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.DeleteBetDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeleteBetDialog.onCreateView$lambda$2(DeleteBetDialog.this, view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(DeleteBetDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(DeleteBetDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnDeleteDialogActionListener onDeleteDialogActionListener = this$0.listener;
        if (onDeleteDialogActionListener != null) {
            onDeleteDialogActionListener.onDelete();
        }
        this$0.dismiss();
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.isDismiss.invoke();
        super.onDestroy();
    }
}
