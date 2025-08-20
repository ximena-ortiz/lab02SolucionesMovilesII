package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class P {

    /* renamed from: a  reason: collision with root package name */
    public String f1382a;

    /* renamed from: b  reason: collision with root package name */
    public Long f1383b;

    /* renamed from: c  reason: collision with root package name */
    public Long f1384c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f1385e;

    /* renamed from: f  reason: collision with root package name */
    public String f1386f;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.P, java.lang.Object] */
    public static P a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        long longValue2;
        ?? obj = new Object();
        obj.f1382a = (String) arrayList.get(0);
        Object obj2 = arrayList.get(1);
        Long l3 = null;
        if (obj2 == null) {
            valueOf = null;
        } else {
            if (obj2 instanceof Integer) {
                longValue = ((Integer) obj2).intValue();
            } else {
                longValue = ((Long) obj2).longValue();
            }
            valueOf = Long.valueOf(longValue);
        }
        if (valueOf != null) {
            obj.f1383b = valueOf;
            Object obj3 = arrayList.get(2);
            if (obj3 != null) {
                if (obj3 instanceof Integer) {
                    longValue2 = ((Integer) obj3).intValue();
                } else {
                    longValue2 = ((Long) obj3).longValue();
                }
                l3 = Long.valueOf(longValue2);
            }
            obj.f1384c = l3;
            obj.d = (String) arrayList.get(3);
            obj.f1385e = (String) arrayList.get(4);
            obj.f1386f = (String) arrayList.get(5);
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"timeout\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(this.f1382a);
        arrayList.add(this.f1383b);
        arrayList.add(this.f1384c);
        arrayList.add(this.d);
        arrayList.add(this.f1385e);
        arrayList.add(this.f1386f);
        return arrayList;
    }
}
