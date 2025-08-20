package w1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import q1.C0723a;
import t1.C0795a;
import v1.C0814a;
/* renamed from: w1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827b {

    /* renamed from: a  reason: collision with root package name */
    public final C0795a f5936a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5937b;

    /* renamed from: c  reason: collision with root package name */
    public LinkedHashSet f5938c;
    public ArrayList d;

    public C0827b(double d, double d3, double d4, double d5, int i3) {
        this(new C0795a(d, d3, d4, d5), i3);
    }

    public final void a(double d, double d3, InterfaceC0826a interfaceC0826a) {
        int i3;
        ArrayList arrayList = this.d;
        C0795a c0795a = this.f5936a;
        if (arrayList != null) {
            int i4 = (d3 > c0795a.f5809f ? 1 : (d3 == c0795a.f5809f ? 0 : -1));
            double d4 = c0795a.f5808e;
            if (i4 < 0) {
                if (d < d4) {
                    ((C0827b) arrayList.get(0)).a(d, d3, interfaceC0826a);
                    return;
                } else {
                    ((C0827b) arrayList.get(1)).a(d, d3, interfaceC0826a);
                    return;
                }
            } else if (d < d4) {
                ((C0827b) arrayList.get(2)).a(d, d3, interfaceC0826a);
                return;
            } else {
                ((C0827b) arrayList.get(3)).a(d, d3, interfaceC0826a);
                return;
            }
        }
        if (this.f5938c == null) {
            this.f5938c = new LinkedHashSet();
        }
        this.f5938c.add(interfaceC0826a);
        if (this.f5938c.size() > 50 && (i3 = this.f5937b) < 40) {
            ArrayList arrayList2 = new ArrayList(4);
            this.d = arrayList2;
            int i5 = 1 + i3;
            arrayList2.add(new C0827b(c0795a.f5805a, c0795a.f5808e, c0795a.f5806b, c0795a.f5809f, i5));
            this.d.add(new C0827b(c0795a.f5808e, c0795a.f5807c, c0795a.f5806b, c0795a.f5809f, i5));
            this.d.add(new C0827b(c0795a.f5805a, c0795a.f5808e, c0795a.f5809f, c0795a.d, i5));
            this.d.add(new C0827b(c0795a.f5808e, c0795a.f5807c, c0795a.f5809f, c0795a.d, i5));
            LinkedHashSet<InterfaceC0826a> linkedHashSet = this.f5938c;
            this.f5938c = null;
            for (InterfaceC0826a interfaceC0826a2 : linkedHashSet) {
                a(interfaceC0826a2.a().f5908a, interfaceC0826a2.a().f5909b, interfaceC0826a2);
            }
        }
    }

    public final boolean b(double d, double d3, C0723a c0723a) {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            C0795a c0795a = this.f5936a;
            int i3 = (d3 > c0795a.f5809f ? 1 : (d3 == c0795a.f5809f ? 0 : -1));
            double d4 = c0795a.f5808e;
            if (i3 < 0) {
                if (d < d4) {
                    return ((C0827b) arrayList.get(0)).b(d, d3, c0723a);
                }
                return ((C0827b) arrayList.get(1)).b(d, d3, c0723a);
            } else if (d < d4) {
                return ((C0827b) arrayList.get(2)).b(d, d3, c0723a);
            } else {
                return ((C0827b) arrayList.get(3)).b(d, d3, c0723a);
            }
        }
        LinkedHashSet linkedHashSet = this.f5938c;
        if (linkedHashSet == null) {
            return false;
        }
        return linkedHashSet.remove(c0723a);
    }

    public final void c(C0795a c0795a, ArrayList arrayList) {
        C0795a c0795a2 = this.f5936a;
        double d = c0795a2.f5807c;
        double d3 = c0795a.f5805a;
        if (d3 < d) {
            double d4 = c0795a2.f5805a;
            double d5 = c0795a.f5807c;
            if (d4 < d5) {
                double d6 = c0795a.f5806b;
                double d7 = c0795a2.d;
                if (d6 < d7) {
                    double d8 = c0795a2.f5806b;
                    double d9 = c0795a.d;
                    if (d8 < d9) {
                        ArrayList arrayList2 = this.d;
                        if (arrayList2 != null) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((C0827b) it.next()).c(c0795a, arrayList);
                            }
                            return;
                        }
                        LinkedHashSet<InterfaceC0826a> linkedHashSet = this.f5938c;
                        if (linkedHashSet != null) {
                            if (d4 >= d3 && d <= d5 && d8 >= d6 && d7 <= d9) {
                                arrayList.addAll(linkedHashSet);
                                return;
                            }
                            for (InterfaceC0826a interfaceC0826a : linkedHashSet) {
                                C0814a a3 = interfaceC0826a.a();
                                if (c0795a.a(a3.f5908a, a3.f5909b)) {
                                    arrayList.add(interfaceC0826a);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C0827b(C0795a c0795a, int i3) {
        this.d = null;
        this.f5936a = c0795a;
        this.f5937b = i3;
    }
}
