package B;

import androidx.lifecycle.r;
import androidx.lifecycle.y;
import androidx.lifecycle.z;
import d0.e;
import n1.C;
/* loaded from: classes.dex */
public final class a extends y {

    /* renamed from: l  reason: collision with root package name */
    public final e f49l;

    /* renamed from: m  reason: collision with root package name */
    public r f50m;

    /* renamed from: n  reason: collision with root package name */
    public b f51n;

    public a(e eVar) {
        this.f49l = eVar;
        if (eVar.f4611a == null) {
            eVar.f4611a = this;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @Override // androidx.lifecycle.y
    public final void e() {
        e eVar = this.f49l;
        eVar.f4612b = true;
        eVar.d = false;
        eVar.f4613c = false;
        eVar.f4618i.drainPermits();
        eVar.a();
        eVar.f4616g = new C.a(eVar);
        eVar.c();
    }

    @Override // androidx.lifecycle.y
    public final void f() {
        this.f49l.f4612b = false;
    }

    @Override // androidx.lifecycle.y
    public final void g(z zVar) {
        super.g(zVar);
        this.f50m = null;
        this.f51n = null;
    }

    public final void i() {
        r rVar = this.f50m;
        b bVar = this.f51n;
        if (rVar != null && bVar != null) {
            super.g(bVar);
            d(rVar, bVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        C.f(this.f49l, sb);
        sb.append("}}");
        return sb.toString();
    }
}
