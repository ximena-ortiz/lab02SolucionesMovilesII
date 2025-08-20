package com.google.protobuf;
/* loaded from: classes.dex */
public abstract class E implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final G f4419a;

    /* renamed from: b  reason: collision with root package name */
    public G f4420b;

    public E(G g3) {
        this.f4419a = g3;
        if (!g3.n()) {
            this.f4420b = g3.q();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void e(Object obj, Object obj2) {
        C0491q0 c0491q0 = C0491q0.f4558c;
        c0491q0.getClass();
        c0491q0.a(obj.getClass()).e(obj, obj2);
    }

    public final G b() {
        G c3 = c();
        c3.getClass();
        if (G.m(c3, true)) {
            return c3;
        }
        throw new G0();
    }

    public final G c() {
        if (!this.f4420b.n()) {
            return this.f4420b;
        }
        G g3 = this.f4420b;
        g3.getClass();
        C0491q0 c0491q0 = C0491q0.f4558c;
        c0491q0.getClass();
        c0491q0.a(g3.getClass()).j(g3);
        g3.o();
        return this.f4420b;
    }

    public final Object clone() {
        E e3 = (E) this.f4419a.j(5);
        e3.f4420b = c();
        return e3;
    }

    public final void d() {
        if (!this.f4420b.n()) {
            G q3 = this.f4419a.q();
            e(q3, this.f4420b);
            this.f4420b = q3;
        }
    }
}
