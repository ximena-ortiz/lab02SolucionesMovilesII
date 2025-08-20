package R1;

import M1.q;
import M1.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public final class h extends r {
    public static final h d = new Object();

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, R1.j] */
    @Override // M1.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        i a3;
        if (b3 != Byte.MIN_VALUE) {
            if (b3 != -127) {
                return super.f(b3, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            ?? obj = new Object();
            String str = (String) arrayList.get(0);
            if (str != null) {
                obj.f1498a = str;
                Object obj2 = arrayList.get(1);
                if (obj2 == null) {
                    a3 = null;
                } else {
                    a3 = i.a((ArrayList) obj2);
                }
                if (a3 != null) {
                    obj.f1499b = a3;
                    obj.f1500c = (Boolean) arrayList.get(2);
                    Map map = (Map) arrayList.get(3);
                    if (map != null) {
                        obj.d = map;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        return i.a((ArrayList) e(byteBuffer));
    }

    @Override // M1.r
    public final void k(q qVar, Object obj) {
        ArrayList b3;
        if (obj instanceof i) {
            qVar.write(128);
            k(qVar, ((i) obj).b());
        } else if (obj instanceof j) {
            qVar.write(129);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(jVar.f1498a);
            i iVar = jVar.f1499b;
            if (iVar == null) {
                b3 = null;
            } else {
                b3 = iVar.b();
            }
            arrayList.add(b3);
            arrayList.add(jVar.f1500c);
            arrayList.add(jVar.d);
            k(qVar, arrayList);
        } else {
            super.k(qVar, obj);
        }
    }
}
