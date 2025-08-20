package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public String f1336a;

    /* renamed from: b  reason: collision with root package name */
    public String f1337b;

    /* renamed from: c  reason: collision with root package name */
    public Long f1338c;
    public String d;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.D, java.lang.Object] */
    public static D a(ArrayList arrayList) {
        long longValue;
        Long valueOf;
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1336a = str;
            String str2 = (String) arrayList.get(1);
            if (str2 != null) {
                obj.f1337b = str2;
                Object obj2 = arrayList.get(2);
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
                    obj.f1338c = valueOf;
                    obj.d = (String) arrayList.get(3);
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"nativeId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"signInMethod\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"providerId\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f1336a);
        arrayList.add(this.f1337b);
        arrayList.add(this.f1338c);
        arrayList.add(this.d);
        return arrayList;
    }
}
