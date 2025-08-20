package W0;

import Y0.C0176c;
import java.util.Comparator;
import java.util.Map;
/* loaded from: classes.dex */
public final /* synthetic */ class M implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1823a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1824b;

    public /* synthetic */ M(Object obj, int i3) {
        this.f1823a = i3;
        this.f1824b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1823a) {
            case 0:
                C0133f c0133f = (C0133f) obj;
                C0133f c0133f2 = (C0133f) obj2;
                N n3 = (N) this.f1824b;
                n3.getClass();
                int d = d1.r.d(N.b(c0133f), N.b(c0133f2));
                if (d == 0) {
                    return n3.f1825a.a().compare(c0133f.f1852b, c0133f2.f1852b);
                }
                return d;
            case 1:
                Z0.k kVar = (Z0.k) obj;
                Z0.k kVar2 = (Z0.k) obj2;
                int compare = ((B) this.f1824b).compare(kVar, kVar2);
                if (compare == 0) {
                    return kVar.f2653a.compareTo(kVar2.f2653a);
                }
                return compare;
            default:
                return ((C0176c) this.f1824b).compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
        }
    }
}
