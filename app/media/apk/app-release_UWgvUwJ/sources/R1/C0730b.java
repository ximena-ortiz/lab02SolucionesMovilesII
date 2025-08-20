package r1;

import W1.r;
import Y0.C0191s;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import s1.C0739a;
import y0.C0881n;
/* renamed from: r1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0730b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0733e f5608a;

    /* renamed from: b  reason: collision with root package name */
    public final C0881n f5609b;

    /* renamed from: c  reason: collision with root package name */
    public final LatLng f5610c;
    public final LatLng d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5611e;

    /* renamed from: f  reason: collision with root package name */
    public r f5612f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0736h f5613g;

    public C0730b(C0736h c0736h, C0733e c0733e, LatLng latLng, LatLng latLng2) {
        this.f5613g = c0736h;
        this.f5608a = c0733e;
        this.f5609b = c0733e.f5625a;
        this.f5610c = latLng;
        this.d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f5611e) {
            C0736h c0736h = this.f5613g;
            C0191s c0191s = c0736h.f5645j;
            C0881n c0881n = this.f5609b;
            c0191s.a(c0881n);
            c0736h.f5648m.a(c0881n);
            C0739a c0739a = (C0739a) this.f5612f.f2155b.get(c0881n);
            if (c0739a != null && c0739a.f5656a.remove(c0881n)) {
                c0739a.f5657b.f2155b.remove(c0881n);
                c0881n.getClass();
                try {
                    c0881n.f6237a.zzo();
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        this.f5608a.f5626b = this.d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LatLng latLng;
        C0881n c0881n;
        LatLng latLng2 = this.d;
        if (latLng2 != null && (latLng = this.f5610c) != null && (c0881n = this.f5609b) != null) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            double d = latLng2.f4225a;
            double d3 = latLng.f4225a;
            double d4 = animatedFraction;
            double d5 = ((d - d3) * d4) + d3;
            double d6 = latLng2.f4226b - latLng.f4226b;
            if (Math.abs(d6) > 180.0d) {
                d6 -= Math.signum(d6) * 360.0d;
            }
            c0881n.c(new LatLng(d5, (d6 * d4) + latLng.f4226b));
        }
    }
}
