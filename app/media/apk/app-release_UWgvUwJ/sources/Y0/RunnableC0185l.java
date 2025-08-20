package Y0;

import W1.C0173z;
import android.util.SparseArray;
import d1.InterfaceC0517i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import p0.AbstractC0708h;
/* renamed from: Y0.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0185l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2349a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0186m f2350b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2351c;

    public /* synthetic */ RunnableC0185l(C0186m c0186m, ArrayList arrayList, int i3) {
        this.f2349a = i3;
        this.f2350b = c0186m;
        this.f2351c = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        ArrayList arrayList = this.f2351c;
        C0186m c0186m = this.f2350b;
        int i3 = 1;
        switch (this.f2349a) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0187n c0187n = (C0187n) it.next();
                    int i4 = c0187n.f2365a;
                    Q0.e eVar = c0187n.f2367c;
                    C0173z c0173z = c0186m.f2359h;
                    c0173z.getClass();
                    Iterator it2 = eVar.iterator();
                    while (true) {
                        Q0.d dVar = (Q0.d) it2;
                        if (((Iterator) dVar.f1312b).hasNext()) {
                            C0177d c0177d = new C0177d((Z0.h) dVar.next(), i4);
                            c0173z.f2207b = ((Q0.e) c0173z.f2207b).f(c0177d);
                            c0173z.f2208c = ((Q0.e) c0173z.f2208c).f(c0177d);
                        } else {
                            Q0.e eVar2 = c0187n.d;
                            Iterator it3 = eVar2.iterator();
                            while (true) {
                                Q0.d dVar2 = (Q0.d) it3;
                                if (((Iterator) dVar2.f1312b).hasNext()) {
                                    c0186m.f2353a.y().A((Z0.h) dVar2.next());
                                } else {
                                    Iterator it4 = eVar2.iterator();
                                    while (true) {
                                        Q0.d dVar3 = (Q0.d) it4;
                                        if (((Iterator) dVar3.f1312b).hasNext()) {
                                            C0177d c0177d2 = new C0177d((Z0.h) dVar3.next(), i4);
                                            c0173z.f2207b = ((Q0.e) c0173z.f2207b).h(c0177d2);
                                            c0173z.f2208c = ((Q0.e) c0173z.f2208c).h(c0177d2);
                                        } else {
                                            if (!c0187n.f2366b) {
                                                SparseArray sparseArray = c0186m.f2362k;
                                                W w3 = (W) sparseArray.get(i4);
                                                if (w3 != null) {
                                                    z3 = i3;
                                                } else {
                                                    z3 = 0;
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = Integer.valueOf(i4);
                                                AbstractC0708h.B("Can't set limbo-free snapshot version for unknown target: %s", z3, objArr);
                                                Z0.n nVar = w3.f2322e;
                                                W w4 = new W(w3.f2319a, w3.f2320b, w3.f2321c, w3.d, nVar, nVar, w3.f2324g, w3.f2325h);
                                                sparseArray.put(i4, w4);
                                                if (C0186m.e(w3, w4, null)) {
                                                    c0186m.f2360i.f(w4);
                                                }
                                            }
                                            i3 = 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            default:
                Collection r3 = c0186m.f2354b.r();
                C0176c c0176c = Z0.a.f2630f;
                final InterfaceC0179f interfaceC0179f = c0186m.f2354b;
                Objects.requireNonNull(interfaceC0179f);
                InterfaceC0517i interfaceC0517i = new InterfaceC0517i() { // from class: Y0.j
                    @Override // d1.InterfaceC0517i
                    public final void accept(Object obj) {
                        switch (r2) {
                            case 0:
                                interfaceC0179f.j((Z0.a) obj);
                                return;
                            default:
                                interfaceC0179f.p((Z0.a) obj);
                                return;
                        }
                    }
                };
                final InterfaceC0179f interfaceC0179f2 = c0186m.f2354b;
                Objects.requireNonNull(interfaceC0179f2);
                InterfaceC0517i interfaceC0517i2 = new InterfaceC0517i() { // from class: Y0.j
                    @Override // d1.InterfaceC0517i
                    public final void accept(Object obj) {
                        switch (r2) {
                            case 0:
                                interfaceC0179f2.j((Z0.a) obj);
                                return;
                            default:
                                interfaceC0179f2.p((Z0.a) obj);
                                return;
                        }
                    }
                };
                X1.b bVar = d1.r.f4677a;
                ArrayList arrayList2 = new ArrayList(r3);
                Collections.sort(arrayList2, c0176c);
                ArrayList arrayList3 = new ArrayList(arrayList);
                Collections.sort(arrayList3, c0176c);
                d1.r.g(arrayList2.iterator(), arrayList3.iterator(), c0176c, interfaceC0517i, interfaceC0517i2);
                return;
        }
    }
}
