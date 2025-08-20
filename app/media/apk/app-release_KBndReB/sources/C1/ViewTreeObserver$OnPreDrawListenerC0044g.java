package C1;

import android.view.ViewTreeObserver;
/* renamed from: C1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserver$OnPreDrawListenerC0044g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0045h f274b;

    public ViewTreeObserver$OnPreDrawListenerC0044g(C0045h c0045h, u uVar) {
        this.f274b = c0045h;
        this.f273a = uVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C0045h c0045h = this.f274b;
        if (c0045h.f280g && c0045h.f278e != null) {
            this.f273a.getViewTreeObserver().removeOnPreDrawListener(this);
            c0045h.f278e = null;
        }
        return c0045h.f280g;
    }
}
