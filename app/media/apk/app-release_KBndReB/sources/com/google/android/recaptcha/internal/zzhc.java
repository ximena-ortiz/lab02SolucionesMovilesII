package com.google.android.recaptcha.internal;

import java.util.Arrays;
import k2.AbstractC0603f;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class zzhc implements zzgx {
    public static final zzhc zza = new zzhc();

    private zzhc() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i3, zzgd zzgdVar, zzue... zzueVarArr) {
        Class<?> cls;
        int length = zzueVarArr.length;
        if (length >= 2) {
            Class<?> zza2 = zzgdVar.zzc().zza(zzueVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                if (zza2 instanceof Class) {
                    cls = zza2;
                } else {
                    cls = zza2.getClass();
                }
                Object zza3 = zzgdVar.zzc().zza(zzueVarArr[1]);
                if (true != (zza3 instanceof String)) {
                    zza3 = null;
                }
                String str = (String) zza3;
                if (str != null) {
                    String zza4 = zzgdVar.zzh().zza(str);
                    if (!i.a(zza4, "forName")) {
                        Class[] zzf = zzgdVar.zzc().zzf(AbstractC0603f.S(zzueVarArr).subList(2, length));
                        try {
                            zzgdVar.zzc().zze(i3, cls.getMethod(zza4, (Class[]) Arrays.copyOf(zzf, zzf.length)));
                            return;
                        } catch (Exception e3) {
                            throw new zzce(6, 13, e3);
                        }
                    }
                    throw new zzce(6, 48, null);
                }
                throw new zzce(4, 5, null);
            }
            throw new zzce(4, 5, null);
        }
        throw new zzce(4, 3, null);
    }
}
