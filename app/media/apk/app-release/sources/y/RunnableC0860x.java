package y;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
/* renamed from: y.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0860x extends AnimationSet implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f6186a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6187b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6188c;
    public boolean d;

    public RunnableC0860x(Animation animation, ViewGroup viewGroup) {
        super(false);
        this.d = true;
        this.f6186a = viewGroup;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j3, Transformation transformation) {
        this.d = true;
        if (this.f6187b) {
            return !this.f6188c;
        }
        if (!super.getTransformation(j3, transformation)) {
            this.f6187b = true;
            t.d.a(this.f6186a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f6187b;
        ViewGroup viewGroup = this.f6186a;
        if (!z3 && this.d) {
            this.d = false;
            viewGroup.post(this);
            return;
        }
        viewGroup.endViewTransition(null);
        this.f6188c = true;
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j3, Transformation transformation, float f3) {
        this.d = true;
        if (this.f6187b) {
            return !this.f6188c;
        }
        if (!super.getTransformation(j3, transformation, f3)) {
            this.f6187b = true;
            t.d.a(this.f6186a, this);
        }
        return true;
    }
}
