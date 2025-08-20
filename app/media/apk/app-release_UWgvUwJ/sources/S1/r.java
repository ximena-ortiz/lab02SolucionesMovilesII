package S1;

import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public String f1551a;

    /* renamed from: b  reason: collision with root package name */
    public Map f1552b;

    /* renamed from: c  reason: collision with root package name */
    public w f1553c;

    /* JADX WARN: Type inference failed for: r0v0, types: [S1.r, java.lang.Object] */
    public static r a(ArrayList arrayList) {
        w a3;
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1551a = str;
            obj.f1552b = (Map) arrayList.get(1);
            Object obj2 = arrayList.get(2);
            if (obj2 == null) {
                a3 = null;
            } else {
                a3 = w.a((ArrayList) obj2);
            }
            if (a3 != null) {
                obj.f1553c = a3;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"metadata\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"path\" is null.");
    }

    public final ArrayList b() {
        ArrayList b3;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f1551a);
        arrayList.add(this.f1552b);
        w wVar = this.f1553c;
        if (wVar == null) {
            b3 = null;
        } else {
            b3 = wVar.b();
        }
        arrayList.add(b3);
        return arrayList;
    }
}
