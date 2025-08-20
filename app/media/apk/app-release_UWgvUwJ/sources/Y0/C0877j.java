package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzr;
/* renamed from: y0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0877j {

    /* renamed from: a  reason: collision with root package name */
    public final zzr f6221a;

    public C0877j(zzr zzrVar) {
        this.f6221a = zzrVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0877j)) {
            return false;
        }
        try {
            return this.f6221a.zzz(((C0877j) obj).f6221a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6221a.zzi();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
