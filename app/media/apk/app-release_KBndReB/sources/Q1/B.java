package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class B {

    /* renamed from: a  reason: collision with root package name */
    public String f1325a;

    /* renamed from: b  reason: collision with root package name */
    public String f1326b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f1327c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f1328e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f1329f;

    /* renamed from: g  reason: collision with root package name */
    public String f1330g;

    /* renamed from: h  reason: collision with root package name */
    public String f1331h;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.B, java.lang.Object] */
    public static B a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1325a = str;
            obj.f1326b = (String) arrayList.get(1);
            Boolean bool = (Boolean) arrayList.get(2);
            if (bool != null) {
                obj.f1327c = bool;
                obj.d = (String) arrayList.get(3);
                obj.f1328e = (String) arrayList.get(4);
                Boolean bool2 = (Boolean) arrayList.get(5);
                if (bool2 != null) {
                    obj.f1329f = bool2;
                    obj.f1330g = (String) arrayList.get(6);
                    obj.f1331h = (String) arrayList.get(7);
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"androidInstallApp\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"handleCodeInApp\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"url\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(this.f1325a);
        arrayList.add(this.f1326b);
        arrayList.add(this.f1327c);
        arrayList.add(this.d);
        arrayList.add(this.f1328e);
        arrayList.add(this.f1329f);
        arrayList.add(this.f1330g);
        arrayList.add(this.f1331h);
        return arrayList;
    }
}
