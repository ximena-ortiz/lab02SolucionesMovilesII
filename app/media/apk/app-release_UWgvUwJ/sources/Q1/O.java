package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public String f1379a;

    /* renamed from: b  reason: collision with root package name */
    public String f1380b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f1381c;
    public Boolean d;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.O, java.lang.Object] */
    public static O a(ArrayList arrayList) {
        ?? obj = new Object();
        obj.f1379a = (String) arrayList.get(0);
        obj.f1380b = (String) arrayList.get(1);
        Boolean bool = (Boolean) arrayList.get(2);
        if (bool != null) {
            obj.f1381c = bool;
            Boolean bool2 = (Boolean) arrayList.get(3);
            if (bool2 != null) {
                obj.d = bool2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"photoUrlChanged\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"displayNameChanged\" is null.");
    }
}
