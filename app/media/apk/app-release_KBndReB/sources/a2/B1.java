package a2;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class B1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2726a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ G1.e f2727b;

    public /* synthetic */ B1(G1.e eVar, int i3) {
        this.f2726a = i3;
        this.f2727b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2726a) {
            case 0:
                G1.e eVar = this.f2727b;
                if (!eVar.f630b) {
                    eVar.f634g = null;
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long a3 = eVar.f629a - ((E0.i) eVar.f633f).a(timeUnit);
                if (a3 > 0) {
                    eVar.f634g = ((ScheduledExecutorService) eVar.f631c).schedule(new B1(eVar, 1), a3, timeUnit);
                    return;
                }
                eVar.f630b = false;
                eVar.f634g = null;
                ((G0) eVar.f632e).run();
                return;
            default:
                G1.e eVar2 = this.f2727b;
                ((Y1.s0) eVar2.d).execute(new B1(eVar2, 0));
                return;
        }
    }
}
