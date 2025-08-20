package z2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k2.o;
import kotlin.jvm.internal.i;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class d extends f {
    public static List J(b bVar) {
        i.e(bVar, "<this>");
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return o.f5324a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0644a.D(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
