package S1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1571a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f1572b;

    /* JADX WARN: Type inference failed for: r0v0, types: [S1.w, java.lang.Object] */
    public static w a(ArrayList arrayList) {
        ?? obj = new Object();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool != null) {
            obj.f1571a = bool;
            Boolean bool2 = (Boolean) arrayList.get(1);
            if (bool2 != null) {
                obj.f1572b = bool2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"isFromCache\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"hasPendingWrites\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f1571a);
        arrayList.add(this.f1572b);
        return arrayList;
    }
}
