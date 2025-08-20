package I2;

import B2.E;
import C1.D;
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f731c;

    public i(Runnable runnable, long j3, D d) {
        super(j3, d);
        this.f731c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f731c.run();
        } finally {
            this.f730b.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f731c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(E.i(runnable));
        sb.append(", ");
        sb.append(this.f729a);
        sb.append(", ");
        sb.append(this.f730b);
        sb.append(']');
        return sb.toString();
    }
}
