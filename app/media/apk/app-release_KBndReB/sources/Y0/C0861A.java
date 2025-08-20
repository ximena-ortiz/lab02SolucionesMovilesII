package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzam;
/* renamed from: y0.A  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0861A {

    /* renamed from: a  reason: collision with root package name */
    public final zzam f6193a;

    public C0861A(zzam zzamVar) {
        this.f6193a = zzamVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0861A)) {
            return false;
        }
        try {
            return this.f6193a.zzn(((C0861A) obj).f6193a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6193a.zzf();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
