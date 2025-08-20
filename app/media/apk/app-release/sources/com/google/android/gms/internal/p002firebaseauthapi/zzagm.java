package com.google.android.gms.internal.p002firebaseauthapi;

import M0.J;
import java.util.ArrayList;
import java.util.List;
import l0.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzagm  reason: invalid package */
/* loaded from: classes.dex */
public class zzagm implements zzaea<zzagm> {
    private static final String zza = "zzagm";
    private zzago zzb;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaea
    /* renamed from: zzb */
    public final zzagm zza(String str) {
        zzago zzagoVar;
        int i3;
        zzagl zzaglVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("users")) {
                zzagoVar = new zzago();
            } else {
                JSONArray optJSONArray = jSONObject.optJSONArray("users");
                if (optJSONArray != null && optJSONArray.length() != 0) {
                    ArrayList arrayList = new ArrayList(optJSONArray.length());
                    boolean z3 = false;
                    int i4 = 0;
                    while (i4 < optJSONArray.length()) {
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i4);
                        if (jSONObject2 == null) {
                            zzaglVar = new zzagl();
                            i3 = i4;
                        } else {
                            i3 = i4;
                            zzaglVar = new zzagl(c.a(jSONObject2.optString("localId", null)), c.a(jSONObject2.optString("email", null)), jSONObject2.optBoolean("emailVerified", z3), c.a(jSONObject2.optString("displayName", null)), c.a(jSONObject2.optString("photoUrl", null)), zzahb.zza(jSONObject2.optJSONArray("providerUserInfo")), c.a(jSONObject2.optString("rawPassword", null)), c.a(jSONObject2.optString("phoneNumber", null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), false, null, zzagz.zza(jSONObject2.optJSONArray("mfaInfo")), J.i(jSONObject2.optJSONArray("passkeyInfo")));
                        }
                        arrayList.add(zzaglVar);
                        i4 = i3 + 1;
                        z3 = false;
                    }
                    zzagoVar = new zzago(arrayList);
                }
                zzagoVar = new zzago(new ArrayList());
            }
            this.zzb = zzagoVar;
            return this;
        } catch (NullPointerException e3) {
            e = e3;
            throw zzail.zza(e, zza, str);
        } catch (JSONException e4) {
            e = e4;
            throw zzail.zza(e, zza, str);
        }
    }

    public final List<zzagl> zza() {
        return this.zzb.zza();
    }
}
