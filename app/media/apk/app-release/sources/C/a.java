package C;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: j  reason: collision with root package name */
    public static final ThreadPoolExecutor f185j;

    /* renamed from: k  reason: collision with root package name */
    public static f f186k;

    /* renamed from: l  reason: collision with root package name */
    public static volatile ThreadPoolExecutor f187l;

    /* renamed from: a  reason: collision with root package name */
    public final c f188a;

    /* renamed from: b  reason: collision with root package name */
    public final d f189b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f190c = 1;
    public final AtomicBoolean d = new AtomicBoolean();

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f191e = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    public final CountDownLatch f192f;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ d0.e f193i;

    static {
        b bVar = new b(0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), bVar);
        f185j = threadPoolExecutor;
        f187l = threadPoolExecutor;
    }

    public a(d0.e eVar) {
        this.f193i = eVar;
        c cVar = new c(this);
        this.f188a = cVar;
        this.f189b = new d(this, cVar);
        this.f192f = new CountDownLatch(1);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.os.Handler, C.f] */
    public final void a(Object obj) {
        f fVar;
        synchronized (a.class) {
            try {
                if (f186k == null) {
                    f186k = new Handler(Looper.getMainLooper());
                }
                fVar = f186k;
            } catch (Throwable th) {
                throw th;
            }
        }
        fVar.obtainMessage(1, new e(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f193i.c();
    }
}
