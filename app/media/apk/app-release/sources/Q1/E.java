package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1339a;

    /* renamed from: b  reason: collision with root package name */
    public String f1340b;

    /* renamed from: c  reason: collision with root package name */
    public String f1341c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f1342e;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.E, java.lang.Object] */
    public static E a(ArrayList arrayList) {
        ?? obj = new Object();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool != null) {
            obj.f1339a = bool;
            obj.f1340b = (String) arrayList.get(1);
            obj.f1341c = (String) arrayList.get(2);
            obj.d = (String) arrayList.get(3);
            obj.f1342e = (Boolean) arrayList.get(4);
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"appVerificationDisabledForTesting\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f1339a);
        arrayList.add(this.f1340b);
        arrayList.add(this.f1341c);
        arrayList.add(this.d);
        arrayList.add(this.f1342e);
        return arrayList;
    }
}
