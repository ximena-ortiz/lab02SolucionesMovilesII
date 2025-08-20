package Y1;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* renamed from: Y1.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0212q implements Comparable {
    public static final C0204i d = new C0204i(3);

    /* renamed from: e  reason: collision with root package name */
    public static final long f2548e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f2549f;

    /* renamed from: i  reason: collision with root package name */
    public static final long f2550i;

    /* renamed from: a  reason: collision with root package name */
    public final C0204i f2551a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2552b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f2553c;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f2548e = nanos;
        f2549f = -nanos;
        f2550i = TimeUnit.SECONDS.toNanos(1L);
    }

    public C0212q(long j3) {
        boolean z3;
        C0204i c0204i = d;
        long nanoTime = System.nanoTime();
        this.f2551a = c0204i;
        long min = Math.min(f2548e, Math.max(f2549f, j3));
        this.f2552b = nanoTime + min;
        if (min <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f2553c = z3;
    }

    public final boolean a() {
        if (!this.f2553c) {
            long j3 = this.f2552b;
            this.f2551a.getClass();
            if (j3 - System.nanoTime() <= 0) {
                this.f2553c = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final long b(TimeUnit timeUnit) {
        this.f2551a.getClass();
        long nanoTime = System.nanoTime();
        if (!this.f2553c && this.f2552b - nanoTime <= 0) {
            this.f2553c = true;
        }
        return timeUnit.convert(this.f2552b - nanoTime, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0212q c0212q = (C0212q) obj;
        C0204i c0204i = c0212q.f2551a;
        C0204i c0204i2 = this.f2551a;
        if (c0204i2 == c0204i) {
            int i3 = ((this.f2552b - c0212q.f2552b) > 0L ? 1 : ((this.f2552b - c0212q.f2552b) == 0L ? 0 : -1));
            if (i3 < 0) {
                return -1;
            }
            if (i3 > 0) {
                return 1;
            }
            return 0;
        }
        throw new AssertionError("Tickers (" + c0204i2 + " and " + c0212q.f2551a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0212q)) {
            return false;
        }
        C0212q c0212q = (C0212q) obj;
        C0204i c0204i = this.f2551a;
        if (c0204i != null ? c0204i != c0212q.f2551a : c0212q.f2551a != null) {
            return false;
        }
        if (this.f2552b == c0212q.f2552b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.f2551a, Long.valueOf(this.f2552b)).hashCode();
    }

    public final String toString() {
        long b3 = b(TimeUnit.NANOSECONDS);
        long abs = Math.abs(b3);
        long j3 = f2550i;
        long j4 = abs / j3;
        long abs2 = Math.abs(b3) % j3;
        StringBuilder sb = new StringBuilder();
        if (b3 < 0) {
            sb.append('-');
        }
        sb.append(j4);
        if (abs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        }
        sb.append("s from now");
        C0204i c0204i = d;
        C0204i c0204i2 = this.f2551a;
        if (c0204i2 != c0204i) {
            sb.append(" (ticker=" + c0204i2 + ")");
        }
        return sb.toString();
    }
}
