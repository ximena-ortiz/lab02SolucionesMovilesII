package y;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
/* renamed from: y.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0844g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6095a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f6096b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0845h f6097c;

    public C0844g(ViewGroup viewGroup, boolean z3, U u, C0845h c0845h) {
        this.f6095a = viewGroup;
        this.f6096b = z3;
        this.f6097c = c0845h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        kotlin.jvm.internal.i.e(anim, "anim");
        this.f6095a.endViewTransition(null);
        if (!this.f6096b) {
            C0843f c0843f = this.f6097c.f6098b;
            throw null;
        }
        throw null;
    }
}
