package a2;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class h2 implements InterfaceC0239A, d2, Y1.X, Y1.a0 {

    /* renamed from: b  reason: collision with root package name */
    public static final h2 f3171b = new h2(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3172a;

    public /* synthetic */ h2(int i3) {
        this.f3172a = i3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [a2.Z, java.lang.Object] */
    public static Z d() {
        ?? obj = new Object();
        obj.f3050a = new Random();
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        obj.f3051b = TimeUnit.MINUTES.toNanos(2L);
        obj.f3052c = 1.6d;
        obj.d = 0.2d;
        obj.f3053e = nanos;
        return obj;
    }

    @Override // Y1.a0
    /* renamed from: a */
    public byte[] mo0a(Object obj) {
        switch (this.f3172a) {
            case 11:
                return (byte[]) obj;
            default:
                Integer num = (Integer) obj;
                throw new UnsupportedOperationException();
        }
    }

    @Override // a2.InterfaceC0239A
    public int b(AbstractC0257d abstractC0257d, int i3, Object obj, int i4) {
        switch (this.f3172a) {
            case 2:
                Void r4 = (Void) obj;
                return abstractC0257d.j();
            case 3:
                Void r42 = (Void) obj;
                abstractC0257d.m(i3);
                return 0;
            case 4:
                abstractC0257d.i((byte[]) obj, i4, i3);
                return i4 + i3;
            case 5:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                int limit = byteBuffer.limit();
                byteBuffer.limit(byteBuffer.position() + i3);
                abstractC0257d.h(byteBuffer);
                byteBuffer.limit(limit);
                return 0;
            default:
                abstractC0257d.g((OutputStream) obj, i3);
                return 0;
        }
    }

    public long c() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    @Override // a2.d2
    public Object e() {
        switch (this.f3172a) {
            case 8:
                return Executors.newCachedThreadPool(AbstractC0270h0.e("grpc-default-executor-%d"));
            default:
                ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, AbstractC0270h0.e("grpc-timer-%d"));
                try {
                    newScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(newScheduledThreadPool, Boolean.TRUE);
                } catch (NoSuchMethodException unused) {
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    throw new RuntimeException(e4);
                }
                return Executors.unconfigurableScheduledExecutorService(newScheduledThreadPool);
        }
    }

    @Override // a2.d2
    public void f(Object obj) {
        switch (this.f3172a) {
            case 8:
                ((ExecutorService) ((Executor) obj)).shutdown();
                return;
            default:
                ((ScheduledExecutorService) obj).shutdown();
                return;
        }
    }

    @Override // Y1.X
    public Object g(String str) {
        boolean z3;
        boolean z4;
        if (str.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.d("empty timeout", z3);
        if (str.length() <= 9) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0832d.d("bad timeout format", z4);
        long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
        char charAt = str.charAt(str.length() - 1);
        if (charAt != 'H') {
            if (charAt != 'M') {
                if (charAt != 'S') {
                    if (charAt != 'u') {
                        if (charAt != 'm') {
                            if (charAt == 'n') {
                                return Long.valueOf(parseLong);
                            }
                            throw new IllegalArgumentException("Invalid timeout unit: " + charAt);
                        }
                        return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(parseLong));
                    }
                    return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(parseLong));
                }
                return Long.valueOf(TimeUnit.SECONDS.toNanos(parseLong));
            }
            return Long.valueOf(TimeUnit.MINUTES.toNanos(parseLong));
        }
        return Long.valueOf(TimeUnit.HOURS.toNanos(parseLong));
    }

    @Override // Y1.a0
    public Object h(byte[] bArr) {
        switch (this.f3172a) {
            case 11:
                return bArr;
            default:
                if (bArr.length >= 3) {
                    int i3 = (bArr[1] - 48) * 10;
                    return Integer.valueOf((bArr[2] - 48) + i3 + ((bArr[0] - 48) * 100));
                }
                throw new NumberFormatException("Malformed status code ".concat(new String(bArr, Y1.F.f2410a)));
        }
    }

    public String toString() {
        switch (this.f3172a) {
            case 8:
                return "grpc-default-executor";
            default:
                return super.toString();
        }
    }

    @Override // Y1.X
    public String a(Object obj) {
        Long l3 = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l3.longValue() >= 0) {
            if (l3.longValue() < 100000000) {
                return l3 + "n";
            } else if (l3.longValue() < 100000000000L) {
                return timeUnit.toMicros(l3.longValue()) + "u";
            } else if (l3.longValue() < 100000000000000L) {
                return timeUnit.toMillis(l3.longValue()) + "m";
            } else if (l3.longValue() < 100000000000000000L) {
                return timeUnit.toSeconds(l3.longValue()) + "S";
            } else if (l3.longValue() < 6000000000000000000L) {
                return timeUnit.toMinutes(l3.longValue()) + "M";
            } else {
                return timeUnit.toHours(l3.longValue()) + "H";
            }
        }
        throw new IllegalArgumentException("Timeout too small");
    }
}
