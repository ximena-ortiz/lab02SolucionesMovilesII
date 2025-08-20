package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public String f1354a;

    /* renamed from: b  reason: collision with root package name */
    public String f1355b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.I] */
    public static I a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1354a = str;
            String str2 = (String) arrayList.get(1);
            if (str2 != null) {
                obj.f1355b = str2;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"verificationCode\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"verificationId\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f1354a);
        arrayList.add(this.f1355b);
        return arrayList;
    }
}
