package Q1;

import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class C {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1332a;

    /* renamed from: b  reason: collision with root package name */
    public String f1333b;

    /* renamed from: c  reason: collision with root package name */
    public String f1334c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public Map f1335e;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.C, java.lang.Object] */
    public static C a(ArrayList arrayList) {
        ?? obj = new Object();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool != null) {
            obj.f1332a = bool;
            obj.f1333b = (String) arrayList.get(1);
            obj.f1334c = (String) arrayList.get(2);
            obj.d = (String) arrayList.get(3);
            obj.f1335e = (Map) arrayList.get(4);
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"isNewUser\" is null.");
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f1332a);
        arrayList.add(this.f1333b);
        arrayList.add(this.f1334c);
        arrayList.add(this.d);
        arrayList.add(this.f1335e);
        return arrayList;
    }
}
