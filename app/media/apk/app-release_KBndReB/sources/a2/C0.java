package a2;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: k  reason: collision with root package name */
    public static final long f2728k = TimeUnit.SECONDS.toNanos(10);

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f2729a;

    /* renamed from: b  reason: collision with root package name */
    public final E0.i f2730b;

    /* renamed from: c  reason: collision with root package name */
    public final D1.i f2731c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public ScheduledFuture f2732e;

    /* renamed from: f  reason: collision with root package name */
    public ScheduledFuture f2733f;

    /* renamed from: g  reason: collision with root package name */
    public final D0 f2734g;

    /* renamed from: h  reason: collision with root package name */
    public final D0 f2735h;

    /* renamed from: i  reason: collision with root package name */
    public final long f2736i;

    /* renamed from: j  reason: collision with root package name */
    public final long f2737j;

    static {
        TimeUnit.MILLISECONDS.toNanos(10L);
    }

    public C0(D1.i iVar, ScheduledExecutorService scheduledExecutorService, long j3, long j4) {
        E0.i iVar2 = new E0.i();
        this.d = 1;
        this.f2734g = new D0(new A0(this, 0));
        this.f2735h = new D0(new A0(this, 1));
        this.f2731c = iVar;
        AbstractC0832d.h(scheduledExecutorService, "scheduler");
        this.f2729a = scheduledExecutorService;
        this.f2730b = iVar2;
        this.f2736i = j3;
        this.f2737j = j4;
        iVar2.f497b = false;
        iVar2.b();
    }

    public final synchronized void a() {
        try {
            E0.i iVar = this.f2730b;
            boolean z3 = false;
            iVar.f497b = false;
            iVar.b();
            int i3 = this.d;
            if (i3 == 2) {
                this.d = 3;
            } else if (i3 == 4 || i3 == 5) {
                ScheduledFuture scheduledFuture = this.f2732e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.d == 5) {
                    this.d = 1;
                    return;
                }
                this.d = 2;
                if (this.f2733f == null) {
                    z3 = true;
                }
                AbstractC0832d.l("There should be no outstanding pingFuture", z3);
                this.f2733f = this.f2729a.schedule(this.f2735h, this.f2736i, TimeUnit.NANOSECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            int i3 = this.d;
            if (i3 == 1) {
                this.d = 2;
                if (this.f2733f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f2729a;
                    D0 d02 = this.f2735h;
                    long j3 = this.f2736i;
                    E0.i iVar = this.f2730b;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.f2733f = scheduledExecutorService.schedule(d02, j3 - iVar.a(timeUnit), timeUnit);
                }
            } else if (i3 == 5) {
                this.d = 4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
    }
}
