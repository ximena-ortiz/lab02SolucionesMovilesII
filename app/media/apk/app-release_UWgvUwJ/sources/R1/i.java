package R1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public String f1485a;

    /* renamed from: b  reason: collision with root package name */
    public String f1486b;

    /* renamed from: c  reason: collision with root package name */
    public String f1487c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f1488e;

    /* renamed from: f  reason: collision with root package name */
    public String f1489f;

    /* renamed from: g  reason: collision with root package name */
    public String f1490g;

    /* renamed from: h  reason: collision with root package name */
    public String f1491h;

    /* renamed from: i  reason: collision with root package name */
    public String f1492i;

    /* renamed from: j  reason: collision with root package name */
    public String f1493j;

    /* renamed from: k  reason: collision with root package name */
    public String f1494k;

    /* renamed from: l  reason: collision with root package name */
    public String f1495l;

    /* renamed from: m  reason: collision with root package name */
    public String f1496m;

    /* renamed from: n  reason: collision with root package name */
    public String f1497n;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, R1.i] */
    public static i a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1485a = str;
            String str2 = (String) arrayList.get(1);
            if (str2 != null) {
                obj.f1486b = str2;
                String str3 = (String) arrayList.get(2);
                if (str3 != null) {
                    obj.f1487c = str3;
                    String str4 = (String) arrayList.get(3);
                    if (str4 != null) {
                        obj.d = str4;
                        obj.f1488e = (String) arrayList.get(4);
                        obj.f1489f = (String) arrayList.get(5);
                        obj.f1490g = (String) arrayList.get(6);
                        obj.f1491h = (String) arrayList.get(7);
                        obj.f1492i = (String) arrayList.get(8);
                        obj.f1493j = (String) arrayList.get(9);
                        obj.f1494k = (String) arrayList.get(10);
                        obj.f1495l = (String) arrayList.get(11);
                        obj.f1496m = (String) arrayList.get(12);
                        obj.f1497n = (String) arrayList.get(13);
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"projectId\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(this.f1485a);
        arrayList.add(this.f1486b);
        arrayList.add(this.f1487c);
        arrayList.add(this.d);
        arrayList.add(this.f1488e);
        arrayList.add(this.f1489f);
        arrayList.add(this.f1490g);
        arrayList.add(this.f1491h);
        arrayList.add(this.f1492i);
        arrayList.add(this.f1493j);
        arrayList.add(this.f1494k);
        arrayList.add(this.f1495l);
        arrayList.add(this.f1496m);
        arrayList.add(this.f1497n);
        return arrayList;
    }
}
