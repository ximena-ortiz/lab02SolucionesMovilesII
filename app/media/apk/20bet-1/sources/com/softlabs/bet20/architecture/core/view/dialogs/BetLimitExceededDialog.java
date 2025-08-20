package com.softlabs.bet20.architecture.core.view.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitExceededDialog.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/BetLimitExceededDialog;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/DefaultDialog;", "dialogModel", "Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;", "(Lcom/softlabs/bet20/architecture/core/view/dialogs/dialogModels/DefaultDialogModel;)V", "onStop", "", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetLimitExceededDialog extends DefaultDialog {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetLimitExceededDialog(DefaultDialogModel dialogModel) {
        super(dialogModel);
        Intrinsics.checkNotNullParameter(dialogModel, "dialogModel");
    }

    @Override // com.softlabs.bet20.architecture.core.view.dialogs.DefaultDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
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
