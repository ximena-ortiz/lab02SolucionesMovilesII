package B2;

import java.util.concurrent.ScheduledFuture;
/* loaded from: classes.dex */
public final class N implements O {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledFuture f100a;

    public N(ScheduledFuture scheduledFuture) {
        this.f100a = scheduledFuture;
    }

    @Override // B2.O
    public final void a() {
        this.f100a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f100a + ']';
    }
}
