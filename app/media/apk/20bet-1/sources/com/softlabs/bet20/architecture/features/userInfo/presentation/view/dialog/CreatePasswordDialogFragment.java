package com.softlabs.bet20.architecture.features.userInfo.presentation.view.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CreatePasswordDialogFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/dialog/CreatePasswordDialogFragment;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/DefaultDialog;", "defaultDialogModel", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;", "(Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;)V", "cancelListener", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/dialog/OnCancelDialogListener;", "getCancelListener", "()Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/dialog/OnCancelDialogListener;", "setCancelListener", "(Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/dialog/OnCancelDialogListener;)V", "onStop", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CreatePasswordDialogFragment extends DefaultDialog {
    public static final int $stable = 8;
    private OnCancelDialogListener cancelListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatePasswordDialogFragment(DefaultDialogModel defaultDialogModel) {
        super(defaultDialogModel);
        Intrinsics.checkNotNullParameter(defaultDialogModel, "defaultDialogModel");
    }

    public final OnCancelDialogListener getCancelListener() {
        return this.cancelListener;
    }

    public final void setCancelListener(OnCancelDialogListener onCancelDialogListener) {
        this.cancelListener = onCancelDialogListener;
    }

    @Override // com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        OnCancelDialogListener onCancelDialogListener;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isCancelable() && (onCancelDialogListener = this.cancelListener) != null) {
            onCancelDialogListener.onCancelDialog();
        }
        view.bringToFront();
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        super.onStop();
    }
}
