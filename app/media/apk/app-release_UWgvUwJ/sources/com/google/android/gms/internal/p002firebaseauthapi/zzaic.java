package com.google.android.gms.internal.p002firebaseauthapi;

import N0.J;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaic  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaic extends AbstractC0557a implements zzaeb {
    public static final Parcelable.Creator<zzaic> CREATOR = new zzaib();
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private boolean zzi;
    private boolean zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private String zzn;
    private boolean zzo;
    private String zzp;

    public zzaic() {
        this.zzi = true;
        this.zzj = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.zza, false);
        AbstractC0822g.C(parcel, 3, this.zzb, false);
        AbstractC0822g.C(parcel, 4, this.zzc, false);
        AbstractC0822g.C(parcel, 5, this.zzd, false);
        AbstractC0822g.C(parcel, 6, this.zze, false);
        AbstractC0822g.C(parcel, 7, this.zzf, false);
        AbstractC0822g.C(parcel, 8, this.zzg, false);
        AbstractC0822g.C(parcel, 9, this.zzh, false);
        boolean z3 = this.zzi;
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.zzj;
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0822g.C(parcel, 12, this.zzk, false);
        AbstractC0822g.C(parcel, 13, this.zzl, false);
        AbstractC0822g.C(parcel, 14, this.zzm, false);
        AbstractC0822g.C(parcel, 15, this.zzn, false);
        boolean z5 = this.zzo;
        AbstractC0822g.N(parcel, 16, 4);
        parcel.writeInt(z5 ? 1 : 0);
        AbstractC0822g.C(parcel, 17, this.zzp, false);
        AbstractC0822g.L(H2, parcel);
    }

    public final zzaic zza(boolean z3) {
        this.zzj = false;
        return this;
    }

    public final zzaic zzb(boolean z3) {
        this.zzo = true;
        return this;
    }

    public final zzaic zzc(boolean z3) {
        this.zzi = true;
        return this;
    }

    public final zzaic zza(String str) {
        F.e(str);
        this.zzb = str;
        return this;
    }

    public final zzaic zzb(String str) {
        this.zzn = str;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeb
    public final String zza() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoCreate", this.zzj);
        jSONObject.put("returnSecureToken", this.zzi);
        String str = this.zzb;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        String str2 = this.zzg;
        if (str2 != null) {
            jSONObject.put("postBody", str2);
        }
        String str3 = this.zzn;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.zzp;
        if (str4 != null) {
            jSONObject.put("pendingToken", str4);
        }
        if (!TextUtils.isEmpty(this.zzl)) {
            jSONObject.put("sessionId", this.zzl);
        }
        if (!TextUtils.isEmpty(this.zzm)) {
            jSONObject.put("requestUri", this.zzm);
        } else {
            String str5 = this.zza;
            if (str5 != null) {
                jSONObject.put("requestUri", str5);
            }
        }
        jSONObject.put("returnIdpCredential", this.zzo);
        return jSONObject.toString();
    }

    public zzaic(J j3, String str) {
        F.h(j3);
        String str2 = j3.f1120a;
        F.e(str2);
        this.zzl = str2;
        F.e(str);
        this.zzm = str;
        String str3 = j3.f1122c;
        F.e(str3);
        this.zze = str3;
        this.zzi = true;
        this.zzg = "providerId=" + this.zze;
    }

    public zzaic(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.zza = "http://localhost";
        this.zzc = str;
        this.zzd = str2;
        this.zzh = str5;
        this.zzk = str6;
        this.zzn = str7;
        this.zzp = str8;
        this.zzi = true;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(this.zzd) && TextUtils.isEmpty(this.zzk)) {
            throw new IllegalArgumentException("idToken, accessToken and authCode cannot all be null");
        }
        F.e(str3);
        this.zze = str3;
        this.zzf = null;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.zzc)) {
            sb.append("id_token=");
            sb.append(this.zzc);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.zzd)) {
            sb.append("access_token=");
            sb.append(this.zzd);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.zzf)) {
            sb.append("identifier=");
            sb.append(this.zzf);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.zzh)) {
            sb.append("oauth_token_secret=");
            sb.append(this.zzh);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.zzk)) {
            sb.append("code=");
            sb.append(this.zzk);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(str9)) {
            sb.append("nonce=");
            sb.append(str9);
            sb.append("&");
        }
        sb.append("providerId=");
        sb.append(this.zze);
        this.zzg = sb.toString();
        this.zzj = true;
    }

    public zzaic(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z3, boolean z4, String str9, String str10, String str11, String str12, boolean z5, String str13) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
        this.zzi = z3;
        this.zzj = z4;
        this.zzk = str9;
        this.zzl = str10;
        this.zzm = str11;
        this.zzn = str12;
        this.zzo = z5;
        this.zzp = str13;
    }
}
