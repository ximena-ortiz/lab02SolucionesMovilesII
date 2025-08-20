package androidx.lifecycle;

import android.os.Handler;
/* loaded from: classes.dex */
public final class D implements r {

    /* renamed from: i  reason: collision with root package name */
    public static final D f3364i = new D();

    /* renamed from: a  reason: collision with root package name */
    public int f3365a;

    /* renamed from: b  reason: collision with root package name */
    public int f3366b;

    /* renamed from: e  reason: collision with root package name */
    public Handler f3368e;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3367c = true;
    public boolean d = true;

    /* renamed from: f  reason: collision with root package name */
    public final t f3369f = new t(this);

    /* renamed from: g  reason: collision with root package name */
    public final G1.b f3370g = new G1.b(this, 10);

    /* renamed from: h  reason: collision with root package name */
    public final d0.j f3371h = new d0.j(this, 14);

    public final void a() {
        int i3 = this.f3366b + 1;
        this.f3366b = i3;
        if (i3 == 1) {
            if (this.f3367c) {
                this.f3369f.e(EnumC0335k.ON_RESUME);
                this.f3367c = false;
                return;
            }
            Handler handler = this.f3368e;
            kotlin.jvm.internal.i.b(handler);
            handler.removeCallbacks(this.f3370g);
        }
    }

    @Override // androidx.lifecycle.r
    public final t i() {
        return this.f3369f;
    }
}
