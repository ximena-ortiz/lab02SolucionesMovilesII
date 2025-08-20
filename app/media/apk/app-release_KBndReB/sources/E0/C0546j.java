package e0;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import com.google.android.gms.common.internal.F;
import y.AbstractActivityC0859w;
import y.C0858v;
import y.DialogInterface$OnCancelListenerC0853p;
/* renamed from: e0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0546j extends DialogInterface$OnCancelListenerC0853p {

    /* renamed from: g0  reason: collision with root package name */
    public AlertDialog f4760g0;

    /* renamed from: h0  reason: collision with root package name */
    public DialogInterface.OnCancelListener f4761h0;

    /* renamed from: i0  reason: collision with root package name */
    public AlertDialog f4762i0;

    @Override // y.DialogInterface$OnCancelListenerC0853p
    public final Dialog J() {
        AbstractActivityC0859w abstractActivityC0859w;
        AlertDialog alertDialog = this.f4760g0;
        if (alertDialog == null) {
            this.f6114X = false;
            if (this.f4762i0 == null) {
                C0858v c0858v = this.f6169t;
                if (c0858v == null) {
                    abstractActivityC0859w = null;
                } else {
                    abstractActivityC0859w = c0858v.f6178h;
                }
                F.h(abstractActivityC0859w);
                this.f4762i0 = new AlertDialog.Builder(abstractActivityC0859w).create();
            }
            return this.f4762i0;
        }
        return alertDialog;
    }

    @Override // y.DialogInterface$OnCancelListenerC0853p, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f4761h0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
