package Q1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a  reason: collision with root package name */
    public String f1356a;

    /* renamed from: b  reason: collision with root package name */
    public List f1357b;

    /* renamed from: c  reason: collision with root package name */
    public Map f1358c;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.J, java.lang.Object] */
    public static J a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1356a = str;
            obj.f1357b = (List) arrayList.get(1);
            obj.f1358c = (Map) arrayList.get(2);
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"providerId\" is null.");
    }
}
