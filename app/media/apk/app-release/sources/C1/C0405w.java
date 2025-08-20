package c1;

import com.google.protobuf.AbstractC0482m;
/* renamed from: c1.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0405w {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0482m f3781a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3782b;

    /* renamed from: c  reason: collision with root package name */
    public final Q0.e f3783c;
    public final Q0.e d;

    /* renamed from: e  reason: collision with root package name */
    public final Q0.e f3784e;

    public C0405w(AbstractC0482m abstractC0482m, boolean z3, Q0.e eVar, Q0.e eVar2, Q0.e eVar3) {
        this.f3781a = abstractC0482m;
        this.f3782b = z3;
        this.f3783c = eVar;
        this.d = eVar2;
        this.f3784e = eVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0405w.class != obj.getClass()) {
            return false;
        }
        C0405w c0405w = (C0405w) obj;
        if (this.f3782b != c0405w.f3782b || !this.f3781a.equals(c0405w.f3781a) || !this.f3783c.equals(c0405w.f3783c) || !this.d.equals(c0405w.d)) {
            return false;
        }
        return this.f3784e.equals(c0405w.f3784e);
    }

    public final int hashCode() {
        int hashCode = this.f3783c.f1313a.hashCode();
        int hashCode2 = this.d.f1313a.hashCode();
        return this.f3784e.f1313a.hashCode() + ((hashCode2 + ((hashCode + (((this.f3781a.hashCode() * 31) + (this.f3782b ? 1 : 0)) * 31)) * 31)) * 31);
    }
}
