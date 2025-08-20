package B2;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class l0 implements InterfaceC0005b0 {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f149b = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_isCompleting");

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f150c = AtomicReferenceFieldUpdater.newUpdater(l0.class, Object.class, "_rootCause");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(l0.class, Object.class, "_exceptionsHolder");
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;

    /* renamed from: a  reason: collision with root package name */
    public final t0 f151a;

    public l0(t0 t0Var, Throwable th) {
        this.f151a = t0Var;
        this._rootCause = th;
    }

    public final void a(Throwable th) {
        Throwable b3 = b();
        if (b3 == null) {
            f150c.set(this, th);
        } else if (th == b3) {
        } else {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
            } else if (obj instanceof Throwable) {
                if (th == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th);
                atomicReferenceFieldUpdater.set(this, arrayList);
            } else if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    public final Throwable b() {
        return (Throwable) f150c.get(this);
    }

    @Override // B2.InterfaceC0005b0
    public final t0 c() {
        return this.f151a;
    }

    public final boolean d() {
        if (b() != null) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (f149b.get(this) != 0) {
            return true;
        }
        return false;
    }

    public final ArrayList f(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable b3 = b();
        if (b3 != null) {
            arrayList.add(0, b3);
        }
        if (th != null && !th.equals(b3)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, E.f87h);
        return arrayList;
    }

    @Override // B2.InterfaceC0005b0
    public final boolean isActive() {
        if (b() == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + b() + ", exceptions=" + d.get(this) + ", list=" + this.f151a + ']';
    }
}
