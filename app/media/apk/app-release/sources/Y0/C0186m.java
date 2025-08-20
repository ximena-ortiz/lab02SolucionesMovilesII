package Y0;

import W1.C0173z;
import android.util.SparseArray;
import c1.C0405w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: Y0.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0186m implements V0.a {

    /* renamed from: n  reason: collision with root package name */
    public static final long f2352n = TimeUnit.MINUTES.toSeconds(5);

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0708h f2353a;

    /* renamed from: b  reason: collision with root package name */
    public InterfaceC0179f f2354b;

    /* renamed from: c  reason: collision with root package name */
    public x f2355c;
    public InterfaceC0175b d;

    /* renamed from: e  reason: collision with root package name */
    public final C f2356e;

    /* renamed from: f  reason: collision with root package name */
    public L1.m f2357f;

    /* renamed from: g  reason: collision with root package name */
    public final F.e f2358g;

    /* renamed from: h  reason: collision with root package name */
    public final C0173z f2359h;

    /* renamed from: i  reason: collision with root package name */
    public final V f2360i;

    /* renamed from: j  reason: collision with root package name */
    public final InterfaceC0174a f2361j;

    /* renamed from: k  reason: collision with root package name */
    public final SparseArray f2362k;

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f2363l;

    /* renamed from: m  reason: collision with root package name */
    public final C1.D f2364m;

    public C0186m(AbstractC0708h abstractC0708h, F.e eVar, U0.e eVar2) {
        AbstractC0708h.B("LocalStore was passed an unstarted persistence implementation", abstractC0708h.D(), new Object[0]);
        this.f2353a = abstractC0708h;
        this.f2358g = eVar;
        V A3 = abstractC0708h.A();
        this.f2360i = A3;
        this.f2361j = abstractC0708h.t();
        C1.D d = new C1.D(0, A3.i());
        d.f244a += 2;
        this.f2364m = d;
        this.f2356e = abstractC0708h.z();
        C0173z c0173z = new C0173z(4);
        this.f2359h = c0173z;
        this.f2362k = new SparseArray();
        this.f2363l = new HashMap();
        abstractC0708h.y().t(c0173z);
        c(eVar2);
    }

    public static boolean e(W w3, W w4, C0405w c0405w) {
        if (w3.f2324g.isEmpty()) {
            return true;
        }
        long j3 = w4.f2322e.f2662a.f780a - w3.f2322e.f2662a.f780a;
        long j4 = f2352n;
        if (j3 >= j4) {
            return true;
        }
        if (w4.f2323f.f2662a.f780a - w3.f2323f.f2662a.f780a >= j4) {
            return true;
        }
        if (c0405w == null) {
            return false;
        }
        if (c0405w.f3784e.f1313a.size() + c0405w.d.f1313a.size() + c0405w.f3783c.f1313a.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Y0.q, java.lang.Object] */
    public final W a(W0.I i3) {
        int i4;
        W j3 = this.f2360i.j(i3);
        if (j3 != null) {
            i4 = j3.f2320b;
        } else {
            ?? obj = new Object();
            this.f2353a.S("Allocate target", new C1.B(this, obj, i3, 13));
            i4 = obj.f2371a;
            j3 = (W) obj.f2372b;
        }
        SparseArray sparseArray = this.f2362k;
        if (sparseArray.get(i4) == null) {
            sparseArray.put(i4, j3);
            this.f2363l.put(i3, Integer.valueOf(i4));
        }
        return j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, C1.D] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final W1.C0173z b(W0.C r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.C0186m.b(W0.C, boolean):W1.z");
    }

    public final void c(U0.e eVar) {
        AbstractC0708h abstractC0708h = this.f2353a;
        InterfaceC0179f v3 = abstractC0708h.v(eVar);
        this.f2354b = v3;
        this.f2355c = abstractC0708h.w(eVar, v3);
        InterfaceC0175b u = abstractC0708h.u(eVar);
        this.d = u;
        x xVar = this.f2355c;
        InterfaceC0179f interfaceC0179f = this.f2354b;
        C c3 = this.f2356e;
        this.f2357f = new L1.m(c3, xVar, u, interfaceC0179f, 5);
        c3.s(interfaceC0179f);
        L1.m mVar = this.f2357f;
        InterfaceC0179f interfaceC0179f2 = this.f2354b;
        F.e eVar2 = this.f2358g;
        eVar2.f555c = mVar;
        eVar2.d = interfaceC0179f2;
        eVar2.f553a = true;
    }

    public final C0173z d(Map map) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Set keySet = map.keySet();
        C c3 = this.f2356e;
        HashMap D3 = c3.D(keySet);
        for (Map.Entry entry : map.entrySet()) {
            Z0.h hVar = (Z0.h) entry.getKey();
            Z0.k kVar = (Z0.k) entry.getValue();
            Z0.k kVar2 = (Z0.k) D3.get(hVar);
            if (kVar.d() != kVar2.d()) {
                hashSet.add(hVar);
            }
            if (kVar.e() && kVar.f2655c.equals(Z0.n.f2661b)) {
                arrayList.add(kVar.f2653a);
                hashMap.put(hVar, kVar);
            } else if (!y.V.c(kVar2.f2654b, 1) && kVar.f2655c.compareTo(kVar2.f2655c) <= 0 && (kVar.f2655c.compareTo(kVar2.f2655c) != 0 || (!kVar2.c() && !y.V.c(kVar2.f2657f, 2)))) {
                AbstractC0832d.s(1, "LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", hVar, kVar2.f2655c, kVar.f2655c);
            } else {
                AbstractC0708h.B("Cannot add a document when the remote version is zero", !Z0.n.f2661b.equals(kVar.d), new Object[0]);
                c3.c(kVar, kVar.d);
                hashMap.put(hVar, kVar);
            }
        }
        c3.a(arrayList);
        return new C0173z(1, hashMap, hashSet);
    }
}
