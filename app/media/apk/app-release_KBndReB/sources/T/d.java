package t;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f5666a;

    /* renamed from: b  reason: collision with root package name */
    public ViewTreeObserver f5667b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f5668c;

    public d(View view, Runnable runnable) {
        this.f5666a = view;
        this.f5667b = view.getViewTreeObserver();
        this.f5668c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view != null) {
            d dVar = new d(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(dVar);
            view.addOnAttachStateChangeListener(dVar);
            return;
        }
        throw new NullPointerException("view == null");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f5667b.isAlive();
        View view = this.f5666a;
        if (isAlive) {
            this.f5667b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f5668c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f5667b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f5667b.isAlive();
        View view2 = this.f5666a;
        if (isAlive) {
            this.f5667b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
