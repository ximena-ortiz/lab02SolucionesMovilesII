package Q1;

import M0.AbstractC0065o;
import N0.C0073e;
import N0.C0075g;
import java.util.HashMap;
import java.util.Map;
/* renamed from: Q1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0094k implements y, InterfaceC0101s {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f1433a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f1434b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap f1435c = new HashMap();
    public static final HashMap d = new HashMap();

    public static C0075g a(C0096m c0096m) {
        AbstractC0065o l3 = j1.c.l(c0096m);
        if (l3 != null) {
            HashMap hashMap = f1433a;
            if (hashMap.get(c0096m.f1437a) == null) {
                hashMap.put(c0096m.f1437a, new HashMap());
            }
            Map map = (Map) hashMap.get(c0096m.f1437a);
            C0073e c0073e = (C0073e) l3;
            if (map.get(c0073e.f1143b.f1134a) == null) {
                map.put(c0073e.f1143b.f1134a, new C0075g(c0073e));
            }
            return (C0075g) map.get(c0073e.f1143b.f1134a);
        }
        throw new J0.j("No user is signed in");
    }
}
