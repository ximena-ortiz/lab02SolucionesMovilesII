package W0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p0.AbstractC0708h;
import y.V;
/* renamed from: W0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0142o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f1881b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ D f1882c;

    public /* synthetic */ RunnableC0142o(s sVar, D d, int i3) {
        this.f1880a = i3;
        this.f1881b = sVar;
        this.f1882c = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        int i3 = 4;
        D d = this.f1882c;
        s sVar = this.f1881b;
        boolean z4 = true;
        switch (this.f1880a) {
            case 0:
                C0136i c0136i = sVar.f1897j;
                c0136i.getClass();
                C c3 = d.f1782a;
                HashMap hashMap = (HashMap) c0136i.f1860c;
                C0135h c0135h = (C0135h) hashMap.get(c3);
                if (c0135h != null) {
                    ArrayList arrayList = c0135h.f1856a;
                    arrayList.remove(d);
                    if (arrayList.isEmpty()) {
                        i3 = d.a() ? 1 : 2;
                    } else {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((D) it.next()).a()) {
                                }
                            } else if (d.a()) {
                                i3 = 3;
                            }
                        }
                    }
                    int g3 = V.g(i3);
                    H h3 = (H) c0136i.f1859b;
                    if (g3 != 0) {
                        if (g3 != 1) {
                            if (g3 == 2) {
                                h3.a("stopListeningToRemoteStore");
                                E e3 = (E) h3.f1794c.get(c3);
                                if (e3 == null) {
                                    z4 = false;
                                }
                                AbstractC0708h.B("Trying to stop listening to a query not found", z4, new Object[0]);
                                int i4 = e3.f1788b;
                                List list = (List) h3.d.get(Integer.valueOf(i4));
                                list.remove(c3);
                                if (list.isEmpty()) {
                                    h3.f1793b.j(i4);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        hashMap.remove(c3);
                        h3.k(c3, false);
                        return;
                    }
                    hashMap.remove(c3);
                    h3.k(c3, true);
                    return;
                }
                return;
            default:
                C0136i c0136i2 = sVar.f1897j;
                c0136i2.getClass();
                C c4 = d.f1782a;
                HashMap hashMap2 = (HashMap) c0136i2.f1860c;
                C0135h c0135h2 = (C0135h) hashMap2.get(c4);
                if (c0135h2 == null) {
                    c0135h2 = new C0135h();
                    hashMap2.put(c4, c0135h2);
                    i3 = d.a() ? 1 : 2;
                } else {
                    Iterator it2 = c0135h2.f1856a.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((D) it2.next()).a()) {
                            }
                        } else if (d.a()) {
                            i3 = 3;
                        }
                    }
                }
                c0135h2.f1856a.add(d);
                int i5 = c0136i2.f1858a;
                d.f1785e = i5;
                O o3 = d.f1786f;
                if (o3 != null && !d.d && d.d(o3, i5)) {
                    d.c(d.f1786f);
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", !z3, new Object[0]);
                O o4 = c0135h2.f1857b;
                if (o4 != null && d.b(o4)) {
                    c0136i2.d();
                }
                int g4 = V.g(i3);
                H h4 = (H) c0136i2.f1859b;
                if (g4 != 0) {
                    if (g4 != 1) {
                        if (g4 == 2) {
                            h4.a("listenToRemoteStore");
                            AbstractC0708h.B("This is the first listen to query: %s", h4.f1794c.containsKey(c4), c4);
                            h4.f1793b.d(h4.f1792a.a(c4.i()));
                            return;
                        }
                        return;
                    }
                    h4.d(c4, false);
                    return;
                }
                h4.d(c4, true);
                return;
        }
    }
}
