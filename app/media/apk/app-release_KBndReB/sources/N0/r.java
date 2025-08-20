package N0;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzv;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import h0.C0573a;
import i.C0576b;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import y.V;
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final C0573a f1184a = new C0573a("JSONParser", new String[0]);

    /* JADX WARN: Type inference failed for: r0v0, types: [i.k, i.b] */
    public static C0576b a(JSONObject jSONObject) {
        ?? kVar = new i.k();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = b((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = a((JSONObject) obj);
            }
            kVar.put(next, obj);
        }
        return kVar;
    }

    public static ArrayList b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            Object obj = jSONArray.get(i3);
            if (obj instanceof JSONArray) {
                obj = b((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = a((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static Map c(String str) {
        byte[] decode;
        com.google.android.gms.common.internal.F.e(str);
        List<String> zza = zzv.zza('.').zza((CharSequence) str);
        int size = zza.size();
        C0573a c0573a = f1184a;
        if (size < 2) {
            c0573a.c(V.e("Invalid idToken ", str), new Object[0]);
            return new HashMap();
        }
        String str2 = zza.get(1);
        try {
            if (str2 == null) {
                decode = null;
            } else {
                decode = Base64.decode(str2, 11);
            }
            C0576b d = d(new String(decode, "UTF-8"));
            if (d == null) {
                return new HashMap();
            }
            return d;
        } catch (UnsupportedEncodingException e3) {
            c0573a.b("Unable to decode token", e3, new Object[0]);
            return new HashMap();
        }
    }

    public static C0576b d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject == JSONObject.NULL) {
                return null;
            }
            return a(jSONObject);
        } catch (Exception e3) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new zzzp(e3);
        }
    }
}
