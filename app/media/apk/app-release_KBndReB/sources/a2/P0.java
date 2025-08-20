package a2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class P0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2854a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R0 f2855b;

    public /* synthetic */ P0(R0 r02, int i3) {
        this.f2854a = i3;
        this.f2855b = r02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        switch (this.f2854a) {
            case 0:
                R0 r02 = this.f2855b;
                if (r02.f2880g.f2922E == null) {
                    AtomicReference atomicReference = r02.d;
                    if (atomicReference.get() == U0.m0) {
                        atomicReference.set(null);
                    }
                    r02.f2880g.f2926I.r(U0.f2914j0);
                    return;
                }
                return;
            case 1:
                if (this.f2855b.d.get() == U0.m0) {
                    this.f2855b.d.set(null);
                }
                LinkedHashSet<Q0> linkedHashSet = this.f2855b.f2880g.f2922E;
                if (linkedHashSet != null) {
                    for (Q0 q02 : linkedHashSet) {
                        q02.a("Channel is forcefully shutdown", null);
                    }
                }
                L1.m mVar = this.f2855b.f2880g.f2926I;
                Y1.m0 m0Var = U0.f2913i0;
                mVar.r(m0Var);
                synchronized (mVar.f881b) {
                    arrayList = new ArrayList((HashSet) mVar.f882c);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0310v) it.next()).g(m0Var);
                }
                ((U0) mVar.f883g).f2925H.c(m0Var);
                return;
            default:
                this.f2855b.f2880g.C();
                return;
        }
    }
}
