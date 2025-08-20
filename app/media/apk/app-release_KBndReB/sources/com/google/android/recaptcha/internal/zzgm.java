package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public final class zzgm implements zzgx {
    public static final zzgm zza = new zzgm();

    private zzgm() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i3, zzgd zzgdVar, zzue... zzueVarArr) {
        boolean z3 = true;
        if (zzueVarArr.length == 1) {
            Object zza2 = zzgdVar.zzc().zza(zzueVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                try {
                    try {
                        if (zza2 instanceof String) {
                            zza2 = zzgdVar.zzh().zza((String) zza2);
                        }
                        zzge zzc = zzgdVar.zzc();
                        try {
                            zzgc.zza(zza2);
                        } catch (zzce e3) {
                            if (e3.zzb() == 8 || e3.zzb() == 6) {
                                z3 = false;
                            } else if (e3.zzb() != 47) {
                                throw e3;
                            }
                        }
                        zzc.zze(i3, Boolean.valueOf(z3));
                        return;
                    } catch (zzce e4) {
                        throw e4;
                    }
                } catch (Exception e5) {
                    throw new zzce(6, 8, e5);
                }
            }
            throw new zzce(4, 5, null);
        }
        throw new zzce(4, 3, null);
    }
}
