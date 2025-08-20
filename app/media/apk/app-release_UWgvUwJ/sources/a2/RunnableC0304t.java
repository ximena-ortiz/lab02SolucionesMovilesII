package a2;

import Y1.AbstractC0203h;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* renamed from: a2.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0304t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3270a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final long f3271b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3272c;

    public RunnableC0304t(C0307u c0307u, long j3) {
        this.f3272c = c0307u;
        this.f3271b = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double longValue;
        long j3 = this.f3271b;
        Object obj = this.f3272c;
        switch (this.f3270a) {
            case 0:
                j1.c cVar = new j1.c(14);
                C0307u c0307u = (C0307u) obj;
                c0307u.f3289j.e(cVar);
                long abs = Math.abs(j3);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                long nanos = abs / timeUnit.toNanos(1L);
                long abs2 = Math.abs(j3) % timeUnit.toNanos(1L);
                StringBuilder sb = new StringBuilder("deadline exceeded after ");
                if (j3 < 0) {
                    sb.append('-');
                }
                sb.append(nanos);
                Locale locale = Locale.US;
                sb.append(String.format(locale, ".%09d", Long.valueOf(abs2)));
                sb.append("s. ");
                Long l3 = (Long) c0307u.f3288i.a(AbstractC0203h.f2485a);
                if (l3 == null) {
                    longValue = 0.0d;
                } else {
                    longValue = l3.longValue() / C0307u.f3280r;
                }
                sb.append(String.format(locale, "Name resolution delay %.9f seconds. ", Double.valueOf(longValue)));
                sb.append(cVar);
                c0307u.f3289j.g(Y1.m0.f2526h.a(sb.toString()));
                return;
            default:
                FlutterJNI flutterJNI = (FlutterJNI) obj;
                if (flutterJNI.isAttached()) {
                    flutterJNI.unregisterTexture(j3);
                    return;
                }
                return;
        }
    }

    public RunnableC0304t(long j3, FlutterJNI flutterJNI) {
        this.f3271b = j3;
        this.f3272c = flutterJNI;
    }
}
