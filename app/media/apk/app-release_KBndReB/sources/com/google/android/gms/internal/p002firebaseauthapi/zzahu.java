package com.google.android.gms.internal.p002firebaseauthapi;

import l0.c;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzahu  reason: invalid package */
/* loaded from: classes.dex */
public class zzahu implements zzaea<zzahu> {
    private static final String zza = "zzahu";
    private String zzb;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaea
    /* renamed from: zzb */
    public final zzahu zza(String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("phoneResponseInfo");
            if (optJSONObject != null) {
                this.zzb = c.a(optJSONObject.optString("sessionInfo"));
            }
            return this;
        } catch (NullPointerException | JSONException e3) {
            throw zzail.zza(e3, zza, str);
        }
    }

    public final String zza() {
        return this.zzb;
    }
}
