package com.google.android.recaptcha.internal;

import A2.i;
import B2.E;
import j2.c;
import j2.g;
import l2.InterfaceC0625d;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzff {
    private final c zza;
    private final c zzb;
    private final c zzc;

    public zzff() {
        int i3 = zzav.zza;
        this.zza = AbstractC0822g.o(zzfc.zza);
        this.zzb = AbstractC0822g.o(zzfd.zza);
        this.zzc = AbstractC0822g.o(zzfe.zza);
    }

    public static final /* synthetic */ zzfk zzb(zzff zzffVar) {
        return (zzfk) ((g) zzffVar.zza).a();
    }

    public static /* synthetic */ Object zze(zzff zzffVar, zzsc zzscVar, zzek zzekVar, InterfaceC0625d interfaceC0625d) {
        try {
            String zzl = zzscVar.zzl();
            String zzM = zzscVar.zzM();
            zzaq zzf = zzffVar.zzf();
            String str = null;
            if (zzf != null && zzf.zzd(zzM)) {
                zzen zzf2 = zzekVar.zzf(25);
                try {
                    String zza = zzffVar.zzf().zza(zzM);
                    if (zza != null) {
                        zzf2.zza();
                        str = zza;
                    }
                } catch (Exception e3) {
                    zzf2.zzb(new zzbd(zzbb.zzk, zzba.zzR, e3.getMessage()));
                }
                zzf2.zzb(new zzbd(zzbb.zzk, zzba.zzS, null));
            }
            if (str == null) {
                zzaq zzf3 = zzffVar.zzf();
                if (zzf3 != null) {
                    zzf3.zzb();
                }
                zzen zzf4 = zzekVar.zzf(23);
                try {
                    str = zzffVar.zzg().zzb(zzl);
                    zzf4.zza();
                    zzen zzf5 = zzekVar.zzf(24);
                    try {
                        zzaq zzf6 = zzffVar.zzf();
                        if (zzf6 != null) {
                            zzf6.zzc(zzM, str);
                        }
                        zzf5.zza();
                    } catch (Exception e4) {
                        zzf5.zzb(new zzbd(zzbb.zzk, zzba.zzT, e4.getMessage()));
                    }
                } catch (zzbd e5) {
                    zzf4.zzb(e5);
                    throw e5;
                }
            }
            return i.R(zzscVar.zzk(), "JAVASCRIPT_TAG", str);
        } catch (Exception e6) {
            if (e6 instanceof zzbd) {
                throw e6;
            }
            throw new zzbd(zzbb.zzb, zzba.zzL, e6.getMessage());
        }
    }

    private final zzaq zzf() {
        return (zzaq) ((g) this.zzb).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzey zzg() {
        return (zzey) ((g) this.zzc).a();
    }

    public final Object zzc(String str, zzto zztoVar, InterfaceC0625d interfaceC0625d) {
        return E.e(new zzfb(this, str, zztoVar, null), interfaceC0625d);
    }

    public final Object zzd(zzsc zzscVar, zzek zzekVar, InterfaceC0625d interfaceC0625d) {
        return zze(this, zzscVar, zzekVar, interfaceC0625d);
    }
}
