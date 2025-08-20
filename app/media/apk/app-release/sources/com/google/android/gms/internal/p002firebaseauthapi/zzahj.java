package com.google.android.gms.internal.p002firebaseauthapi;

import l0.c;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzahj  reason: invalid package */
/* loaded from: classes.dex */
public class zzahj implements zzaea<zzahj> {
    private static final String zza = "zzahj";
    private String zzb;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaea
    /* renamed from: zzb */
    public final zzahj zza(String str) {
        try {
            this.zzb = c.a(new JSONObject(str).optString("sessionInfo", null));
            return this;
        } catch (NullPointerException | JSONException e3) {
            throw zzail.zza(e3, zza, str);
        }
    }

    public final String zza() {
        return this.zzb;
    }
}
