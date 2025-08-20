package y;

import android.util.Log;
import android.view.ViewGroup;
import android.view.animation.Animation;
import d1.RunnableC0515g;
/* renamed from: y.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class animation.Animation$AnimationListenerC0841d implements Animation.AnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6089a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0842e f6090b;

    public animation.Animation$AnimationListenerC0841d(U u, ViewGroup viewGroup, C0842e c0842e) {
        this.f6089a = viewGroup;
        this.f6090b = c0842e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.i.e(animation, "animation");
        C0842e c0842e = this.f6090b;
        ViewGroup viewGroup = this.f6089a;
        viewGroup.post(new RunnableC0515g(3, viewGroup, c0842e));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + ((Object) null) + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.i.e(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.i.e(animation, "animation");
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + ((Object) null) + " has reached onAnimationStart.");
        }
    }
}
