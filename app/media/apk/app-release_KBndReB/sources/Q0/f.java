package Q0;
/* loaded from: classes.dex */
public final class f extends j {

    /* renamed from: e  reason: collision with root package name */
    public int f1314e;

    public f(Object obj, Object obj2, h hVar, h hVar2) {
        super(obj, obj2, hVar, hVar2);
        this.f1314e = -1;
    }

    @Override // Q0.h
    public final boolean g() {
        return false;
    }

    @Override // Q0.j
    public final j k(Object obj, Object obj2, h hVar, h hVar2) {
        if (obj == null) {
            obj = this.f1316a;
        }
        if (obj2 == null) {
            obj2 = this.f1317b;
        }
        if (hVar == null) {
            hVar = this.f1318c;
        }
        if (hVar2 == null) {
            hVar2 = this.d;
        }
        return new f(obj, obj2, hVar, hVar2);
    }

    @Override // Q0.j
    public final int m() {
        return 2;
    }

    @Override // Q0.j
    public final void q(j jVar) {
        if (this.f1314e == -1) {
            this.f1318c = jVar;
            return;
        }
        throw new IllegalStateException("Can't set left after using size");
    }

    @Override // Q0.h
    public final int size() {
        if (this.f1314e == -1) {
            this.f1314e = this.d.size() + this.f1318c.size() + 1;
        }
        return this.f1314e;
    }
}
