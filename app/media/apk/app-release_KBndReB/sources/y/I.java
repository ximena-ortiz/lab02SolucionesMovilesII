package y;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class I implements G {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J f5974a;

    public I(J j3) {
        this.f5974a = j3;
    }

    @Override // y.G
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        J j3 = this.f5974a;
        ArrayList arrayList3 = j3.d;
        C0838a c0838a = (C0838a) arrayList3.get(arrayList3.size() - 1);
        j3.f5995h = c0838a;
        Iterator it = c0838a.f6057a.iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((P) it.next()).f6043b;
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.f6162m = true;
            }
        }
        boolean R2 = j3.R(arrayList, arrayList2, -1, 0);
        if (!j3.f6000m.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(J.F((C0838a) it2.next()));
            }
            Iterator it3 = j3.f6000m.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = (AbstractComponentCallbacksC0856t) it4.next();
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        return R2;
    }
}
