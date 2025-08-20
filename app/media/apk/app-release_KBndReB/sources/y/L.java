package y;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class L extends androidx.lifecycle.K {

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6022f;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f6020c = new HashMap();
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f6021e = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public boolean f6023g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6024h = false;

    public L(boolean z3) {
        this.f6022f = z3;
    }

    @Override // androidx.lifecycle.K
    public final void a() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f6023g = true;
    }

    public final void b(String str, boolean z3) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        d(str, z3);
    }

    public final void c(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t, boolean z3) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + abstractComponentCallbacksC0856t);
        }
        d(abstractComponentCallbacksC0856t.f6154e, z3);
    }

    public final void d(String str, boolean z3) {
        HashMap hashMap = this.d;
        L l3 = (L) hashMap.get(str);
        if (l3 != null) {
            if (z3) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(l3.d.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    l3.b((String) it.next(), true);
                }
            }
            l3.a();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f6021e;
        androidx.lifecycle.M m3 = (androidx.lifecycle.M) hashMap2.get(str);
        if (m3 != null) {
            m3.a();
            hashMap2.remove(str);
        }
    }

    public final void e(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (this.f6024h) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f6020c.remove(abstractComponentCallbacksC0856t.f6154e) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + abstractComponentCallbacksC0856t);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || L.class != obj.getClass()) {
            return false;
        }
        L l3 = (L) obj;
        if (this.f6020c.equals(l3.f6020c) && this.d.equals(l3.d) && this.f6021e.equals(l3.f6021e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.d.hashCode();
        return this.f6021e.hashCode() + ((hashCode + (this.f6020c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f6020c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f6021e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
