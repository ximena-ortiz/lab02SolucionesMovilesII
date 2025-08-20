package com.google.android.recaptcha.internal;

import B2.C;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
final class zzac extends h implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzae zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzae zzaeVar, String str, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzc = zzaeVar;
        this.zzd = str;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzac(this.zzc, this.zzd, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzac) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzy zzyVar;
        zzan zzanVar;
        String str;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        zzen zzenVar = this.zzb;
        try {
        } catch (Exception e3) {
            zzenVar.zzb(new zzbd(zzbb.zzb, zzba.zzaa, e3.getMessage()));
            zzae zzaeVar = this.zzc;
            this.zza = zzaeVar;
            int i3 = 2;
            this.zzb = 2;
            if (e3 instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) e3).getErrorCode();
                if (errorCode != -100) {
                    if (errorCode != -12) {
                        if (errorCode != -3) {
                            if (errorCode != -2) {
                                if (errorCode != -1) {
                                    switch (errorCode) {
                                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                                            i3 = 54;
                                            break;
                                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                                            i3 = 53;
                                            break;
                                        case -17:
                                            i3 = 52;
                                            break;
                                        case -16:
                                            i3 = 43;
                                            break;
                                        case -15:
                                            i3 = 42;
                                            break;
                                        case -14:
                                            i3 = 41;
                                            break;
                                        default:
                                            switch (errorCode) {
                                                case -9:
                                                    i3 = 36;
                                                    break;
                                                case -8:
                                                    i3 = 35;
                                                    break;
                                                case -7:
                                                    i3 = 34;
                                                    break;
                                                case -6:
                                                    i3 = 33;
                                                    break;
                                                case -5:
                                                    i3 = 32;
                                                    break;
                                            }
                                    }
                                } else {
                                    i3 = 28;
                                }
                            } else {
                                i3 = 29;
                            }
                        } else {
                            i3 = 30;
                        }
                    } else {
                        i3 = 39;
                    }
                } else {
                    i3 = 44;
                }
            } else {
                i3 = 45;
            }
            zztd zzf = zzte.zzf();
            zzf.zzq(i3);
            zzf.zzr(15);
            obj = zzf.zzk();
            if (obj != enumC0635a) {
                zzyVar = zzaeVar;
            } else {
                return enumC0635a;
            }
        }
        if (zzenVar != 0) {
            if (zzenVar != 1) {
                zzyVar = (zzy) this.zza;
                AbstractC0832d.B(obj);
                int zza = zzyVar.zza();
                zztd zztdVar = (zztd) ((zzte) obj).zzr();
                zztdVar.zzf(zzyVar.zza());
                return new zzw(zza, (zzte) zztdVar.zzk());
            }
            zzen zzenVar2 = (zzen) this.zza;
            AbstractC0832d.B(obj);
            zzenVar = zzenVar2;
        } else {
            AbstractC0832d.B(obj);
            zzen zzb = zzz.zzb(this.zzc, this.zzd);
            zzae zzaeVar2 = this.zzc;
            zzanVar = zzaeVar2.zzc;
            str = zzaeVar2.zze;
            this.zza = zzb;
            this.zzb = 1;
            obj = zzanVar.zzc(str, this);
            zzenVar = zzb;
            if (obj == enumC0635a) {
                return enumC0635a;
            }
        }
        zzenVar.zza();
        zzae zzaeVar3 = this.zzc;
        zztf zzf2 = zzti.zzf();
        zztg zzf3 = zzth.zzf();
        zzf3.zzw((String) obj);
        zzf2.zzf((zzth) zzf3.zzk());
        return zzz.zza(zzaeVar3, (zzti) zzf2.zzk());
    }
}
