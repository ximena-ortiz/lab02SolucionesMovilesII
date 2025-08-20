package Q1;

import java.util.ArrayList;
/* renamed from: Q1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0096m {

    /* renamed from: a  reason: collision with root package name */
    public String f1437a;

    /* renamed from: b  reason: collision with root package name */
    public String f1438b;

    /* renamed from: c  reason: collision with root package name */
    public String f1439c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.m] */
    public static C0096m a(ArrayList arrayList) {
        ?? obj = new Object();
        String str = (String) arrayList.get(0);
        if (str != null) {
            obj.f1437a = str;
            obj.f1438b = (String) arrayList.get(1);
            obj.f1439c = (String) arrayList.get(2);
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"appName\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f1437a);
        arrayList.add(this.f1438b);
        arrayList.add(this.f1439c);
        return arrayList;
    }
}
