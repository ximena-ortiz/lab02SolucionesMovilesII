package W1;

import android.os.RemoteException;
import java.util.ArrayList;
import y0.C0886s;
/* loaded from: classes.dex */
public final class y0 implements z0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0886s f2203a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2204b;

    /* renamed from: c  reason: collision with root package name */
    public final float f2205c;

    public y0(C0886s c0886s, boolean z3, float f3) {
        this.f2203a = c0886s;
        this.f2205c = f3;
        try {
            this.f2204b = c0886s.f6263a.zzk();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0, W1.B0
    public final void a(float f3) {
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzA(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0, W1.B0
    public final void b(boolean z3) {
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzz(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0, W1.B0
    public final void c(boolean z3) {
        try {
            this.f2203a.f6263a.zzp(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0
    public final void d(int i3) {
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzu(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0, W1.B0
    public final void e(boolean z3) {
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzr(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0, W1.B0
    public final void f(ArrayList arrayList) {
        try {
            this.f2203a.f6263a.zzt(arrayList);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0
    public final void g(int i3) {
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzq(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0
    public final void h(float f3) {
        float f4 = f3 * this.f2205c;
        C0886s c0886s = this.f2203a;
        c0886s.getClass();
        try {
            c0886s.f6263a.zzx(f4);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.z0
    public final void k(ArrayList arrayList) {
        try {
            this.f2203a.f6263a.zzs(arrayList);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
