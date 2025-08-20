package com.google.firebase.auth.internal;

import B.d;
import D.c;
import J0.h;
import N0.B;
import N0.C;
import N0.H;
import N0.I;
import N0.J;
import N0.u;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zza;
import com.google.android.gms.internal.p002firebaseauthapi.zzadq;
import com.google.android.gms.internal.p002firebaseauthapi.zzads;
import com.google.android.gms.internal.p002firebaseauthapi.zzadv;
import com.google.android.gms.internal.p002firebaseauthapi.zzafm;
import com.google.android.gms.internal.p002firebaseauthapi.zzaic;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import f1.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import l0.AbstractC0614a;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public class GenericIdpActivity extends AbstractActivityC0859w implements zzads {

    /* renamed from: x  reason: collision with root package name */
    public static long f4377x;

    /* renamed from: y  reason: collision with root package name */
    public static final B f4378y = B.f1104c;

    /* renamed from: w  reason: collision with root package name */
    public boolean f4379w = false;

    public final Uri.Builder l(Uri.Builder builder, Intent intent, String str, String str2) {
        String str3;
        String jSONObject;
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.KEY_PROVIDER_ID");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.KEY_TENANT_ID");
        String stringExtra4 = intent.getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            str3 = TextUtils.join(",", stringArrayListExtra);
        } else {
            str3 = null;
        }
        Bundle bundleExtra = intent.getBundleExtra("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS");
        if (bundleExtra == null) {
            jSONObject = null;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                for (String str4 : bundleExtra.keySet()) {
                    String string = bundleExtra.getString(str4);
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject2.put(str4, string);
                    }
                }
            } catch (JSONException unused) {
                Log.e("GenericIdpActivity", "Unexpected JSON exception when serializing developer specified custom params");
            }
            jSONObject = jSONObject2.toString();
        }
        String uuid = UUID.randomUUID().toString();
        String zza = zzadv.zza(this, UUID.randomUUID().toString());
        String action = intent.getAction();
        String stringExtra5 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        H h3 = H.f1116a;
        Context applicationContext = getApplicationContext();
        String str5 = jSONObject;
        String str6 = str3;
        synchronized (h3) {
            F.e(str);
            F.e(uuid);
            F.e(zza);
            F.e(stringExtra4);
            SharedPreferences a3 = H.a(applicationContext, str);
            H.b(a3);
            SharedPreferences.Editor edit = a3.edit();
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".SESSION_ID", zza);
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".OPERATION", action);
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".PROVIDER_ID", stringExtra2);
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".FIREBASE_APP_NAME", stringExtra4);
            edit.putString("com.google.firebase.auth.api.gms.config.tenant.id", stringExtra3);
            edit.apply();
        }
        String b3 = I.a(getApplicationContext(), h.e(stringExtra4).f()).b();
        if (TextUtils.isEmpty(b3)) {
            Log.e("GenericIdpActivity", "Could not generate an encryption key for Generic IDP - cancelling flow.");
            m(AbstractC0822g.I("Failed to generate/retrieve public encryption key for Generic IDP flow."));
            return null;
        } else if (zza == null) {
            return null;
        } else {
            Uri.Builder appendQueryParameter = builder.appendQueryParameter("eid", "p");
            appendQueryParameter.appendQueryParameter("v", "X" + stringExtra5).appendQueryParameter("authType", "signInWithRedirect").appendQueryParameter("apiKey", stringExtra).appendQueryParameter("providerId", stringExtra2).appendQueryParameter("sessionId", zza).appendQueryParameter("eventId", uuid).appendQueryParameter("apn", str).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", b3);
            if (!TextUtils.isEmpty(str6)) {
                builder.appendQueryParameter("scopes", str6);
            }
            if (!TextUtils.isEmpty(str5)) {
                builder.appendQueryParameter("customParameters", str5);
            }
            if (!TextUtils.isEmpty(stringExtra3)) {
                builder.appendQueryParameter("tid", stringExtra3);
            }
            return builder;
        }
    }

    public final void m(Status status) {
        f4377x = 0L;
        this.f4379w = false;
        Intent intent = new Intent();
        HashMap hashMap = C.f1107a;
        Parcel obtain = Parcel.obtain();
        status.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", marshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (!c.a(this).b(intent)) {
            u.a(getApplicationContext(), status);
        } else {
            f4378y.a(this);
        }
        finish();
    }

    public final void n() {
        f4377x = 0L;
        this.f4379w = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (!c.a(this).b(intent)) {
            u.a(this, AbstractC0822g.I("WEB_CONTEXT_CANCELED"));
        } else {
            f4378y.a(this);
        }
        finish();
    }

    @Override // y.AbstractActivityC0859w, c.n, l.i, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("GenericIdpActivity", "Could not do operation - unknown action: " + action);
            n();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f4377x < 30000) {
            Log.e("GenericIdpActivity", "Could not start operation - already in progress");
            return;
        }
        f4377x = currentTimeMillis;
        if (bundle != null) {
            this.f4379w = bundle.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
        }
    }

    @Override // c.n, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // y.AbstractActivityC0859w, android.app.Activity
    public final void onResume() {
        String str;
        J j3;
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                m(C.a(intent.getStringExtra("firebaseError")));
            } else if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                String stringExtra2 = intent.getStringExtra("eventId");
                String packageName = getPackageName();
                boolean booleanExtra = intent.getBooleanExtra("encryptionEnabled", true);
                synchronized (H.f1116a) {
                    F.e(packageName);
                    F.e(stringExtra2);
                    SharedPreferences a3 = H.a(this, packageName);
                    String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".SESSION_ID";
                    String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
                    String str4 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".PROVIDER_ID";
                    String str5 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
                    str = null;
                    String string = a3.getString(str2, null);
                    String string2 = a3.getString(str3, null);
                    String string3 = a3.getString(str4, null);
                    String string4 = a3.getString("com.google.firebase.auth.api.gms.config.tenant.id", null);
                    String string5 = a3.getString(str5, null);
                    SharedPreferences.Editor edit = a3.edit();
                    edit.remove(str2);
                    edit.remove(str3);
                    edit.remove(str4);
                    edit.remove(str5);
                    edit.apply();
                    if (string != null && string2 != null && string3 != null) {
                        j3 = new J(string, string2, string3, string4, string5);
                    } else {
                        j3 = null;
                    }
                }
                if (j3 == null) {
                    n();
                }
                if (booleanExtra) {
                    stringExtra = I.a(getApplicationContext(), h.e(j3.f1123e).f()).c(stringExtra);
                }
                zzaic zzaicVar = new zzaic(j3, stringExtra);
                String str6 = j3.d;
                String str7 = j3.f1121b;
                zzaicVar.zzb(str6);
                if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(str7) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(str7) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(str7)) {
                    Log.e("GenericIdpActivity", "unsupported operation: ".concat(str7));
                    n();
                    return;
                }
                f4377x = 0L;
                this.f4379w = false;
                Intent intent2 = new Intent();
                Parcel obtain = Parcel.obtain();
                zzaicVar.writeToParcel(obtain, 0);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                intent2.putExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", marshall);
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", str7);
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!c.a(this).b(intent2)) {
                    SharedPreferences.Editor edit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                    Parcel obtain2 = Parcel.obtain();
                    zzaicVar.writeToParcel(obtain2, 0);
                    byte[] marshall2 = obtain2.marshall();
                    obtain2.recycle();
                    if (marshall2 != null) {
                        str = Base64.encodeToString(marshall2, 10);
                    }
                    edit2.putString("verifyAssertionRequest", str);
                    edit2.putString("operation", str7);
                    edit2.putString("tenantId", str6);
                    edit2.putLong("timestamp", System.currentTimeMillis());
                    edit2.commit();
                } else {
                    f4378y.a(this);
                }
                finish();
            } else {
                n();
            }
        } else if (!this.f4379w) {
            String packageName2 = getPackageName();
            try {
                String lowerCase = AbstractC0614a.a(AbstractC0614a.c(this, packageName2)).toLowerCase(Locale.US);
                h e3 = h.e(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e3);
                if (!zzafm.zza(e3)) {
                    new zzadq(packageName2, lowerCase, getIntent(), e3, this).executeOnExecutor(firebaseAuth.f4375y, new Void[0]);
                } else {
                    e3.a();
                    zza(l(Uri.parse(zzafm.zza(e3.f764c.f772a)).buildUpon(), getIntent(), packageName2, lowerCase).build(), packageName2, firebaseAuth.f4372v);
                }
            } catch (PackageManager.NameNotFoundException e4) {
                Log.e("GenericIdpActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e4));
                zzadv.zzb(this, packageName2);
            }
            this.f4379w = true;
        } else {
            n();
        }
    }

    @Override // c.n, l.i, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f4379w);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzads
    public final Uri.Builder zza(Intent intent, String str, String str2) {
        return l(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzads
    public final String zza(String str) {
        return zzafm.zzb(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzads
    public final HttpURLConnection zza(URL url) {
        try {
            return (HttpURLConnection) zza.zza().zza(url, "client-firebase-auth-api");
        } catch (IOException unused) {
            Log.e("GenericIdpActivity", "Error generating URL connection");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzads
    public final void zza(String str, Status status) {
        if (status == null) {
            n();
        } else {
            m(status);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzads
    public final void zza(Uri uri, String str, b bVar) {
        if (bVar.get() == null) {
            Task forResult = Tasks.forResult(uri);
            d dVar = new d(20, false);
            dVar.f59b = this;
            dVar.f60c = str;
            forResult.addOnCompleteListener(dVar);
            return;
        }
        throw new ClassCastException();
    }
}
