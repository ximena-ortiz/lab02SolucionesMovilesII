package Y0;

import W0.C0138k;
import a1.C0231i;
import java.util.Comparator;
import java.util.Iterator;
import n1.H0;
/* renamed from: Y0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0176c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2326a;

    public /* synthetic */ C0176c(int i3) {
        this.f2326a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int b3;
        switch (this.f2326a) {
            case 0:
                C0177d c0177d = (C0177d) obj;
                C0177d c0177d2 = (C0177d) obj2;
                int compareTo = c0177d.f2328a.compareTo(c0177d2.f2328a);
                if (compareTo == 0) {
                    return d1.r.d(c0177d.f2329b, c0177d2.f2329b);
                }
                return compareTo;
            case 1:
                C0177d c0177d3 = (C0177d) obj;
                C0177d c0177d4 = (C0177d) obj2;
                int d = d1.r.d(c0177d3.f2329b, c0177d4.f2329b);
                if (d == 0) {
                    return c0177d3.f2328a.compareTo(c0177d4.f2328a);
                }
                return d;
            case 2:
                return ((Long) obj2).compareTo((Long) obj);
            case 3:
                Z0.a aVar = (Z0.a) obj;
                Z0.a aVar2 = (Z0.a) obj2;
                int compare = Long.compare(aVar.d.f2638a, aVar2.d.f2638a);
                if (compare == 0) {
                    return aVar.f2632b.compareTo(aVar2.f2632b);
                }
                return compare;
            case 4:
                return d1.r.d(((C0231i) obj).f2699a, ((C0231i) obj2).f2699a);
            case 5:
                return ((Z0.h) obj).compareTo((Z0.h) obj2);
            case 6:
                Z0.a aVar3 = (Z0.a) obj;
                Z0.a aVar4 = (Z0.a) obj2;
                int compareTo2 = aVar3.f2632b.compareTo(aVar4.f2632b);
                if (compareTo2 == 0) {
                    Iterator it = aVar3.f2633c.iterator();
                    Iterator it2 = aVar4.f2633c.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        Z0.d dVar = (Z0.d) it.next();
                        Z0.d dVar2 = (Z0.d) it2.next();
                        dVar.getClass();
                        int compareTo3 = dVar.f2640a.compareTo(dVar2.f2640a);
                        if (compareTo3 != 0) {
                            b3 = compareTo3;
                            continue;
                        } else {
                            b3 = y.V.b(dVar.f2641b, dVar2.f2641b);
                            continue;
                        }
                        if (b3 != 0) {
                            return b3;
                        }
                    }
                    return Boolean.compare(it.hasNext(), it2.hasNext());
                }
                return compareTo2;
            case 7:
                return Z0.b.b((Z0.k) obj).compareTo(Z0.b.b((Z0.k) obj2));
            case 8:
                return ((C0138k) obj).f1874c.compareTo(((C0138k) obj2).f1874c);
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }
}
