package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaj;
/* renamed from: y0.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0888u {

    /* renamed from: a  reason: collision with root package name */
    public final zzaj f6274a;

    public C0888u(zzaj zzajVar) {
        com.google.android.gms.common.internal.F.h(zzajVar);
        this.f6274a = zzajVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0888u)) {
            return false;
        }
        try {
            return this.f6274a.zzD(((C0888u) obj).f6274a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6274a.zzh();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
