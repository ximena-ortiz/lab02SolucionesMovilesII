package Q0;
/* loaded from: classes.dex */
public final class i extends j {
    @Override // Q0.h
    public final boolean g() {
        return true;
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
        return new j(obj, obj2, hVar, hVar2);
    }

    @Override // Q0.j
    public final int m() {
        return 1;
    }

    @Override // Q0.h
    public final int size() {
        return this.d.size() + this.f1318c.size() + 1;
    }
}
