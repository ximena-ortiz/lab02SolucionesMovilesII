package Q1;

import java.util.ArrayList;
import y.V;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public int f1463a;

    /* renamed from: b  reason: collision with root package name */
    public A f1464b;

    /* JADX WARN: Type inference failed for: r0v0, types: [Q1.z, java.lang.Object] */
    public static z a(ArrayList arrayList) {
        ?? obj = new Object();
        int i3 = V.h(7)[((Integer) arrayList.get(0)).intValue()];
        if (i3 != 0) {
            obj.f1463a = i3;
            A a3 = (A) arrayList.get(1);
            if (a3 != null) {
                obj.f1464b = a3;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"data\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"operation\" is null.");
    }
}
