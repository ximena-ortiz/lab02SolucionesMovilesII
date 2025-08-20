package r1;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p1.InterfaceC0711a;
import v1.C0814a;
import y0.C0881n;
/* renamed from: r1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0734f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final Set f5627a;

    /* renamed from: b  reason: collision with root package name */
    public G1.b f5628b;

    /* renamed from: c  reason: collision with root package name */
    public j1.c f5629c;
    public v1.b d;

    /* renamed from: e  reason: collision with root package name */
    public float f5630e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0736h f5631f;

    public RunnableC0734f(C0736h c0736h, Set set) {
        this.f5631f = c0736h;
        this.f5627a = set;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [y0.l, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Set emptySet;
        Set emptySet2;
        boolean z3;
        LatLngBounds a3;
        ArrayList arrayList;
        LatLngBounds latLngBounds;
        Object obj;
        C0736h c0736h = this.f5631f;
        Set set = c0736h.f5647l;
        if (set != null) {
            emptySet = Collections.unmodifiableSet(set);
        } else {
            emptySet = Collections.emptySet();
        }
        Set<InterfaceC0711a> set2 = this.f5627a;
        if (set2 != null) {
            emptySet2 = Collections.unmodifiableSet(set2);
        } else {
            emptySet2 = Collections.emptySet();
        }
        if (emptySet2.equals(emptySet)) {
            this.f5628b.run();
            return;
        }
        HandlerC0732d handlerC0732d = new HandlerC0732d(c0736h);
        float f3 = this.f5630e;
        float f4 = c0736h.f5649n;
        boolean z4 = true;
        if (f3 > f4) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f5 = f3 - f4;
        Set<C0733e> set3 = c0736h.f5643h;
        try {
            a3 = this.f5629c.p().f6202e;
        } catch (Exception e3) {
            e3.printStackTrace();
            ?? obj2 = new Object();
            obj2.f6233a = Double.POSITIVE_INFINITY;
            obj2.f6234b = Double.NEGATIVE_INFINITY;
            obj2.f6235c = Double.NaN;
            obj2.d = Double.NaN;
            obj2.b(new LatLng(0.0d, 0.0d));
            a3 = obj2.a();
        }
        if (c0736h.f5647l != null && c0736h.d) {
            arrayList = new ArrayList();
            for (InterfaceC0711a interfaceC0711a : c0736h.f5647l) {
                if (interfaceC0711a.c() >= c0736h.f5646k && a3.h(interfaceC0711a.d())) {
                    arrayList.add(this.d.b(interfaceC0711a.d()));
                }
            }
        } else {
            arrayList = null;
        }
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        for (InterfaceC0711a interfaceC0711a2 : set2) {
            boolean h3 = a3.h(interfaceC0711a2.d());
            if (z3 && h3 && c0736h.d) {
                C0814a a4 = C0736h.a(c0736h, arrayList, this.d.b(interfaceC0711a2.d()));
                if (a4 != null) {
                    handlerC0732d.a(z4, new C0731c(c0736h, interfaceC0711a2, newSetFromMap, this.d.a(a4)));
                    obj = null;
                } else {
                    obj = null;
                    handlerC0732d.a(z4, new C0731c(c0736h, interfaceC0711a2, newSetFromMap, null));
                }
            } else {
                handlerC0732d.a(h3, new C0731c(c0736h, interfaceC0711a2, newSetFromMap, null));
            }
            z4 = true;
        }
        ArrayList arrayList2 = null;
        handlerC0732d.e();
        set3.removeAll(newSetFromMap);
        if (c0736h.d) {
            arrayList2 = new ArrayList();
            for (InterfaceC0711a interfaceC0711a3 : set2) {
                if (interfaceC0711a3.c() >= c0736h.f5646k && a3.h(interfaceC0711a3.d())) {
                    arrayList2.add(this.d.b(interfaceC0711a3.d()));
                }
            }
        }
        for (C0733e c0733e : set3) {
            boolean h4 = a3.h(c0733e.f5626b);
            C0881n c0881n = c0733e.f5625a;
            if (!z3 && f5 > -3.0f && h4 && c0736h.d) {
                C0814a a5 = C0736h.a(c0736h, arrayList2, this.d.b(c0733e.f5626b));
                if (a5 != null) {
                    LatLng a6 = this.d.a(a5);
                    LatLng latLng = c0733e.f5626b;
                    ReentrantLock reentrantLock = handlerC0732d.f5617a;
                    reentrantLock.lock();
                    latLngBounds = a3;
                    C0736h c0736h2 = handlerC0732d.f5624i;
                    C0730b c0730b = new C0730b(c0736h2, c0733e, latLng, a6);
                    c0730b.f5612f = c0736h2.f5639c.f5573a;
                    c0730b.f5611e = true;
                    handlerC0732d.f5622g.add(c0730b);
                    reentrantLock.unlock();
                } else {
                    latLngBounds = a3;
                    handlerC0732d.d(c0881n, true);
                }
            } else {
                latLngBounds = a3;
                handlerC0732d.d(c0881n, h4);
            }
            a3 = latLngBounds;
        }
        handlerC0732d.e();
        c0736h.f5643h = newSetFromMap;
        c0736h.f5647l = set2;
        c0736h.f5649n = f3;
        this.f5628b.run();
    }
}
