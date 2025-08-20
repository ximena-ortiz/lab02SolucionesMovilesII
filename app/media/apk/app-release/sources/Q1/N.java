package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public String f1368a;

    /* renamed from: b  reason: collision with root package name */
    public String f1369b;

    /* renamed from: c  reason: collision with root package name */
    public String f1370c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f1371e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f1372f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f1373g;

    /* renamed from: h  reason: collision with root package name */
    public String f1374h;

    /* renamed from: i  reason: collision with root package name */
    public String f1375i;

    /* renamed from: j  reason: collision with root package name */
    public String f1376j;

    /* renamed from: k  reason: collision with root package name */
    public Long f1377k;

    /* renamed from: l  reason: collision with root package name */
    public Long f1378l;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.N, java.lang.Object] */
    public static N a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        long longValue2;
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1368a = str;
            obj.f1369b = (String) arrayList.get(1);
            obj.f1370c = (String) arrayList.get(2);
            obj.d = (String) arrayList.get(3);
            obj.f1371e = (String) arrayList.get(4);
            Boolean bool = (Boolean) arrayList.get(5);
            if (bool != null) {
                obj.f1372f = bool;
                Boolean bool2 = (Boolean) arrayList.get(6);
                if (bool2 != null) {
                    obj.f1373g = bool2;
                    obj.f1374h = (String) arrayList.get(7);
                    obj.f1375i = (String) arrayList.get(8);
                    obj.f1376j = (String) arrayList.get(9);
                    Object obj2 = arrayList.get(10);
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
                    obj.f1377k = valueOf;
                    Object obj3 = arrayList.get(11);
                    if (obj3 != null) {
                        if (obj3 instanceof Integer) {
                            longValue2 = ((Integer) obj3).intValue();
                        } else {
                            longValue2 = ((Long) obj3).longValue();
                        }
                        l3 = Long.valueOf(longValue2);
                    }
                    obj.f1378l = l3;
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"isEmailVerified\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"isAnonymous\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"uid\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(this.f1368a);
        arrayList.add(this.f1369b);
        arrayList.add(this.f1370c);
        arrayList.add(this.d);
        arrayList.add(this.f1371e);
        arrayList.add(this.f1372f);
        arrayList.add(this.f1373g);
        arrayList.add(this.f1374h);
        arrayList.add(this.f1375i);
        arrayList.add(this.f1376j);
        arrayList.add(this.f1377k);
        arrayList.add(this.f1378l);
        return arrayList;
    }
}
