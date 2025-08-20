package O0;

import C1.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f1207a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f1208b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f1209c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final e f1210e;

    /* renamed from: f  reason: collision with root package name */
    public final Set f1211f;

    public b(String str, Set set, Set set2, int i3, e eVar, Set set3) {
        this.f1207a = str;
        this.f1208b = Collections.unmodifiableSet(set);
        this.f1209c = Collections.unmodifiableSet(set2);
        this.d = i3;
        this.f1210e = eVar;
        this.f1211f = Collections.unmodifiableSet(set3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [O0.a, java.lang.Object] */
    public static a a(r rVar) {
        r[] rVarArr = new r[0];
        ?? obj = new Object();
        obj.f1203b = null;
        HashSet hashSet = new HashSet();
        obj.f1204c = hashSet;
        obj.d = new HashSet();
        obj.f1202a = 0;
        obj.f1205e = new HashSet();
        hashSet.add(rVar);
        for (r rVar2 : rVarArr) {
            AbstractC0708h.d(rVar2, "Null interface");
        }
        Collections.addAll((HashSet) obj.f1204c, rVarArr);
        return obj;
    }

    public static b b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC0708h.d(cls2, "Null interface");
            hashSet.add(r.a(cls2));
        }
        return new b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, new x(obj, 3), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f1208b.toArray()) + ">{0, type=" + this.d + ", deps=" + Arrays.toString(this.f1209c.toArray()) + "}";
    }
}
