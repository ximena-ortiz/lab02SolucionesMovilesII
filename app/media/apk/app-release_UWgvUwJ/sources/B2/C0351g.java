package b2;

import T0.U;
import Y1.AbstractC0215u;
import Y1.S;
import Y1.u0;
import a2.AbstractC0270h0;
import a2.C0;
import a2.V0;
import a2.h2;
import a2.j2;
import c2.C0410b;
import c2.EnumC0409a;
import e0.C0545i;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
/* renamed from: b2.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0351g extends AbstractC0215u {

    /* renamed from: m  reason: collision with root package name */
    public static final C0410b f3489m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f3490n;

    /* renamed from: o  reason: collision with root package name */
    public static final D1.i f3491o;

    /* renamed from: a  reason: collision with root package name */
    public final V0 f3492a;

    /* renamed from: e  reason: collision with root package name */
    public SSLSocketFactory f3495e;

    /* renamed from: b  reason: collision with root package name */
    public final h2 f3493b = j2.d;

    /* renamed from: c  reason: collision with root package name */
    public final D1.i f3494c = f3491o;
    public final D1.i d = new D1.i(AbstractC0270h0.f3158q, 16);

    /* renamed from: f  reason: collision with root package name */
    public final C0410b f3496f = f3489m;

    /* renamed from: g  reason: collision with root package name */
    public int f3497g = 1;

    /* renamed from: h  reason: collision with root package name */
    public long f3498h = Long.MAX_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public final long f3499i = AbstractC0270h0.f3153l;

    /* renamed from: j  reason: collision with root package name */
    public final int f3500j = 65535;

    /* renamed from: k  reason: collision with root package name */
    public final int f3501k = 4194304;

    /* renamed from: l  reason: collision with root package name */
    public final int f3502l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    static {
        Logger.getLogger(C0351g.class.getName());
        F.e eVar = new F.e(C0410b.f3811e);
        eVar.c(EnumC0409a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC0409a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC0409a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC0409a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        eVar.h(c2.l.TLS_1_2);
        if (eVar.f553a) {
            eVar.f554b = true;
            f3489m = new C0410b(eVar);
            f3490n = TimeUnit.DAYS.toNanos(1000L);
            f3491o = new D1.i(new U(8), 16);
            EnumSet.of(u0.f2573a, u0.f2574b);
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public C0351g(String str) {
        this.f3492a = new V0(str, new j1.c(this, 16), new C0545i(this, 16));
    }

    @Override // Y1.S
    public final void b(TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(30L);
        this.f3498h = nanos;
        long max = Math.max(nanos, C0.f2728k);
        this.f3498h = max;
        if (max >= f3490n) {
            this.f3498h = Long.MAX_VALUE;
        }
    }

    @Override // Y1.S
    public final void c() {
        this.f3497g = 2;
    }

    @Override // Y1.AbstractC0215u
    public final S d() {
        return this.f3492a;
    }
}
