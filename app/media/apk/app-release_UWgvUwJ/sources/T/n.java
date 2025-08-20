package t;

import android.view.WindowInsets;
/* loaded from: classes.dex */
public class n extends m {

    /* renamed from: k  reason: collision with root package name */
    public o.b f5685k;

    public n(s sVar, WindowInsets windowInsets) {
        super(sVar, windowInsets);
        this.f5685k = null;
    }

    @Override // t.r
    public s b() {
        return s.a(null, this.f5683c.consumeStableInsets());
    }

    @Override // t.r
    public s c() {
        return s.a(null, this.f5683c.consumeSystemWindowInsets());
    }

    @Override // t.r
    public final o.b f() {
        if (this.f5685k == null) {
            WindowInsets windowInsets = this.f5683c;
            this.f5685k = o.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f5685k;
    }

    @Override // t.r
    public boolean h() {
        return this.f5683c.isConsumed();
    }

    @Override // t.r
    public void l(o.b bVar) {
        this.f5685k = bVar;
    }
}
