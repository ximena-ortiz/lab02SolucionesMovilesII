package W1;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzr;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import y0.C0869b;
import y0.C0877j;
/* renamed from: W1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0161m implements InterfaceC0162n {

    /* renamed from: a  reason: collision with root package name */
    public final C0877j f2116a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2117b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2118c;

    public C0161m(C0877j c0877j, boolean z3) {
        this.f2116a = c0877j;
        try {
            this.f2117b = c0877j.f6221a.zzm();
            this.f2118c = z3;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void a(float f3) {
        C0877j c0877j = this.f2116a;
        c0877j.getClass();
        try {
            c0877j.f6221a.zzy(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void b(boolean z3) {
        C0877j c0877j = this.f2116a;
        c0877j.getClass();
        try {
            c0877j.f6221a.zzx(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void c(float f3) {
        C0877j c0877j = this.f2116a;
        c0877j.getClass();
        try {
            c0877j.f6221a.zzw(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void f(boolean z3) {
        C0877j c0877j = this.f2116a;
        c0877j.getClass();
        try {
            c0877j.f6221a.zzp(z3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void h(LatLng latLng, Float f3, Float f4) {
        zzr zzrVar = this.f2116a.f6221a;
        try {
            zzrVar.zzt(latLng);
            if (f4 == null) {
                try {
                    zzrVar.zzq(f3.floatValue());
                    return;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
            try {
                zzrVar.zzr(f3.floatValue(), f4.floatValue());
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void k(float f3) {
        C0877j c0877j = this.f2116a;
        c0877j.getClass();
        try {
            c0877j.f6221a.zzo(f3);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void l(C0869b c0869b) {
        C0877j c0877j = this.f2116a;
        try {
            c0877j.f6221a.zzs(c0869b.f6206a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void n(LatLngBounds latLngBounds) {
        try {
            this.f2116a.f6221a.zzu(latLngBounds);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0162n
    public final void d(float f3, float f4) {
    }
}
