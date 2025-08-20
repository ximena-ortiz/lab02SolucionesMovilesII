package W1;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import y0.C0872e;
/* renamed from: W1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145b implements InterfaceC0147c {

    /* renamed from: a  reason: collision with root package name */
    public final C0872e f1987a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1988b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1989c;

    public C0145b(C0872e c0872e, boolean z3, float f3) {
        this.f1987a = c0872e;
        this.f1989c = f3;
        try {
            this.f1988b = c0872e.f6210a.zzl();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void a(float f3) {
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzx(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void b(boolean z3) {
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzw(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void c(boolean z3) {
        try {
            this.f1987a.f6210a.zzp(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public final void d(int i3) {
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzs(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public final void g(int i3) {
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzq(i3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public final void h(float f3) {
        float f4 = f3 * this.f1989c;
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzu(f4);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c
    public final void m(double d) {
        C0872e c0872e = this.f1987a;
        c0872e.getClass();
        try {
            c0872e.f6210a.zzr(d);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0147c
    public final void n(LatLng latLng) {
        try {
            this.f1987a.f6210a.zzo(latLng);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
