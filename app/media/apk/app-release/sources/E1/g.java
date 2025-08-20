package E1;

import D1.i;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class g implements M1.f, h {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f520a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f521b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f522c;
    public final Object d;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicBoolean f523g;

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f524h;

    /* renamed from: i  reason: collision with root package name */
    public int f525i;

    /* renamed from: j  reason: collision with root package name */
    public final i f526j;

    public g(FlutterJNI flutterJNI) {
        Object obj = A1.b.U().f7c;
        this.f521b = new HashMap();
        this.f522c = new HashMap();
        this.d = new Object();
        this.f523g = new AtomicBoolean(false);
        this.f524h = new HashMap();
        this.f525i = 1;
        this.f526j = new i(3);
        new WeakHashMap();
        this.f520a = flutterJNI;
    }

    public final void a(final String str, final e eVar, final ByteBuffer byteBuffer, final int i3, final long j3) {
        i iVar;
        if (eVar != null) {
            iVar = eVar.f516b;
        } else {
            iVar = null;
        }
        String a3 = X1.a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            H.a.a(i3, AbstractC0822g.r(a3));
        } else {
            String r3 = AbstractC0822g.r(a3);
            try {
                if (AbstractC0822g.f5919e == null) {
                    AbstractC0822g.f5919e = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                AbstractC0822g.f5919e.invoke(null, Long.valueOf(AbstractC0822g.f5918c), r3, Integer.valueOf(i3));
            } catch (Exception e3) {
                AbstractC0822g.j("asyncTraceBegin", e3);
            }
        }
        Runnable runnable = new Runnable() { // from class: E1.c
            @Override // java.lang.Runnable
            public final void run() {
                long j4 = j3;
                FlutterJNI flutterJNI = g.this.f520a;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String a4 = X1.a.a(sb.toString());
                int i4 = Build.VERSION.SDK_INT;
                int i5 = i3;
                if (i4 >= 29) {
                    H.a.b(i5, AbstractC0822g.r(a4));
                } else {
                    String r4 = AbstractC0822g.r(a4);
                    try {
                        if (AbstractC0822g.f5920f == null) {
                            AbstractC0822g.f5920f = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        AbstractC0822g.f5920f.invoke(null, Long.valueOf(AbstractC0822g.f5918c), r4, Integer.valueOf(i5));
                    } catch (Exception e4) {
                        AbstractC0822g.j("asyncTraceEnd", e4);
                    }
                }
                try {
                    X1.a.d("DartMessenger#handleMessageFromDart on " + str2);
                    e eVar2 = eVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    if (eVar2 != null) {
                        try {
                            try {
                                eVar2.f515a.y(byteBuffer2, new f(flutterJNI, i5));
                            } catch (Error e5) {
                                Thread currentThread = Thread.currentThread();
                                if (currentThread.getUncaughtExceptionHandler() != null) {
                                    currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e5);
                                } else {
                                    throw e5;
                                }
                            }
                        } catch (Exception e6) {
                            Log.e("DartMessenger", "Uncaught exception in binary message listener", e6);
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i5);
                        }
                    } else {
                        flutterJNI.invokePlatformMessageEmptyResponseCallback(i5);
                    }
                    if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                        byteBuffer2.limit(0);
                    }
                    Trace.endSection();
                } finally {
                    flutterJNI.cleanupMessageData(j4);
                }
            }
        };
        if (iVar == null) {
            iVar = this.f526j;
        }
        ((Handler) iVar.f393b).post(runnable);
    }

    public final void b(String str, M1.d dVar) {
        if (dVar == null) {
            synchronized (this.d) {
                this.f521b.remove(str);
            }
            return;
        }
        synchronized (this.d) {
            try {
                this.f521b.put(str, new e(dVar, null));
                List<d> list = (List) this.f522c.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    a(str, (e) this.f521b.get(str), dVar2.f512a, dVar2.f513b, dVar2.f514c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M1.f
    public final void e(String str, ByteBuffer byteBuffer) {
        h(str, byteBuffer, null);
    }

    @Override // M1.f
    public final void f(String str, M1.d dVar) {
        b(str, dVar);
    }

    @Override // M1.f
    public final void h(String str, ByteBuffer byteBuffer, M1.e eVar) {
        X1.a.d("DartMessenger#send on " + str);
        try {
            int i3 = this.f525i;
            this.f525i = i3 + 1;
            if (eVar != null) {
                this.f524h.put(Integer.valueOf(i3), eVar);
            }
            FlutterJNI flutterJNI = this.f520a;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i3);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i3);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
