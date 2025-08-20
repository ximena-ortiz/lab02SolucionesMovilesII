package com.google.android.gms.internal.p002firebaseauthapi;

import M0.t;
import N0.F;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadk  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadk extends zzaeg<String, F> {
    private final String zzu;
    private final String zzv;

    public zzadk(String str, String str2) {
        super(4);
        com.google.android.gms.common.internal.F.f(str, "code cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "verifyPasswordResetCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        char c3 = 5;
        char c4 = 3;
        zzahg zzahgVar = this.zzm;
        if (zzahgVar.zzg()) {
            zzahgVar.zzc();
        } else {
            zzahgVar.zzb();
        }
        zzahgVar.zzb();
        if (zzahgVar.zzh()) {
            String zzd = zzahgVar.zzd();
            zzd.getClass();
            char c5 = 65535;
            switch (zzd.hashCode()) {
                case -1874510116:
                    if (zzd.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case -1452371317:
                    if (zzd.equals("PASSWORD_RESET")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case -1341836234:
                    if (zzd.equals("VERIFY_EMAIL")) {
                        c5 = 2;
                        break;
                    }
                    break;
                case -1099157829:
                    if (zzd.equals("VERIFY_AND_CHANGE_EMAIL")) {
                        c5 = 3;
                        break;
                    }
                    break;
                case 870738373:
                    if (zzd.equals("EMAIL_SIGNIN")) {
                        c5 = 4;
                        break;
                    }
                    break;
                case 970484929:
                    if (zzd.equals("RECOVER_EMAIL")) {
                        c5 = 5;
                        break;
                    }
                    break;
            }
            switch (c5) {
                case 0:
                    c3 = 6;
                    break;
                case 1:
                    c3 = 0;
                    break;
                case 2:
                    c3 = 1;
                    break;
                case 3:
                    break;
                case 4:
                    c3 = 4;
                    break;
                case 5:
                    c3 = 2;
                    break;
                default:
                    c3 = 3;
                    break;
            }
            if (c3 != 4 && c3 != 3) {
                if (zzahgVar.zzf()) {
                    String zzb = zzahgVar.zzb();
                    t E3 = AbstractC0832d.E(zzahgVar.zza());
                    com.google.android.gms.common.internal.F.e(zzb);
                    com.google.android.gms.common.internal.F.h(E3);
                } else if (zzahgVar.zzg()) {
                    String zzc = zzahgVar.zzc();
                    String zzb2 = zzahgVar.zzb();
                    com.google.android.gms.common.internal.F.e(zzc);
                    com.google.android.gms.common.internal.F.e(zzb2);
                } else if (zzahgVar.zze()) {
                    com.google.android.gms.common.internal.F.e(zzahgVar.zzb());
                }
            }
            c4 = c3;
        }
        if (c4 != 0) {
            zza(new Status(17499, null, null, null));
        } else {
            zzb(this.zzm.zzb());
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zzd(this.zzu, this.zzv, this.zzb);
    }
}
