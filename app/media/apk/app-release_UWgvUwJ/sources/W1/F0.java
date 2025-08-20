package W1;

import android.util.Log;
import java.util.concurrent.CountDownLatch;
/* loaded from: classes.dex */
public final class F0 implements x0 {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f1936a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    public final int f1937b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1938c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public t0 f1939e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ A1.b f1940f;

    public F0(A1.b bVar, int i3, int i4, int i5) {
        this.f1940f = bVar;
        this.f1937b = i3;
        this.f1938c = i4;
        this.d = i5;
    }

    @Override // W1.x0
    public final void a(Object obj) {
        this.f1939e = (t0) obj;
        this.f1936a.countDown();
    }

    @Override // W1.x0
    public final void b(C0170w c0170w) {
        Log.e("TileProviderController", "Can't get tile: errorCode = " + c0170w.f2195a + ", errorMessage = " + c0170w.getMessage() + ", date = " + c0170w.f2196b);
        this.f1939e = null;
        this.f1936a.countDown();
    }
}
