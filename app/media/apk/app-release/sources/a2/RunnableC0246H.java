package a2;

import java.util.LinkedHashSet;
/* renamed from: a2.H  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0246H implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2760a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Q0 f2761b;

    public /* synthetic */ RunnableC0246H(Q0 q02, int i3) {
        this.f2760a = i3;
        this.f2761b = q02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2760a) {
            case 0:
                this.f2761b.f2866f.b();
                return;
            default:
                Q0 q02 = this.f2761b;
                LinkedHashSet linkedHashSet = q02.f2874n.f2880g.f2922E;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(q02);
                    R0 r02 = q02.f2874n;
                    if (r02.f2880g.f2922E.isEmpty()) {
                        U0 u02 = r02.f2880g;
                        u02.f2944c0.d(u02.f2923F, false);
                        U0 u03 = r02.f2880g;
                        u03.f2922E = null;
                        if (u03.f2927J.get()) {
                            r02.f2880g.f2926I.r(U0.f2914j0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
