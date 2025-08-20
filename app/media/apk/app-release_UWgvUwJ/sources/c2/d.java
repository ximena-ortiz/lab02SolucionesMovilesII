package C2;

import B2.B;
import B2.C0021l;
import B2.D0;
import B2.InterfaceC0011e0;
import B2.J;
import B2.M;
import B2.O;
import B2.s0;
import B2.u0;
import B2.x0;
import G2.o;
import W0.z;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.i;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class d extends s0 implements J {
    private volatile d _immediate;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f338c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f339e;

    /* renamed from: f  reason: collision with root package name */
    public final d f340f;

    public d(Handler handler, String str, boolean z3) {
        this.f338c = handler;
        this.d = str;
        this.f339e = z3;
        this._immediate = z3 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f340f = dVar;
    }

    @Override // B2.J
    public final void a(long j3, C0021l c0021l) {
        x0 x0Var = new x0(1, c0021l, this);
        if (j3 > 4611686018427387903L) {
            j3 = 4611686018427387903L;
        }
        if (this.f338c.postDelayed(x0Var, j3)) {
            c0021l.u(new K2.b(2, this, x0Var));
        } else {
            g(c0021l.f148e, x0Var);
        }
    }

    @Override // B2.J
    public final O d(long j3, final D0 d02, InterfaceC0630i interfaceC0630i) {
        if (j3 > 4611686018427387903L) {
            j3 = 4611686018427387903L;
        }
        if (this.f338c.postDelayed(d02, j3)) {
            return new O() { // from class: C2.c
                @Override // B2.O
                public final void a() {
                    d.this.f338c.removeCallbacks(d02);
                }
            };
        }
        g(interfaceC0630i, d02);
        return u0.f173a;
    }

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        if (!this.f338c.post(runnable)) {
            g(interfaceC0630i, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d) && ((d) obj).f338c == this.f338c) {
            return true;
        }
        return false;
    }

    @Override // B2.A
    public final boolean f() {
        if (this.f339e && i.a(Looper.myLooper(), this.f338c.getLooper())) {
            return false;
        }
        return true;
    }

    public final void g(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) interfaceC0630i.get(B.f77b);
        if (interfaceC0011e0 != null) {
            interfaceC0011e0.cancel(cancellationException);
        }
        M.f99b.e(interfaceC0630i, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f338c);
    }

    @Override // B2.A
    public final String toString() {
        d dVar;
        String str;
        I2.d dVar2 = M.f98a;
        s0 s0Var = o.f667a;
        if (this == s0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = ((d) s0Var).f340f;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            if (this == dVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String str2 = this.d;
            if (str2 == null) {
                str2 = this.f338c.toString();
            }
            if (this.f339e) {
                return z.f(str2, ".immediate");
            }
            return str2;
        }
        return str;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
