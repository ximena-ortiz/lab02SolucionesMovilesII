package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0052b;
import com.google.android.gms.common.internal.F;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzagn  reason: invalid package */
/* loaded from: classes.dex */
public final class zzagn implements zzaeb {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private C0052b zze;
    private String zzf;
    private String zzg;

    public zzagn(int i3) {
        this.zza = zza(i3);
    }

    public static zzagn zza(C0052b c0052b, String str, String str2) {
        F.e(str);
        F.e(str2);
        F.h(c0052b);
        return new zzagn(7, c0052b, null, str2, str, null, null);
    }

    public final C0052b zzb() {
        return this.zze;
    }

    public final zzagn zzc(String str) {
        this.zzf = str;
        return this;
    }

    public final zzagn zzd(String str) {
        F.e(str);
        this.zzd = str;
        return this;
    }

    public final zzagn zzb(String str) {
        F.e(str);
        this.zzb = str;
        return this;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    private zzagn(int i3, C0052b c0052b, String str, String str2, String str3, String str4, String str5) {
        this.zza = zza(7);
        F.h(c0052b);
        this.zze = c0052b;
        this.zzb = null;
        this.zzc = str2;
        this.zzd = str3;
        this.zzf = null;
        this.zzg = null;
    }

    public final zzagn zza(C0052b c0052b) {
        F.h(c0052b);
        this.zze = c0052b;
        return this;
    }

    public final zzagn zza(String str) {
        this.zzg = str;
        return this;
    }

    private static String zza(int i3) {
        if (i3 != 1) {
            if (i3 != 4) {
                if (i3 != 6) {
                    if (i3 != 7) {
                        return "REQUEST_TYPE_UNSET_ENUM_VALUE";
                    }
                    return "VERIFY_AND_CHANGE_EMAIL";
                }
                return "EMAIL_SIGNIN";
            }
            return "VERIFY_EMAIL";
        }
        return "PASSWORD_RESET";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeb
    public final String zza() {
        int i3 = 1;
        JSONObject jSONObject = new JSONObject();
        String str = this.zza;
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1452371317:
                if (str.equals("PASSWORD_RESET")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1341836234:
                if (str.equals("VERIFY_EMAIL")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1099157829:
                if (str.equals("VERIFY_AND_CHANGE_EMAIL")) {
                    c3 = 2;
                    break;
                }
                break;
            case 870738373:
                if (str.equals("EMAIL_SIGNIN")) {
                    c3 = 3;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                break;
            case 1:
                i3 = 4;
                break;
            case 2:
                i3 = 7;
                break;
            case 3:
                i3 = 6;
                break;
            default:
                i3 = 0;
                break;
        }
        jSONObject.put("requestType", i3);
        String str2 = this.zzb;
        if (str2 != null) {
            jSONObject.put("email", str2);
        }
        String str3 = this.zzc;
        if (str3 != null) {
            jSONObject.put("newEmail", str3);
        }
        String str4 = this.zzd;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        C0052b c0052b = this.zze;
        if (c0052b != null) {
            jSONObject.put("androidInstallApp", c0052b.f998e);
            jSONObject.put("canHandleCodeInApp", this.zze.f1000i);
            String str5 = this.zze.f995a;
            if (str5 != null) {
                jSONObject.put("continueUrl", str5);
            }
            String str6 = this.zze.f996b;
            if (str6 != null) {
                jSONObject.put("iosBundleId", str6);
            }
            String str7 = this.zze.f997c;
            if (str7 != null) {
                jSONObject.put("iosAppStoreId", str7);
            }
            String str8 = this.zze.d;
            if (str8 != null) {
                jSONObject.put("androidPackageName", str8);
            }
            String str9 = this.zze.f999f;
            if (str9 != null) {
                jSONObject.put("androidMinimumVersion", str9);
            }
            String str10 = this.zze.f1003l;
            if (str10 != null) {
                jSONObject.put("dynamicLinkDomain", str10);
            }
            String str11 = this.zze.f1004m;
            if (str11 != null) {
                jSONObject.put("linkDomain", str11);
            }
        }
        String str12 = this.zzf;
        if (str12 != null) {
            jSONObject.put("tenantId", str12);
        }
        String str13 = this.zzg;
        if (str13 != null) {
            zzail.zza(jSONObject, "captchaResp", str13);
        } else {
            zzail.zza(jSONObject);
        }
        return jSONObject.toString();
    }
}
