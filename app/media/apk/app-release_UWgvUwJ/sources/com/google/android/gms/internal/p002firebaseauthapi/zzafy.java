package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0053c;
import M0.C0055e;
import android.util.Log;
import com.google.android.gms.common.internal.F;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzafy  reason: invalid package */
/* loaded from: classes.dex */
public class zzafy implements zzaeb {
    private static final String zza = "zzafy";
    private final String zzb;
    private final String zzc;
    private final C0055e zzd;
    private final String zze;
    private final String zzf;

    static {
        String[] strArr = new String[0];
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str);
            }
            sb.append("] ");
        }
        for (int i3 = 2; i3 <= 7 && !Log.isLoggable(zza, i3); i3++) {
        }
    }

    public zzafy(C0055e c0055e, String str, String str2) {
        F.h(c0055e);
        this.zzd = c0055e;
        String str3 = c0055e.f1008a;
        F.e(str3);
        this.zzb = str3;
        String str4 = c0055e.f1010c;
        F.e(str4);
        this.zzc = str4;
        this.zze = str;
        this.zzf = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeb
    public final String zza() {
        C0053c c0053c;
        String str;
        String str2 = this.zzc;
        zzan zzanVar = C0053c.d;
        F.e(str2);
        String str3 = null;
        try {
            c0053c = new C0053c(str2);
        } catch (IllegalArgumentException unused) {
            c0053c = null;
        }
        if (c0053c != null) {
            str = c0053c.f1005a;
        } else {
            str = null;
        }
        if (c0053c != null) {
            str3 = c0053c.f1007c;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.zzb);
        if (str != null) {
            jSONObject.put("oobCode", str);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.zze;
        if (str4 != null) {
            jSONObject.put("idToken", str4);
        }
        String str5 = this.zzf;
        if (str5 != null) {
            zzail.zza(jSONObject, "captchaResp", str5);
        } else {
            zzail.zza(jSONObject);
        }
        return jSONObject.toString();
    }

    public final C0055e zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzf;
    }
}
