package N0;

import com.google.android.gms.internal.p002firebaseauthapi.zzahg;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a  reason: collision with root package name */
    public final int f1125a;

    /* renamed from: b  reason: collision with root package name */
    public final E0.a f1126b;

    public M(zzahg zzahgVar) {
        int i3 = 5;
        if (zzahgVar.zzg()) {
            zzahgVar.zzc();
        } else {
            zzahgVar.zzb();
        }
        zzahgVar.zzb();
        E0.a aVar = null;
        if (!zzahgVar.zzh()) {
            this.f1125a = 3;
            this.f1126b = null;
            return;
        }
        String zzd = zzahgVar.zzd();
        zzd.getClass();
        char c3 = 65535;
        switch (zzd.hashCode()) {
            case -1874510116:
                if (zzd.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1452371317:
                if (zzd.equals("PASSWORD_RESET")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1341836234:
                if (zzd.equals("VERIFY_EMAIL")) {
                    c3 = 2;
                    break;
                }
                break;
            case -1099157829:
                if (zzd.equals("VERIFY_AND_CHANGE_EMAIL")) {
                    c3 = 3;
                    break;
                }
                break;
            case 870738373:
                if (zzd.equals("EMAIL_SIGNIN")) {
                    c3 = 4;
                    break;
                }
                break;
            case 970484929:
                if (zzd.equals("RECOVER_EMAIL")) {
                    c3 = 5;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                i3 = 6;
                break;
            case 1:
                i3 = 0;
                break;
            case 2:
                i3 = 1;
                break;
            case 3:
                break;
            case 4:
                i3 = 4;
                break;
            case 5:
                i3 = 2;
                break;
            default:
                i3 = 3;
                break;
        }
        this.f1125a = i3;
        if (i3 != 4 && i3 != 3) {
            if (zzahgVar.zzf()) {
                String zzb = zzahgVar.zzb();
                M0.t E3 = AbstractC0832d.E(zzahgVar.zza());
                aVar = new E0.a();
                com.google.android.gms.common.internal.F.e(zzb);
                aVar.f484b = zzb;
                com.google.android.gms.common.internal.F.h(E3);
            } else if (zzahgVar.zzg()) {
                aVar = new L(zzahgVar.zzc(), zzahgVar.zzb());
            } else if (zzahgVar.zze()) {
                String zzb2 = zzahgVar.zzb();
                aVar = new E0.a();
                com.google.android.gms.common.internal.F.e(zzb2);
                aVar.f484b = zzb2;
            }
            this.f1126b = aVar;
            return;
        }
        this.f1126b = null;
    }
}
