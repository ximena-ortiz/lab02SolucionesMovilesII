package b2;

import a2.C0266g;
import a2.d2;
import a2.e2;
import a2.h2;
import c2.C0410b;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;
import x0.AbstractC0832d;
/* renamed from: b2.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0350f implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final D1.i f3476a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3477b;

    /* renamed from: c  reason: collision with root package name */
    public final D1.i f3478c;
    public final ScheduledExecutorService d;

    /* renamed from: e  reason: collision with root package name */
    public final h2 f3479e;

    /* renamed from: f  reason: collision with root package name */
    public final SSLSocketFactory f3480f;

    /* renamed from: i  reason: collision with root package name */
    public final C0410b f3481i;

    /* renamed from: j  reason: collision with root package name */
    public final int f3482j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f3483k;

    /* renamed from: l  reason: collision with root package name */
    public final C0266g f3484l;

    /* renamed from: m  reason: collision with root package name */
    public final long f3485m;

    /* renamed from: n  reason: collision with root package name */
    public final int f3486n;

    /* renamed from: o  reason: collision with root package name */
    public final int f3487o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3488p;

    public C0350f(D1.i iVar, D1.i iVar2, SSLSocketFactory sSLSocketFactory, C0410b c0410b, int i3, boolean z3, long j3, long j4, int i4, int i5, h2 h2Var) {
        this.f3476a = iVar;
        this.f3477b = (Executor) e2.a((d2) iVar.f393b);
        this.f3478c = iVar2;
        this.d = (ScheduledExecutorService) e2.a((d2) iVar2.f393b);
        this.f3480f = sSLSocketFactory;
        this.f3481i = c0410b;
        this.f3482j = i3;
        this.f3483k = z3;
        this.f3484l = new C0266g(j3);
        this.f3485m = j4;
        this.f3486n = i4;
        this.f3487o = i5;
        AbstractC0832d.h(h2Var, "transportTracerFactory");
        this.f3479e = h2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3488p) {
            return;
        }
        this.f3488p = true;
        e2.b((d2) this.f3476a.f393b, this.f3477b);
        e2.b((d2) this.f3478c.f393b, this.d);
    }
}
