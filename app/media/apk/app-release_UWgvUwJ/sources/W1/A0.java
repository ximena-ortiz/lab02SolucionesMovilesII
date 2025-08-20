package W1;

import android.os.RemoteException;
import java.util.ArrayList;
import y0.C0871d;
import y0.C0888u;
/* loaded from: classes.dex */
public final class A0 implements B0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0888u f1917a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1918b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1919c;

    public A0(C0888u c0888u, boolean z3, float f3) {
        this.f1917a = c0888u;
        this.f1919c = f3;
        try {
            this.f1918b = c0888u.f6274a.zzl();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void a(float f3) {
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzC(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void b(boolean z3) {
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzA(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void c(boolean z3) {
        try {
            this.f1917a.f6274a.zzq(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void e(boolean z3) {
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzt(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void f(ArrayList arrayList) {
        try {
            this.f1917a.f6274a.zzw(arrayList);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void i(ArrayList arrayList) {
        try {
            this.f1917a.f6274a.zzv(arrayList);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void j(C0871d c0871d) {
        try {
            this.f1917a.f6274a.zzs(c0871d);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void l(C0871d c0871d) {
        try {
            this.f1917a.f6274a.zzy(c0871d);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void o(int i3) {
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzr(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void p(int i3) {
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzu(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.B0
    public final void q(float f3) {
        float f4 = f3 * this.f1919c;
        C0888u c0888u = this.f1917a;
        c0888u.getClass();
        try {
            c0888u.f6274a.zzB(f4);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
