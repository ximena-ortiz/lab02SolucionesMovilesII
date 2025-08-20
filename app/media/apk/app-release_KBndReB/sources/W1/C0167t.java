package W1;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.lang.ref.WeakReference;
import y0.C0869b;
import y0.C0881n;
/* renamed from: W1.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0167t implements InterfaceC0168u {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f2173a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2174b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2175c;

    public C0167t(C0881n c0881n, boolean z3) {
        this.f2173a = new WeakReference(c0881n);
        this.f2175c = z3;
        this.f2174b = c0881n.a();
    }

    @Override // W1.InterfaceC0168u
    public final void a(float f3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzC(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void b(boolean z3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzB(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void c(boolean z3) {
        if (((C0881n) this.f2173a.get()) == null) {
            return;
        }
        this.f2175c = z3;
    }

    @Override // W1.InterfaceC0168u
    public final void d(float f3, float f4) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzq(f3, f4);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void e(C0869b c0869b) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzt(c0869b.f6206a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void f(float f3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzp(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void g(boolean z3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzr(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void h(boolean z3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzs(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void i(float f3, float f4) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzv(f3, f4);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void j(float f3) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        try {
            c0881n.f6237a.zzx(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0168u
    public final void k(LatLng latLng) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        c0881n.c(latLng);
    }

    @Override // W1.InterfaceC0168u
    public final void l(String str, String str2) {
        C0881n c0881n = (C0881n) this.f2173a.get();
        if (c0881n == null) {
            return;
        }
        c0881n.d(str);
        try {
            c0881n.f6237a.zzy(str2);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
