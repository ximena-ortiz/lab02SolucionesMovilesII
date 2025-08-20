package S1;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1549a;

    /* renamed from: b  reason: collision with root package name */
    public List f1550b;

    /* JADX WARN: Type inference failed for: r0v0, types: [S1.q, java.lang.Object] */
    public static q a(ArrayList arrayList) {
        ?? obj = new Object();
        obj.f1549a = (Boolean) arrayList.get(0);
        obj.f1550b = (List) arrayList.get(1);
        return obj;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f1549a);
        arrayList.add(this.f1550b);
        return arrayList;
    }
}
