package p0;

import W0.z;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import o0.BinderC0690b;
import o0.InterfaceC0689a;
/* loaded from: classes.dex */
public final class k extends zza {
    public final InterfaceC0689a a(BinderC0690b binderC0690b, String str, int i3) {
        Parcel zza = zza();
        zzc.zze(zza, binderC0690b);
        zza.writeString(str);
        zza.writeInt(i3);
        return z.i(zzB(2, zza));
    }

    public final InterfaceC0689a b(BinderC0690b binderC0690b, String str, int i3, BinderC0690b binderC0690b2) {
        Parcel zza = zza();
        zzc.zze(zza, binderC0690b);
        zza.writeString(str);
        zza.writeInt(i3);
        zzc.zze(zza, binderC0690b2);
        return z.i(zzB(8, zza));
    }

    public final InterfaceC0689a c(BinderC0690b binderC0690b, String str, int i3) {
        Parcel zza = zza();
        zzc.zze(zza, binderC0690b);
        zza.writeString(str);
        zza.writeInt(i3);
        return z.i(zzB(4, zza));
    }
}
