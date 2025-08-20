package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import l0.c;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzagw  reason: invalid package */
/* loaded from: classes.dex */
public class zzagw extends AbstractC0557a implements zzaea<zzagw> {
    public static final Parcelable.Creator<zzagw> CREATOR = new zzagv();
    private static final String zza = "zzagw";
    private String zzb;
    private String zzc;
    private Long zzd;
    private String zze;
    private Long zzf;

    public zzagw() {
        this.zzf = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaea
    /* renamed from: zzd */
    public final zzagw zza(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.zzb = c.a(jSONObject.optString("refresh_token"));
            this.zzc = c.a(jSONObject.optString("access_token"));
            this.zzd = Long.valueOf(jSONObject.optLong("expires_in", 0L));
            this.zze = c.a(jSONObject.optString("token_type"));
            this.zzf = Long.valueOf(System.currentTimeMillis());
            return this;
        } catch (NullPointerException | JSONException e3) {
            throw zzail.zza(e3, zza, str);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.zzb, false);
        AbstractC0822g.C(parcel, 3, this.zzc, false);
        AbstractC0822g.A(parcel, 4, Long.valueOf(zza()));
        AbstractC0822g.C(parcel, 5, this.zze, false);
        Long l3 = this.zzf;
        l3.getClass();
        AbstractC0822g.A(parcel, 6, l3);
        AbstractC0822g.L(H2, parcel);
    }

    public final long zza() {
        Long l3 = this.zzd;
        if (l3 == null) {
            return 0L;
        }
        return l3.longValue();
    }

    public final long zzb() {
        return this.zzf.longValue();
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh_token", this.zzb);
            jSONObject.put("access_token", this.zzc);
            jSONObject.put("expires_in", this.zzd);
            jSONObject.put("token_type", this.zze);
            jSONObject.put("issued_at", this.zzf);
            return jSONObject.toString();
        } catch (JSONException e3) {
            Log.d(zza, "Failed to convert GetTokenResponse to JSON");
            throw new zzzp(e3);
        }
    }

    public final boolean zzg() {
        if (System.currentTimeMillis() + 300000 < (this.zzd.longValue() * 1000) + this.zzf.longValue()) {
            return true;
        }
        return false;
    }

    public static zzagw zzb(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            zzagw zzagwVar = new zzagw();
            zzagwVar.zzb = jSONObject.optString("refresh_token", null);
            zzagwVar.zzc = jSONObject.optString("access_token", null);
            zzagwVar.zzd = Long.valueOf(jSONObject.optLong("expires_in"));
            zzagwVar.zze = jSONObject.optString("token_type", null);
            zzagwVar.zzf = Long.valueOf(jSONObject.optLong("issued_at"));
            return zzagwVar;
        } catch (JSONException e3) {
            Log.d(zza, "Failed to read GetTokenResponse from JSONObject");
            throw new zzzp(e3);
        }
    }

    public final void zzc(String str) {
        F.e(str);
        this.zzb = str;
    }

    public zzagw(String str, String str2, Long l3, String str3, Long l4) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = l3;
        this.zze = str3;
        this.zzf = l4;
    }

    public final String zzd() {
        return this.zzb;
    }

    public zzagw(String str, String str2, Long l3, String str3) {
        this(str, str2, l3, str3, Long.valueOf(System.currentTimeMillis()));
    }
}
