package a2;

import Y1.AbstractC0203h;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class K1 extends AbstractC0203h {

    /* renamed from: b  reason: collision with root package name */
    public final P1 f2811b;

    /* renamed from: c  reason: collision with root package name */
    public long f2812c;
    public final /* synthetic */ J0 d;

    public K1(J0 j02, P1 p12) {
        this.d = j02;
        this.f2811b = p12;
    }

    @Override // Y1.AbstractC0203h
    public final void l(long j3) {
        D1 d12;
        if (this.d.f2792o.f2826f != null) {
            return;
        }
        synchronized (this.d.f2786i) {
            try {
                if (this.d.f2792o.f2826f == null) {
                    P1 p12 = this.f2811b;
                    if (!p12.f2857b) {
                        long j4 = this.f2812c + j3;
                        this.f2812c = j4;
                        J0 j02 = this.d;
                        long j5 = j02.f2797t;
                        if (j4 <= j5) {
                            return;
                        }
                        if (j4 > j02.f2788k) {
                            p12.f2858c = true;
                        } else {
                            long addAndGet = ((AtomicLong) j02.f2787j.f5300b).addAndGet(j4 - j5);
                            J0 j03 = this.d;
                            j03.f2797t = this.f2812c;
                            if (addAndGet > j03.f2789l) {
                                this.f2811b.f2858c = true;
                            }
                        }
                        P1 p13 = this.f2811b;
                        if (p13.f2858c) {
                            d12 = this.d.o(p13);
                        } else {
                            d12 = null;
                        }
                        if (d12 != null) {
                            d12.run();
                        }
                    }
                }
            } finally {
            }
        }
    }
}
