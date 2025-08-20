package d0;

import W0.z;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import c0.C0376c;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.F;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    public static final ReentrantLock f4604c = new ReentrantLock();
    public static b d;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f4605a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f4606b;

    public b(Context context) {
        this.f4606b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static b a(Context context) {
        F.h(context);
        ReentrantLock reentrantLock = f4604c;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = new b(context.getApplicationContext());
            }
            b bVar = d;
            reentrantLock.unlock();
            return bVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String g(String str, String str2) {
        return z.g(str, ":", str2);
    }

    public final GoogleSignInAccount b() {
        String e3;
        String e4 = e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e4) || (e3 = e(g("googleSignInAccount", e4))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.h(e3);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final GoogleSignInOptions c() {
        String e3;
        String e4 = e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e4) || (e3 = e(g("googleSignInOptions", e4))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.h(e3);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void d(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        F.h(googleSignInAccount);
        F.h(googleSignInOptions);
        String str = googleSignInAccount.f3893k;
        f("defaultGoogleSignInAccount", str);
        String g3 = g("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f3887b;
            if (str2 != null) {
                jSONObject.put("id", str2);
            }
            String str3 = googleSignInAccount.f3888c;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.d;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
            String str5 = googleSignInAccount.f3889e;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f3895m;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f3896n;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f3890f;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f3891i;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f3892j);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = googleSignInAccount.f3894l;
            Scope[] scopeArr = (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
            Arrays.sort(scopeArr, C0376c.f3678b);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f3926b);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            f(g3, jSONObject.toString());
            String g4 = g("googleSignInOptions", str);
            String str9 = googleSignInOptions.f3909j;
            String str10 = googleSignInOptions.f3908i;
            ArrayList arrayList2 = googleSignInOptions.f3904b;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                Collections.sort(arrayList2, GoogleSignInOptions.f3902q);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Scope) it.next()).f3926b);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f3905c;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.d);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f3907f);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f3906e);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                f(g4, jSONObject2.toString());
            } catch (JSONException e3) {
                throw new RuntimeException(e3);
            }
        } catch (JSONException e4) {
            throw new RuntimeException(e4);
        }
    }

    public final String e(String str) {
        ReentrantLock reentrantLock = this.f4605a;
        reentrantLock.lock();
        try {
            return this.f4606b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void f(String str, String str2) {
        ReentrantLock reentrantLock = this.f4605a;
        reentrantLock.lock();
        try {
            this.f4606b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }
}
