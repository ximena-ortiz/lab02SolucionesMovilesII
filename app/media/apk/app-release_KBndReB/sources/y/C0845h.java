package y;

import W1.C0173z;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.ViewGroup;
import c.C0369b;
/* renamed from: y.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0845h extends T {

    /* renamed from: b  reason: collision with root package name */
    public final C0843f f6098b;

    /* renamed from: c  reason: collision with root package name */
    public AnimatorSet f6099c;

    public C0845h(C0843f c0843f) {
        this.f6098b = c0843f;
    }

    @Override // y.T
    public final void a(ViewGroup container) {
        kotlin.jvm.internal.i.e(container, "container");
        AnimatorSet animatorSet = this.f6099c;
        animatorSet.getClass();
        animatorSet.start();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + ((Object) null) + " has started.");
        }
    }

    @Override // y.T
    public final void b(C0369b backEvent, ViewGroup container) {
        kotlin.jvm.internal.i.e(backEvent, "backEvent");
        kotlin.jvm.internal.i.e(container, "container");
        this.f6099c.getClass();
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        throw null;
    }

    @Override // y.T
    public final void c(ViewGroup container) {
        kotlin.jvm.internal.i.e(container, "container");
        C0843f c0843f = this.f6098b;
        if (c0843f.p()) {
            return;
        }
        Context context = container.getContext();
        kotlin.jvm.internal.i.d(context, "context");
        C0173z M = c0843f.M(context);
        AnimatorSet animatorSet = null;
        if (M != null) {
            animatorSet = (AnimatorSet) M.f2208c;
        }
        this.f6099c = animatorSet;
        throw null;
    }
}
