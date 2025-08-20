package a2;

import W1.C0173z;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: a2.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0278k {

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f3195e = Logger.getLogger(C0278k.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final S0 f3196a;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.s0 f3197b;

    /* renamed from: c  reason: collision with root package name */
    public Z f3198c;
    public C0173z d;

    public C0278k(h2 h2Var, S0 s02, Y1.s0 s0Var) {
        this.f3196a = s02;
        this.f3197b = s0Var;
    }

    public final void a(K k3) {
        this.f3197b.d();
        if (this.f3198c == null) {
            this.f3198c = h2.d();
        }
        C0173z c0173z = this.d;
        if (c0173z != null) {
            Y1.r0 r0Var = (Y1.r0) c0173z.f2207b;
            if (!r0Var.f2561c && !r0Var.f2560b) {
                return;
            }
        }
        long a3 = this.f3198c.a();
        this.d = this.f3197b.c(k3, a3, TimeUnit.NANOSECONDS, this.f3196a);
        f3195e.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(a3));
    }
}
