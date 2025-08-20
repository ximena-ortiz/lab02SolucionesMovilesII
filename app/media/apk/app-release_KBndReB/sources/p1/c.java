package p1;

import W1.C0153f;
import W1.C0157i;
import W1.C0173z;
import W1.r;
import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import q1.C0724b;
import q1.C0725c;
import q1.C0726d;
import r1.C0736h;
import s1.C0739a;
import w0.InterfaceC0816a;
import w0.InterfaceC0817b;
import w0.InterfaceC0819d;
import y0.C0881n;
/* loaded from: classes.dex */
public final class c implements InterfaceC0816a, InterfaceC0819d, InterfaceC0817b {

    /* renamed from: a  reason: collision with root package name */
    public final r f5573a;

    /* renamed from: b  reason: collision with root package name */
    public final C0739a f5574b;

    /* renamed from: c  reason: collision with root package name */
    public final C0739a f5575c;
    public final C0726d d;

    /* renamed from: g  reason: collision with root package name */
    public C0736h f5576g;

    /* renamed from: h  reason: collision with root package name */
    public final C0173z f5577h;

    /* renamed from: i  reason: collision with root package name */
    public CameraPosition f5578i;

    /* renamed from: j  reason: collision with root package name */
    public b f5579j;

    /* renamed from: k  reason: collision with root package name */
    public final ReentrantReadWriteLock f5580k = new ReentrantReadWriteLock();

    /* renamed from: l  reason: collision with root package name */
    public C0157i f5581l;

    /* renamed from: m  reason: collision with root package name */
    public C0153f f5582m;

    /* JADX WARN: Type inference failed for: r2v1, types: [q1.d, A.b] */
    public c(Context context, C0173z c0173z, r rVar) {
        this.f5577h = c0173z;
        this.f5573a = rVar;
        rVar.getClass();
        this.f5575c = new C0739a(rVar);
        this.f5574b = new C0739a(rVar);
        this.f5576g = new C0736h(context, c0173z, this);
        C0725c c0725c = new C0725c(new C0724b());
        ?? bVar = new A.b(2);
        bVar.f5602b = c0725c;
        this.d = bVar;
        this.f5579j = new b(this);
        this.f5576g.c();
    }

    @Override // w0.InterfaceC0819d
    public final boolean B(C0881n c0881n) {
        return this.f5573a.B(c0881n);
    }

    @Override // w0.InterfaceC0816a
    public final void F() {
        C0736h c0736h = this.f5576g;
        if (c0736h instanceof InterfaceC0816a) {
            ((InterfaceC0816a) c0736h).F();
        }
        C0173z c0173z = this.f5577h;
        c0173z.R();
        this.d.getClass();
        CameraPosition cameraPosition = this.f5578i;
        if (cameraPosition != null) {
            if (cameraPosition.f4223b == c0173z.R().f4223b) {
                return;
            }
        }
        this.f5578i = c0173z.R();
        a();
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f5580k;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f5579j.cancel(true);
            b bVar = new b(this);
            this.f5579j = bVar;
            bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f5577h.R().f4223b));
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // w0.InterfaceC0817b
    public final void b(C0881n c0881n) {
        this.f5573a.b(c0881n);
    }
}
