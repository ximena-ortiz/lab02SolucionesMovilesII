package Q1;

import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public String f1343a;

    /* renamed from: b  reason: collision with root package name */
    public Long f1344b;

    /* renamed from: c  reason: collision with root package name */
    public Long f1345c;
    public Long d;

    /* renamed from: e  reason: collision with root package name */
    public String f1346e;

    /* renamed from: f  reason: collision with root package name */
    public Map f1347f;

    /* renamed from: g  reason: collision with root package name */
    public String f1348g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.F] */
    public static F a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        long longValue2;
        Long valueOf2;
        long longValue3;
        ?? obj = new Object();
        obj.f1343a = (String) arrayList.get(0);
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
        obj.f1344b = valueOf;
        Object obj3 = arrayList.get(2);
        if (obj3 == null) {
            valueOf2 = null;
        } else {
            if (obj3 instanceof Integer) {
                longValue2 = ((Integer) obj3).intValue();
            } else {
                longValue2 = ((Long) obj3).longValue();
            }
            valueOf2 = Long.valueOf(longValue2);
        }
        obj.f1345c = valueOf2;
        Object obj4 = arrayList.get(3);
        if (obj4 != null) {
            if (obj4 instanceof Integer) {
                longValue3 = ((Integer) obj4).intValue();
            } else {
                longValue3 = ((Long) obj4).longValue();
            }
            l3 = Long.valueOf(longValue3);
        }
        obj.d = l3;
        obj.f1346e = (String) arrayList.get(4);
        obj.f1347f = (Map) arrayList.get(5);
        obj.f1348g = (String) arrayList.get(6);
        return obj;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(this.f1343a);
        arrayList.add(this.f1344b);
        arrayList.add(this.f1345c);
        arrayList.add(this.d);
        arrayList.add(this.f1346e);
        arrayList.add(this.f1347f);
        arrayList.add(this.f1348g);
        return arrayList;
    }
}
