package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzad;
import com.google.android.gms.maps.model.LatLng;
/* renamed from: y0.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0881n {

    /* renamed from: a  reason: collision with root package name */
    public final zzad f6237a;

    public C0881n(zzad zzadVar) {
        com.google.android.gms.common.internal.F.h(zzadVar);
        this.f6237a = zzadVar;
    }

    public final String a() {
        try {
            return this.f6237a.zzk();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final LatLng b() {
        try {
            return this.f6237a.zzj();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void c(LatLng latLng) {
        if (latLng != null) {
            try {
                this.f6237a.zzw(latLng);
                return;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public final void d(String str) {
        try {
            this.f6237a.zzA(str);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0881n)) {
            return false;
        }
        try {
            return this.f6237a.zzE(((C0881n) obj).f6237a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6237a.zzg();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
