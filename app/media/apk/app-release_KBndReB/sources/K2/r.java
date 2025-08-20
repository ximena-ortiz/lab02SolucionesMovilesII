package k2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import n1.C;
/* loaded from: classes.dex */
public abstract class r extends C {
    public static int D(int i3) {
        if (i3 >= 0) {
            if (i3 < 3) {
                return i3 + 1;
            }
            if (i3 < 1073741824) {
                return (int) ((i3 / 0.75f) + 1.0f);
            }
            return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        return i3;
    }

    public static Map E(j2.d... dVarArr) {
        if (dVarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(D(dVarArr.length));
            F(linkedHashMap, dVarArr);
            return linkedHashMap;
        }
        return p.f5325a;
    }

    public static final void F(LinkedHashMap linkedHashMap, j2.d[] dVarArr) {
        for (j2.d dVar : dVarArr) {
            linkedHashMap.put(dVar.f5303a, dVar.f5304b);
        }
    }

    public static Map G(ArrayList arrayList) {
        p pVar = p.f5325a;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(D(arrayList.size()));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    j2.d dVar = (j2.d) it.next();
                    linkedHashMap.put(dVar.f5303a, dVar.f5304b);
                }
                return linkedHashMap;
            }
            j2.d pair = (j2.d) arrayList.get(0);
            kotlin.jvm.internal.i.e(pair, "pair");
            Map singletonMap = Collections.singletonMap(pair.f5303a, pair.f5304b);
            kotlin.jvm.internal.i.d(singletonMap, "singletonMap(...)");
            return singletonMap;
        }
        return pVar;
    }
}
