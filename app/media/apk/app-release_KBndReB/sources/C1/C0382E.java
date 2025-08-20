package c1;

import M0.I;
import W0.H;
import W1.C0173z;
import Y0.C0186m;
import a1.AbstractC0230h;
import a1.C0231i;
import a1.C0232j;
import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.F0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n1.K0;
import n1.L0;
import n1.N0;
import n1.O0;
import p0.AbstractC0708h;
/* renamed from: c1.E  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0382E extends AbstractC0384b {
    public static final C0480l u = AbstractC0482m.f4525b;

    /* renamed from: r  reason: collision with root package name */
    public final C0173z f3693r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3694s;

    /* renamed from: t  reason: collision with root package name */
    public AbstractC0482m f3695t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0382E(c1.C0396n r10, d1.C0514f r11, W1.C0173z r12, c1.C0401s r13) {
        /*
            r9 = this;
            Y1.d0 r0 = n1.C.d
            if (r0 != 0) goto L42
            java.lang.Class<n1.C> r1 = n1.C.class
            monitor-enter(r1)
            Y1.d0 r0 = n1.C.d     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L41
            E1.b r0 = Y1.d0.c()     // Catch: java.lang.Throwable -> L3f
            Y1.c0 r2 = Y1.c0.f2456c     // Catch: java.lang.Throwable -> L3f
            r0.d = r2     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "google.firestore.v1.Firestore"
            java.lang.String r3 = "Write"
            java.lang.String r2 = Y1.d0.b(r2, r3)     // Catch: java.lang.Throwable -> L3f
            r0.f506g = r2     // Catch: java.lang.Throwable -> L3f
            r2 = 1
            r0.f503a = r2     // Catch: java.lang.Throwable -> L3f
            n1.N0 r2 = n1.N0.y()     // Catch: java.lang.Throwable -> L3f
            com.google.protobuf.x r3 = f2.AbstractC0562c.f4792a     // Catch: java.lang.Throwable -> L3f
            f2.b r3 = new f2.b     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3f
            r0.f504b = r3     // Catch: java.lang.Throwable -> L3f
            n1.O0 r2 = n1.O0.w()     // Catch: java.lang.Throwable -> L3f
            f2.b r3 = new f2.b     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3f
            r0.f505c = r3     // Catch: java.lang.Throwable -> L3f
            Y1.d0 r0 = r0.i()     // Catch: java.lang.Throwable -> L3f
            n1.C.d = r0     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r10 = move-exception
            goto L44
        L41:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
        L42:
            r4 = r0
            goto L46
        L44:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3f
            throw r10
        L46:
            d1.e r6 = d1.EnumC0513e.d
            d1.e r7 = d1.EnumC0513e.f4639c
            r2 = r9
            r3 = r10
            r5 = r11
            r8 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10 = 0
            r9.f3694s = r10
            com.google.protobuf.l r10 = c1.C0382E.u
            r9.f3695t = r10
            r9.f3693r = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.C0382E.<init>(c1.n, d1.f, W1.z, c1.s):void");
    }

    @Override // c1.AbstractC0384b
    public final void e(AbstractC0458a abstractC0458a) {
        this.f3695t = ((O0) abstractC0458a).x();
        this.f3694s = true;
        C0402t c0402t = ((C0401s) this.f3713l).f3763a;
        C0382E c0382e = c0402t.f3772j;
        AbstractC0482m abstractC0482m = c0382e.f3695t;
        C0186m c0186m = c0402t.f3766c;
        c0186m.f2353a.S("Set stream token", new E.g(23, c0186m, abstractC0482m));
        Iterator it = c0402t.f3774l.iterator();
        while (it.hasNext()) {
            c0382e.j(((C0231i) it.next()).d);
        }
    }

    @Override // c1.AbstractC0384b
    public final void f(AbstractC0458a abstractC0458a) {
        boolean z3;
        O0 o02 = (O0) abstractC0458a;
        this.f3695t = o02.x();
        this.f3712k.f4672f = 0L;
        F0 v3 = o02.v();
        this.f3693r.getClass();
        Z0.n u3 = C0173z.u(v3);
        int z4 = o02.z();
        ArrayList arrayList = new ArrayList(z4);
        for (int i3 = 0; i3 < z4; i3++) {
            arrayList.add(C0173z.r(o02.y(i3), u3));
        }
        C0402t c0402t = ((C0401s) this.f3713l).f3763a;
        C0231i c0231i = (C0231i) c0402t.f3774l.poll();
        AbstractC0482m abstractC0482m = c0402t.f3772j.f3695t;
        if (c0231i.d.size() == arrayList.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        List list = c0231i.d;
        AbstractC0708h.B("Mutations sent %d must equal results received %d", z3, Integer.valueOf(list.size()), Integer.valueOf(arrayList.size()));
        Q0.c cVar = Z0.g.f2645a;
        for (int i4 = 0; i4 < list.size(); i4++) {
            cVar = cVar.l(((AbstractC0230h) list.get(i4)).f2696a, ((C0232j) arrayList.get(i4)).f2702a);
        }
        I i5 = new I(c0231i, u3, arrayList, abstractC0482m, cVar, 1);
        H e3 = ((W0.y) c0402t.f3765b.f5300b).e();
        e3.a("handleSuccessfulWrite");
        C0231i c0231i2 = (C0231i) i5.f957b;
        e3.f(c0231i2.f2699a, null);
        e3.j(c0231i2.f2699a);
        C0186m c0186m = e3.f1792a;
        e3.b((Q0.c) c0186m.f2353a.R("Acknowledge batch", new A1.g(10, c0186m, i5)), null);
        c0402t.c();
    }

    @Override // c1.AbstractC0384b
    public final void g() {
        this.f3694s = false;
        super.g();
    }

    @Override // c1.AbstractC0384b
    public final void h() {
        if (this.f3694s) {
            j(Collections.emptyList());
        }
    }

    public final void j(List list) {
        AbstractC0708h.B("Writing mutations requires an opened stream", c(), new Object[0]);
        AbstractC0708h.B("Handshake must be complete before writing mutations", this.f3694s, new Object[0]);
        L0 z3 = N0.z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            K0 M = this.f3693r.M((AbstractC0230h) it.next());
            z3.d();
            N0.x((N0) z3.f4420b, M);
        }
        AbstractC0482m abstractC0482m = this.f3695t;
        z3.d();
        N0.w((N0) z3.f4420b, abstractC0482m);
        i((N0) z3.b());
    }
}
