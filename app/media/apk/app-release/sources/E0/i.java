package E0;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f496a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f497b;

    /* renamed from: c  reason: collision with root package name */
    public long f498c;

    public /* synthetic */ i() {
    }

    public long a(TimeUnit timeUnit) {
        long j3;
        if (this.f497b) {
            j3 = System.nanoTime() - this.f498c;
        } else {
            j3 = 0;
        }
        return timeUnit.convert(j3, TimeUnit.NANOSECONDS);
    }

    public void b() {
        AbstractC0832d.l("This stopwatch is already running.", !this.f497b);
        this.f497b = true;
        this.f498c = System.nanoTime();
    }

    public String toString() {
        long j3;
        String str;
        switch (this.f496a) {
            case 0:
                if (this.f497b) {
                    j3 = System.nanoTime() - this.f498c;
                } else {
                    j3 = 0;
                }
                TimeUnit timeUnit = TimeUnit.DAYS;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                if (timeUnit.convert(j3, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.HOURS;
                    if (timeUnit.convert(j3, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MINUTES;
                        if (timeUnit.convert(j3, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.SECONDS;
                            if (timeUnit.convert(j3, timeUnit2) <= 0) {
                                timeUnit = TimeUnit.MILLISECONDS;
                                if (timeUnit.convert(j3, timeUnit2) <= 0) {
                                    timeUnit = TimeUnit.MICROSECONDS;
                                    if (timeUnit.convert(j3, timeUnit2) <= 0) {
                                        timeUnit = timeUnit2;
                                    }
                                }
                            }
                        }
                    }
                }
                double convert = j3 / timeUnit2.convert(1L, timeUnit);
                StringBuilder sb = new StringBuilder();
                int i3 = g.f494a;
                sb.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(convert)));
                sb.append(" ");
                switch (h.f495a[timeUnit.ordinal()]) {
                    case 1:
                        str = "ns";
                        break;
                    case 2:
                        str = "μs";
                        break;
                    case 3:
                        str = "ms";
                        break;
                    case 4:
                        str = "s";
                        break;
                    case 5:
                        str = "min";
                        break;
                    case 6:
                        str = "h";
                        break;
                    case 7:
                        str = "d";
                        break;
                    default:
                        throw new AssertionError();
                }
                sb.append(str);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i(long j3, boolean z3) {
        this.f497b = z3;
        this.f498c = j3;
    }
}
