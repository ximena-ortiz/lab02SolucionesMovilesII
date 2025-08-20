package a2;

import b2.C0357m;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class A0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0 f2711b;

    public /* synthetic */ A0(C0 c02, int i3) {
        this.f2710a = i3;
        this.f2711b = c02;
    }

    private final void a() {
        C0 c02;
        boolean z3;
        synchronized (this.f2711b) {
            c02 = this.f2711b;
            if (c02.d != 6) {
                c02.d = 6;
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            D1.i iVar = c02.f2731c;
            iVar.getClass();
            ((C0357m) iVar.f393b).c(Y1.m0.f2532n.g("Keepalive failed. The connection is likely gone"));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f2710a) {
            case 0:
                a();
                return;
            default:
                synchronized (this.f2711b) {
                    try {
                        C0 c02 = this.f2711b;
                        c02.f2733f = null;
                        int i3 = c02.d;
                        if (i3 == 2) {
                            c02.d = 4;
                            c02.f2732e = c02.f2729a.schedule(c02.f2734g, c02.f2737j, TimeUnit.NANOSECONDS);
                            z3 = true;
                        } else {
                            if (i3 == 3) {
                                ScheduledExecutorService scheduledExecutorService = c02.f2729a;
                                D0 d02 = c02.f2735h;
                                long j3 = c02.f2736i;
                                E0.i iVar = c02.f2730b;
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                c02.f2733f = scheduledExecutorService.schedule(d02, j3 - iVar.a(timeUnit), timeUnit);
                                this.f2711b.d = 2;
                            }
                            z3 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z3) {
                    D1.i iVar2 = this.f2711b.f2731c;
                    iVar2.getClass();
                    ((C0357m) iVar2.f393b).r(new B0(iVar2));
                    return;
                }
                return;
        }
    }
}
