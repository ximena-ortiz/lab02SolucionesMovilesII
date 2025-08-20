package h2;

import Y1.J;
import Y1.L;
import a2.C0312v1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class w extends L {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4888a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f4889b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4890c;

    public w(ArrayList arrayList, AtomicInteger atomicInteger) {
        AbstractC0832d.d("empty list", !arrayList.isEmpty());
        this.f4888a = arrayList;
        AbstractC0832d.h(atomicInteger, "index");
        this.f4889b = atomicInteger;
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((L) it.next()).hashCode();
        }
        this.f4890c = i3;
    }

    @Override // Y1.L
    public final J a(C0312v1 c0312v1) {
        int andIncrement = this.f4889b.getAndIncrement() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        ArrayList arrayList = this.f4888a;
        return ((L) arrayList.get(andIncrement % arrayList.size())).a(c0312v1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (wVar == this) {
            return true;
        }
        if (this.f4890c != wVar.f4890c || this.f4889b != wVar.f4889b) {
            return false;
        }
        ArrayList arrayList = this.f4888a;
        int size = arrayList.size();
        ArrayList arrayList2 = wVar.f4888a;
        if (size != arrayList2.size() || !new HashSet(arrayList).containsAll(arrayList2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4890c;
    }

    public final String toString() {
        E0.f fVar = new E0.f(w.class.getSimpleName());
        fVar.a(this.f4888a, "subchannelPickers");
        return fVar.toString();
    }
}
