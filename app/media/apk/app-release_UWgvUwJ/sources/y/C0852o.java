package y;

import android.app.Dialog;
import android.view.View;
/* renamed from: y.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0852o extends n1.C {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ r f6108g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ DialogInterface$OnCancelListenerC0853p f6109h;

    public C0852o(DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p, r rVar) {
        this.f6109h = dialogInterface$OnCancelListenerC0853p;
        this.f6108g = rVar;
    }

    @Override // n1.C
    public final View v(int i3) {
        this.f6108g.w();
        Dialog dialog = this.f6109h.f6118b0;
        if (dialog != null) {
            return dialog.findViewById(i3);
        }
        return null;
    }

    @Override // n1.C
    public final boolean w() {
        this.f6108g.w();
        return this.f6109h.f6122f0;
    }
}
