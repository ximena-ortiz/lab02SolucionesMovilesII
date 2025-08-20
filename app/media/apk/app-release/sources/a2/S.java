package a2;

import e0.C0545i;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class S implements InterfaceC0316x {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0316x f2886a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f2887b;

    /* renamed from: c  reason: collision with root package name */
    public List f2888c = new ArrayList();

    public S(InterfaceC0316x interfaceC0316x) {
        this.f2886a = interfaceC0316x;
    }

    @Override // a2.InterfaceC0316x
    public final void C(Y1.m0 m0Var, EnumC0313w enumC0313w, Y1.b0 b0Var) {
        a(new RunnableC0248a(this, m0Var, enumC0313w, b0Var, 1));
    }

    public final void a(Runnable runnable) {
        synchronized (this) {
            try {
                if (!this.f2887b) {
                    this.f2888c.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        List<Runnable> list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.f2888c.isEmpty()) {
                        this.f2888c = null;
                        this.f2887b = true;
                        return;
                    }
                    list = this.f2888c;
                    this.f2888c = arrayList;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
            list.clear();
            arrayList = list;
        }
    }

    @Override // a2.InterfaceC0316x
    public final void e(Y1.b0 b0Var) {
        a(new RunnableC0245G(12, this, b0Var));
    }

    @Override // a2.InterfaceC0316x
    public final void f() {
        if (this.f2887b) {
            this.f2886a.f();
        } else {
            a(new K(this, 1));
        }
    }

    @Override // a2.InterfaceC0316x
    public final void p(C0545i c0545i) {
        if (this.f2887b) {
            this.f2886a.p(c0545i);
        } else {
            a(new RunnableC0245G(11, this, c0545i));
        }
    }
}
