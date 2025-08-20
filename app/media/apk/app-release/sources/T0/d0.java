package T0;

import a1.C0228f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: c  reason: collision with root package name */
    public static final d0 f1644c = new d0(false, null);
    public static final d0 d = new d0(true, null);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1645a;

    /* renamed from: b  reason: collision with root package name */
    public final C0228f f1646b;

    public d0(boolean z3, C0228f c0228f) {
        boolean z4;
        if (c0228f != null && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        AbstractC0644a.i("Cannot specify a fieldMask for non-merge sets()", z4, new Object[0]);
        this.f1645a = z3;
        this.f1646b = c0228f;
    }

    public static d0 a(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((C0120s) it.next()).f1681a);
        }
        return new d0(true, new C0228f(hashSet));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f1645a != d0Var.f1645a) {
            return false;
        }
        C0228f c0228f = d0Var.f1646b;
        C0228f c0228f2 = this.f1646b;
        if (c0228f2 != null) {
            return c0228f2.equals(c0228f);
        }
        if (c0228f == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4 = (this.f1645a ? 1 : 0) * 31;
        C0228f c0228f = this.f1646b;
        if (c0228f != null) {
            i3 = c0228f.f2693a.hashCode();
        } else {
            i3 = 0;
        }
        return i4 + i3;
    }
}
