package a2;

import Y1.AbstractC0218x;
import com.google.protobuf.AbstractC0458a;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class L extends AbstractC0218x {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f2813a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f2814b;

    /* renamed from: c  reason: collision with root package name */
    public List f2815c = new ArrayList();

    public L(AbstractC0218x abstractC0218x) {
        this.f2813a = abstractC0218x;
    }

    @Override // Y1.AbstractC0218x
    public final void g(Y1.m0 m0Var, Y1.b0 b0Var) {
        q(new Y1.p0(this, m0Var, b0Var, 2));
    }

    @Override // Y1.AbstractC0218x
    public final void h(Y1.b0 b0Var) {
        if (this.f2814b) {
            this.f2813a.h(b0Var);
        } else {
            q(new RunnableC0245G(3, this, b0Var));
        }
    }

    @Override // Y1.AbstractC0218x
    public final void i(AbstractC0458a abstractC0458a) {
        if (this.f2814b) {
            this.f2813a.i(abstractC0458a);
        } else {
            q(new RunnableC0245G(4, this, abstractC0458a));
        }
    }

    @Override // Y1.AbstractC0218x
    public final void j() {
        if (this.f2814b) {
            this.f2813a.j();
        } else {
            q(new K(this, 0));
        }
    }

    public final void q(Runnable runnable) {
        synchronized (this) {
            try {
                if (!this.f2814b) {
                    this.f2815c.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
