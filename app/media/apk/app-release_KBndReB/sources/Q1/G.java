package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a  reason: collision with root package name */
    public String f1349a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1350b;

    /* renamed from: c  reason: collision with root package name */
    public String f1351c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f1352e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.G] */
    public static G a(ArrayList arrayList) {
        ?? obj = new Object();
        obj.f1349a = (String) arrayList.get(0);
        Double d = (Double) arrayList.get(1);
        if (d != null) {
            obj.f1350b = d;
            obj.f1351c = (String) arrayList.get(2);
            String str = (String) arrayList.get(3);
            if (str != null) {
                obj.d = str;
                obj.f1352e = (String) arrayList.get(4);
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"uid\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"enrollmentTimestamp\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f1349a);
        arrayList.add(this.f1350b);
        arrayList.add(this.f1351c);
        arrayList.add(this.d);
        arrayList.add(this.f1352e);
        return arrayList;
    }
}
