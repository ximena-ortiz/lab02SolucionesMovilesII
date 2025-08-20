package e0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.F;
/* renamed from: e0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogFragmentC0538b extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    public AlertDialog f4743a;

    /* renamed from: b  reason: collision with root package name */
    public DialogInterface.OnCancelListener f4744b;

    /* renamed from: c  reason: collision with root package name */
    public AlertDialog f4745c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f4744b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f4743a;
        if (alertDialog == null) {
            setShowsDialog(false);
            if (this.f4745c == null) {
                Activity activity = getActivity();
                F.h(activity);
                this.f4745c = new AlertDialog.Builder(activity).create();
            }
            return this.f4745c;
        }
        return alertDialog;
    }
}
