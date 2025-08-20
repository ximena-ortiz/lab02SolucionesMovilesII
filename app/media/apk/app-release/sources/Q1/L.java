package Q1;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a  reason: collision with root package name */
    public M f1363a;

    /* renamed from: b  reason: collision with root package name */
    public C f1364b;

    /* renamed from: c  reason: collision with root package name */
    public D f1365c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Q1.L] */
    public static L a(ArrayList arrayList) {
        ?? obj = new Object();
        obj.f1363a = (M) arrayList.get(0);
        obj.f1364b = (C) arrayList.get(1);
        obj.f1365c = (D) arrayList.get(2);
        return obj;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f1363a);
        arrayList.add(this.f1364b);
        arrayList.add(this.f1365c);
        return arrayList;
    }
}
