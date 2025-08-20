package y0;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzag;
/* renamed from: y0.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0886s {

    /* renamed from: a  reason: collision with root package name */
    public final zzag f6263a;

    public C0886s(zzag zzagVar) {
        com.google.android.gms.common.internal.F.h(zzagVar);
        this.f6263a = zzagVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0886s)) {
            return false;
        }
        try {
            return this.f6263a.zzB(((C0886s) obj).f6263a);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final int hashCode() {
        try {
            return this.f6263a.zzi();
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
