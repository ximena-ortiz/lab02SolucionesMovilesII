package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l0.c;
import org.json.JSONArray;
import org.json.JSONObject;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzahb  reason: invalid package */
/* loaded from: classes.dex */
public final class zzahb {
    private List<zzahc> zza;

    public zzahb() {
        this.zza = new ArrayList();
    }

    public static zzahb zza(JSONArray jSONArray) {
        zzahc zzahcVar;
        if (jSONArray != null && jSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if (jSONObject == null) {
                    zzahcVar = new zzahc();
                } else {
                    zzahcVar = new zzahc(c.a(jSONObject.optString("federatedId", null)), c.a(jSONObject.optString("displayName", null)), c.a(jSONObject.optString("photoUrl", null)), c.a(jSONObject.optString("providerId", null)), null, c.a(jSONObject.optString("phoneNumber", null)), c.a(jSONObject.optString("email", null)));
                }
                arrayList.add(zzahcVar);
            }
            return new zzahb(arrayList);
        }
        return new zzahb(new ArrayList());
    }

    private zzahb(List<zzahc> list) {
        if (!list.isEmpty()) {
            this.zza = Collections.unmodifiableList(list);
        } else {
            this.zza = Collections.emptyList();
        }
    }

    public final List<zzahc> zza() {
        return this.zza;
    }
}
