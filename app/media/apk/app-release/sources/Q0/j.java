package Q0;

import java.util.Comparator;
/* loaded from: classes.dex */
public abstract class j implements h {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1316a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1317b;

    /* renamed from: c  reason: collision with root package name */
    public h f1318c;
    public final h d;

    public j(Object obj, Object obj2, h hVar, h hVar2) {
        this.f1316a = obj;
        this.f1317b = obj2;
        g gVar = g.f1315a;
        this.f1318c = hVar == null ? gVar : hVar;
        this.d = hVar2 == null ? gVar : hVar2;
    }

    @Override // Q0.h
    public final h a() {
        return this.d;
    }

    @Override // Q0.h
    public final h b() {
        return this.f1318c;
    }

    @Override // Q0.h
    public final h c(Object obj, Object obj2, Comparator comparator) {
        j k3;
        int compare = comparator.compare(obj, this.f1316a);
        if (compare < 0) {
            k3 = k(null, null, this.f1318c.c(obj, obj2, comparator), null);
        } else if (compare == 0) {
            k3 = k(obj, obj2, null, null);
        } else {
            k3 = k(null, null, null, this.d.c(obj, obj2, comparator));
        }
        return k3.l();
    }

    @Override // Q0.h
    public final h d(Object obj, Comparator comparator) {
        j jVar;
        j k3;
        j jVar2;
        if (comparator.compare(obj, this.f1316a) < 0) {
            if (!this.f1318c.isEmpty() && !this.f1318c.g() && !((j) this.f1318c).f1318c.g()) {
                jVar2 = n();
            } else {
                jVar2 = this;
            }
            k3 = jVar2.k(null, null, jVar2.f1318c.d(obj, comparator), null);
        } else {
            if (this.f1318c.g()) {
                jVar = p();
            } else {
                jVar = this;
            }
            h hVar = jVar.d;
            if (!hVar.isEmpty() && !hVar.g() && !((j) hVar).f1318c.g()) {
                jVar = jVar.i();
                if (jVar.f1318c.b().g()) {
                    jVar = jVar.p().i();
                }
            }
            if (comparator.compare(obj, jVar.f1316a) == 0) {
                h hVar2 = jVar.d;
                if (hVar2.isEmpty()) {
                    return g.f1315a;
                }
                h f3 = hVar2.f();
                jVar = jVar.k(f3.getKey(), f3.getValue(), null, ((j) hVar2).o());
            }
            k3 = jVar.k(null, null, null, jVar.d.d(obj, comparator));
        }
        return k3.l();
    }

    @Override // Q0.h
    public final h f() {
        if (this.f1318c.isEmpty()) {
            return this;
        }
        return this.f1318c.f();
    }

    @Override // Q0.h
    public final Object getKey() {
        return this.f1316a;
    }

    @Override // Q0.h
    public final Object getValue() {
        return this.f1317b;
    }

    @Override // Q0.h
    public final h h() {
        h hVar = this.d;
        if (hVar.isEmpty()) {
            return this;
        }
        return hVar.h();
    }

    public final j i() {
        int i3;
        int i4;
        h hVar = this.f1318c;
        int i5 = 1;
        if (hVar.g()) {
            i3 = 2;
        } else {
            i3 = 1;
        }
        h e3 = hVar.e(i3, null, null);
        h hVar2 = this.d;
        if (hVar2.g()) {
            i4 = 2;
        } else {
            i4 = 1;
        }
        h e4 = hVar2.e(i4, null, null);
        if (g()) {
            i5 = 2;
        }
        return e(i5, e3, e4);
    }

    @Override // Q0.h
    public final boolean isEmpty() {
        return false;
    }

    @Override // Q0.h
    /* renamed from: j */
    public final j e(int i3, h hVar, h hVar2) {
        if (hVar == null) {
            hVar = this.f1318c;
        }
        if (hVar2 == null) {
            hVar2 = this.d;
        }
        Object obj = this.f1316a;
        Object obj2 = this.f1317b;
        if (i3 == 1) {
            return new j(obj, obj2, hVar, hVar2);
        }
        return new f(obj, obj2, hVar, hVar2);
    }

    public abstract j k(Object obj, Object obj2, h hVar, h hVar2);

    public final j l() {
        j jVar;
        h hVar = this.d;
        if (hVar.g() && !this.f1318c.g()) {
            jVar = (j) hVar.e(m(), e(1, null, ((j) hVar).f1318c), null);
        } else {
            jVar = this;
        }
        if (jVar.f1318c.g() && ((j) jVar.f1318c).f1318c.g()) {
            jVar = jVar.p();
        }
        if (jVar.f1318c.g() && jVar.d.g()) {
            return jVar.i();
        }
        return jVar;
    }

    public abstract int m();

    public final j n() {
        j i3 = i();
        h hVar = i3.d;
        if (hVar.b().g()) {
            j k3 = i3.k(null, null, null, ((j) hVar).p());
            h hVar2 = k3.d;
            return ((j) hVar2.e(k3.m(), k3.e(1, null, ((j) hVar2).f1318c), null)).i();
        }
        return i3;
    }

    public final h o() {
        j jVar;
        if (this.f1318c.isEmpty()) {
            return g.f1315a;
        }
        if (!this.f1318c.g() && !this.f1318c.b().g()) {
            jVar = n();
        } else {
            jVar = this;
        }
        return jVar.k(null, null, ((j) jVar.f1318c).o(), null).l();
    }

    public final j p() {
        return (j) this.f1318c.e(m(), null, e(1, ((j) this.f1318c).d, null));
    }

    public void q(j jVar) {
        this.f1318c = jVar;
    }
}
