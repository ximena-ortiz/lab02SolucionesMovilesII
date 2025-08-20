package P0;

import j.C0584a;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class i extends j.h implements ScheduledFuture {

    /* renamed from: j  reason: collision with root package name */
    public final ScheduledFuture f1278j;

    public i(h hVar) {
        this.f1278j = hVar.a(new d0.j(this, 8));
    }

    @Override // j.h
    public final void b() {
        boolean z3;
        ScheduledFuture scheduledFuture = this.f1278j;
        Object obj = this.f5266a;
        if ((obj instanceof C0584a) && ((C0584a) obj).f5251a) {
            z3 = true;
        } else {
            z3 = false;
        }
        scheduledFuture.cancel(z3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f1278j.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f1278j.getDelay(timeUnit);
    }
}
