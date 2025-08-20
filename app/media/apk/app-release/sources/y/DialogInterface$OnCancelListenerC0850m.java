package y;

import android.app.Dialog;
import android.content.DialogInterface;
/* renamed from: y.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterface$OnCancelListenerC0850m implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DialogInterface$OnCancelListenerC0853p f6106a;

    public DialogInterface$OnCancelListenerC0850m(DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p) {
        this.f6106a = dialogInterface$OnCancelListenerC0853p;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p = this.f6106a;
        Dialog dialog = dialogInterface$OnCancelListenerC0853p.f6118b0;
        if (dialog != null) {
            dialogInterface$OnCancelListenerC0853p.onCancel(dialog);
        }
    }
}
