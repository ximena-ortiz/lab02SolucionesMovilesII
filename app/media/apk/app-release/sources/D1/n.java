package d1;

import java.util.Date;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final C0514f f4668a;

    /* renamed from: b  reason: collision with root package name */
    public final EnumC0513e f4669b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4670c;
    public final long d;

    /* renamed from: e  reason: collision with root package name */
    public long f4671e;

    /* renamed from: h  reason: collision with root package name */
    public A1.b f4674h;

    /* renamed from: g  reason: collision with root package name */
    public long f4673g = new Date().getTime();

    /* renamed from: f  reason: collision with root package name */
    public long f4672f = 0;

    public n(C0514f c0514f, EnumC0513e enumC0513e, long j3, long j4) {
        this.f4668a = c0514f;
        this.f4669b = enumC0513e;
        this.f4670c = j3;
        this.d = j4;
        this.f4671e = j4;
    }

    public final void a(Runnable runnable) {
        A1.b bVar = this.f4674h;
        if (bVar != null) {
            bVar.G();
            this.f4674h = null;
        }
        long random = this.f4672f + ((long) ((Math.random() - 0.5d) * this.f4672f));
        long max = Math.max(0L, new Date().getTime() - this.f4673g);
        long max2 = Math.max(0L, random - max);
        if (this.f4672f > 0) {
            AbstractC0832d.s(1, n.class.getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", Long.valueOf(max2), Long.valueOf(this.f4672f), Long.valueOf(random), Long.valueOf(max));
        }
        this.f4674h = this.f4668a.b(this.f4669b, max2, new RunnableC0515g(1, this, runnable));
        long j3 = (long) (this.f4672f * 1.5d);
        this.f4672f = j3;
        long j4 = this.f4670c;
        if (j3 < j4) {
            this.f4672f = j4;
        } else {
            long j5 = this.f4671e;
            if (j3 > j5) {
                this.f4672f = j5;
            }
        }
        this.f4671e = this.d;
    }
}
