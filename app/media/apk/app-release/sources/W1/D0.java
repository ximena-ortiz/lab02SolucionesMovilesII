package W1;

import android.os.RemoteException;
import y0.C0861A;
/* loaded from: classes.dex */
public final class D0 implements E0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0861A f1928a;

    public D0(C0861A c0861a) {
        this.f1928a = c0861a;
    }

    @Override // W1.E0
    public final void a(float f3) {
        C0861A c0861a = this.f1928a;
        c0861a.getClass();
        try {
            c0861a.f6193a.zzm(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.E0
    public final void b(boolean z3) {
        C0861A c0861a = this.f1928a;
        c0861a.getClass();
        try {
            c0861a.f6193a.zzl(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.E0
    public final void c(float f3) {
        C0861A c0861a = this.f1928a;
        c0861a.getClass();
        try {
            c0861a.f6193a.zzk(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.E0
    public final void d(boolean z3) {
        C0861A c0861a = this.f1928a;
        c0861a.getClass();
        try {
            c0861a.f6193a.zzj(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
