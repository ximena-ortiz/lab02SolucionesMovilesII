package a2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: a2.m0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0285m0 {

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f3218g = Logger.getLogger(C0285m0.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final long f3219a;

    /* renamed from: b  reason: collision with root package name */
    public final E0.i f3220b;

    /* renamed from: c  reason: collision with root package name */
    public LinkedHashMap f3221c = new LinkedHashMap();
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public Y1.n0 f3222e;

    /* renamed from: f  reason: collision with root package name */
    public long f3223f;

    public C0285m0(long j3, E0.i iVar) {
        this.f3219a = j3;
        this.f3220b = iVar;
    }

    public final void a(B0 b02) {
        RunnableC0282l0 runnableC0282l0;
        I0.a aVar = I0.a.f703a;
        synchronized (this) {
            try {
                if (!this.d) {
                    this.f3221c.put(b02, aVar);
                    return;
                }
                Y1.n0 n0Var = this.f3222e;
                if (n0Var != null) {
                    runnableC0282l0 = new RunnableC0282l0(b02, n0Var);
                } else {
                    runnableC0282l0 = new RunnableC0282l0(b02, this.f3223f);
                }
                try {
                    aVar.execute(runnableC0282l0);
                } catch (Throwable th) {
                    f3218g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                long a3 = this.f3220b.a(TimeUnit.NANOSECONDS);
                this.f3223f = a3;
                LinkedHashMap linkedHashMap = this.f3221c;
                this.f3221c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new RunnableC0282l0((B0) entry.getKey(), a3));
                    } catch (Throwable th) {
                        f3218g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(Y1.n0 n0Var) {
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                this.f3222e = n0Var;
                LinkedHashMap linkedHashMap = this.f3221c;
                this.f3221c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new RunnableC0282l0((B0) entry.getKey(), n0Var));
                    } catch (Throwable th) {
                        f3218g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
