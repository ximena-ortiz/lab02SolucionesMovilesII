package S1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1554a;

    /* renamed from: b  reason: collision with root package name */
    public String f1555b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f1556c;
    public Long d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f1557e;

    /* JADX WARN: Type inference failed for: r0v0, types: [S1.s, java.lang.Object] */
    public static s a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        ?? obj = new Object();
        obj.f1554a = (Boolean) arrayList.get(0);
        obj.f1555b = (String) arrayList.get(1);
        obj.f1556c = (Boolean) arrayList.get(2);
        Object obj2 = arrayList.get(3);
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
        obj.d = valueOf;
        Boolean bool = (Boolean) arrayList.get(4);
        if (bool != null) {
            obj.f1557e = bool;
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"ignoreUndefinedProperties\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f1554a);
        arrayList.add(this.f1555b);
        arrayList.add(this.f1556c);
        arrayList.add(this.d);
        arrayList.add(this.f1557e);
        return arrayList;
    }
}
