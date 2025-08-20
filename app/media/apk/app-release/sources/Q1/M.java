package Q1;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a  reason: collision with root package name */
    public N f1366a;

    /* renamed from: b  reason: collision with root package name */
    public List f1367b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.M] */
    public static M a(ArrayList arrayList) {
        ?? obj = new Object();
        N n3 = (N) arrayList.get(0);
        if (n3 != null) {
            obj.f1366a = n3;
            List list = (List) arrayList.get(1);
            if (list != null) {
                obj.f1367b = list;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"providerData\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"userInfo\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f1366a);
        arrayList.add(this.f1367b);
        return arrayList;
    }
}
