package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzl;
/* renamed from: y0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0872e {

    /* renamed from: a  reason: collision with root package name */
    public final zzl f6210a;

    public C0872e(zzl zzlVar) {
        com.google.android.gms.common.internal.F.h(zzlVar);
        this.f6210a = zzlVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0872e)) {
            return false;
        }
        try {
            return this.f6210a.zzy(((C0872e) obj).f6210a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6210a.zzi();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
