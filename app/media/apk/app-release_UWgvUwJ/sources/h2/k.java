package h2;

import W1.C0173z;
import Y1.C0208m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public o f4850a;
    public Long d;

    /* renamed from: e  reason: collision with root package name */
    public int f4853e;

    /* renamed from: b  reason: collision with root package name */
    public volatile C0173z f4851b = new C0173z(19);

    /* renamed from: c  reason: collision with root package name */
    public C0173z f4852c = new C0173z(19);

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f4854f = new HashSet();

    public k(o oVar) {
        this.f4850a = oVar;
    }

    public final void a(s sVar) {
        if (d() && !sVar.f4875c) {
            sVar.r();
        } else if (!d() && sVar.f4875c) {
            sVar.f4875c = false;
            C0208m c0208m = sVar.d;
            if (c0208m != null) {
                sVar.f4876e.a(c0208m);
                sVar.f4877f.m(2, "Subchannel unejected: {0}", sVar);
            }
        }
        sVar.f4874b = this;
        this.f4854f.add(sVar);
    }

    public final void b(long j3) {
        this.d = Long.valueOf(j3);
        this.f4853e++;
        Iterator it = this.f4854f.iterator();
        while (it.hasNext()) {
            ((s) it.next()).r();
        }
    }

    public final long c() {
        return ((AtomicLong) this.f4852c.f2208c).get() + ((AtomicLong) this.f4852c.f2207b).get();
    }

    public final boolean d() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public final void e() {
        boolean z3;
        if (this.d != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("not currently ejected", z3);
        this.d = null;
        Iterator it = this.f4854f.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            sVar.f4875c = false;
            C0208m c0208m = sVar.d;
            if (c0208m != null) {
                sVar.f4876e.a(c0208m);
                sVar.f4877f.m(2, "Subchannel unejected: {0}", sVar);
            }
        }
    }

    public final String toString() {
        return "AddressTracker{subchannels=" + this.f4854f + '}';
    }
}
