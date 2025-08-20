package W0;

import T0.InterfaceC0119q;
import b2.C0348d;
import b2.C0366v;
import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.api.internal.C0432t;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.internal.Q;
import com.google.android.gms.common.api.internal.S;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import x0.AbstractC0832d;
/* renamed from: W0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0136i {

    /* renamed from: a  reason: collision with root package name */
    public int f1858a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1859b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1860c;
    public Object d;

    public C0432t a() {
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (((InterfaceC0433u) this.f1859b) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.a("Must set register function", z3);
        if (((InterfaceC0433u) this.f1860c) != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        com.google.android.gms.common.internal.F.a("Must set unregister function", z4);
        if (((C0429p) this.d) != null) {
            z5 = true;
        }
        com.google.android.gms.common.internal.F.a("Must set holder", z5);
        C0427n c0427n = ((C0429p) this.d).f4043c;
        com.google.android.gms.common.internal.F.i(c0427n, "Key must not be null");
        return new C0432t(new Q(this, (C0429p) this.d, this.f1858a), new S(this, c0427n));
    }

    public void b(boolean z3, C0366v c0366v, L2.d dVar, boolean z4) {
        boolean z5;
        AbstractC0832d.h(dVar, "source");
        int min = Math.min(c0366v.f3596c, ((C0366v) c0366v.f3599g.d).f3596c);
        L2.d dVar2 = c0366v.f3594a;
        if (dVar2.f910b > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = (int) dVar.f910b;
        if (!z5 && min >= i3) {
            c0366v.b(i3, dVar, z3);
        } else {
            if (!z5 && min > 0) {
                c0366v.b(min, dVar, false);
            }
            dVar2.c(dVar, (int) dVar.f910b);
            c0366v.f3598f = z3 | c0366v.f3598f;
        }
        if (z4) {
            try {
                ((C0348d) this.f1860c).flush();
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    public void c(List list) {
        Iterator it = list.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            O o3 = (O) it.next();
            C0135h c0135h = (C0135h) ((HashMap) this.f1860c).get(o3.f1831a);
            if (c0135h != null) {
                Iterator it2 = c0135h.f1856a.iterator();
                while (it2.hasNext()) {
                    if (((D) it2.next()).b(o3)) {
                        z3 = true;
                    }
                }
                c0135h.f1857b = o3;
            }
        }
        if (z3) {
            d();
        }
    }

    public void d() {
        Iterator it = ((HashSet) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC0119q) it.next()).a(null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, C1.D] */
    public void e(C0366v c0366v, int i3) {
        if (c0366v == 0) {
            ((C0366v) this.d).a(i3);
            f();
            return;
        }
        c0366v.a(i3);
        ?? obj = new Object();
        c0366v.c(Math.min(c0366v.f3596c, ((C0366v) c0366v.f3599g.d).f3596c), obj);
        if (obj.f244a > 0) {
            try {
                ((C0348d) this.f1860c).flush();
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, C1.D] */
    public void f() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f1859b
            b2.m r0 = (b2.C0357m) r0
            b2.v[] r1 = r0.k()
            java.util.List r2 = java.util.Arrays.asList(r1)
            java.util.Collections.shuffle(r2)
            java.lang.Object r2 = r13.d
            b2.v r2 = (b2.C0366v) r2
            int r2 = r2.f3596c
            int r3 = r1.length
        L16:
            r4 = 0
            if (r3 <= 0) goto L6a
            if (r2 <= 0) goto L6a
            float r5 = (float) r2
            float r6 = (float) r3
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            r6 = r4
            r7 = r6
        L26:
            if (r7 >= r3) goto L68
            if (r2 <= 0) goto L68
            r8 = r1[r7]
            int r9 = r8.f3596c
            L2.d r10 = r8.f3594a
            long r11 = r10.f910b
            int r11 = (int) r11
            int r9 = java.lang.Math.min(r9, r11)
            int r9 = java.lang.Math.max(r4, r9)
            int r11 = r8.d
            int r9 = r9 - r11
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.min(r2, r9)
            if (r9 <= 0) goto L4e
            int r11 = r8.d
            int r11 = r11 + r9
            r8.d = r11
            int r2 = r2 - r9
        L4e:
            int r9 = r8.f3596c
            long r10 = r10.f910b
            int r10 = (int) r10
            int r9 = java.lang.Math.min(r9, r10)
            int r9 = java.lang.Math.max(r4, r9)
            int r10 = r8.d
            int r9 = r9 - r10
            if (r9 <= 0) goto L65
            int r9 = r6 + 1
            r1[r6] = r8
            r6 = r9
        L65:
            int r7 = r7 + 1
            goto L26
        L68:
            r3 = r6
            goto L16
        L6a:
            C1.D r1 = new C1.D
            r1.<init>()
            b2.v[] r0 = r0.k()
            int r2 = r0.length
            r3 = r4
        L75:
            if (r3 >= r2) goto L83
            r5 = r0[r3]
            int r6 = r5.d
            r5.c(r6, r1)
            r5.d = r4
            int r3 = r3 + 1
            goto L75
        L83:
            int r0 = r1.f244a
            if (r0 <= 0) goto L96
            java.lang.Object r0 = r13.f1860c     // Catch: java.io.IOException -> L8f
            b2.d r0 = (b2.C0348d) r0     // Catch: java.io.IOException -> L8f
            r0.flush()     // Catch: java.io.IOException -> L8f
            goto L96
        L8f:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.C0136i.f():void");
    }
}
