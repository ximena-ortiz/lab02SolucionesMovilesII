package A;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1a;

    public b(int i3) {
        switch (i3) {
            case 1:
                this.f1a = Collections.newSetFromMap(new IdentityHashMap());
                return;
            case 2:
                this.f1a = new ReentrantReadWriteLock();
                return;
            default:
                this.f1a = new LinkedHashMap();
                return;
        }
    }

    public abstract void a();

    public abstract void b();

    public void c() {
        ((ReentrantReadWriteLock) this.f1a).writeLock().unlock();
    }

    public void d(Object obj, boolean z3) {
        Set set = (Set) this.f1a;
        int size = set.size();
        if (z3) {
            set.add(obj);
            if (size == 0) {
                a();
            }
        } else if (set.remove(obj) && size == 1) {
            b();
        }
    }
}
