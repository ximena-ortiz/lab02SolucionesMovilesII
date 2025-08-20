package y;

import android.app.Dialog;
import android.content.DialogInterface;
/* renamed from: y.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterface$OnDismissListenerC0851n implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DialogInterface$OnCancelListenerC0853p f6107a;

    public DialogInterface$OnDismissListenerC0851n(DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p) {
        this.f6107a = dialogInterface$OnCancelListenerC0853p;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p = this.f6107a;
        Dialog dialog = dialogInterface$OnCancelListenerC0853p.f6118b0;
        if (dialog != null) {
            dialogInterface$OnCancelListenerC0853p.onDismiss(dialog);
        }
    }
}
