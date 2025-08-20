package com.google.firebase.auth.internal;

import B.d;
import D.c;
import J0.h;
import N0.B;
import N0.C;
import N0.H;
import N0.I;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zza;
import com.google.android.gms.internal.p002firebaseauthapi.zzadq;
import com.google.android.gms.internal.p002firebaseauthapi.zzads;
import com.google.android.gms.internal.p002firebaseauthapi.zzadv;
import com.google.android.gms.internal.p002firebaseauthapi.zzaee;
import com.google.android.gms.internal.p002firebaseauthapi.zzafm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import f1.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import l0.AbstractC0614a;
import w0.AbstractC0822g;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public class RecaptchaActivity extends AbstractActivityC0859w implements zzads {

    /* renamed from: x  reason: collision with root package name */
    public static long f4380x;

    /* renamed from: y  reason: collision with root package name */
    public static final B f4381y = B.f1104c;

    /* renamed from: w  reason: collision with root package name */
    public boolean f4382w = false;

    public final Uri.Builder l(Uri.Builder builder, Intent intent, String str, String str2) {
        String zza;
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String uuid = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        h e3 = h.e(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e3);
        H h3 = H.f1116a;
        Context applicationContext = getApplicationContext();
        synchronized (h3) {
            F.e(str);
            F.e(uuid);
            SharedPreferences a3 = H.a(applicationContext, str);
            H.b(a3);
            SharedPreferences.Editor edit = a3.edit();
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            edit.putString("com.google.firebase.auth.internal.EVENT_ID." + uuid + ".FIREBASE_APP_NAME", stringExtra3);
            edit.apply();
        }
        String b3 = I.a(getApplicationContext(), e3.f()).b();
        if (TextUtils.isEmpty(b3)) {
            Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
            m(AbstractC0822g.I("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        if (!TextUtils.isEmpty(firebaseAuth.a())) {
            zza = firebaseAuth.a();
        } else {
            zza = zzaee.zza();
        }
        Uri.Builder appendQueryParameter = builder.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter("hl", zza).appendQueryParameter("eventId", uuid);
        appendQueryParameter.appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", "p").appendQueryParameter("appName", stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", b3);
        return builder;
    }

    public final void m(Status status) {
        f4380x = 0L;
        this.f4382w = false;
        Intent intent = new Intent();
        HashMap hashMap = C.f1107a;
        Parcel obtain = Parcel.obtain();
        status.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", marshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        c.a(this).b(intent);
        f4381y.a(this);
        finish();
    }

    public final void n() {
        f4380x = 0L;
        this.f4382w = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        c.a(this).b(intent);
        f4381y.a(this);
        finish();
    }

    @Override // y.AbstractActivityC0859w, c.n, l.i, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + action);
            n();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f4380x < 30000) {
            Log.e("RecaptchaActivity", "Could not start operation - already in progress");
            return;
        }
        f4380x = currentTimeMillis;
        if (bundle != null) {
            this.f4382w = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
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
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                m(C.a(intent.getStringExtra("firebaseError")));
            } else if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                H h3 = H.f1116a;
                Context applicationContext = getApplicationContext();
                String packageName = getPackageName();
                String stringExtra2 = intent.getStringExtra("eventId");
                synchronized (h3) {
                    F.e(packageName);
                    F.e(stringExtra2);
                    SharedPreferences a3 = H.a(applicationContext, packageName);
                    String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
                    str = null;
                    String string = a3.getString(str2, null);
                    String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
                    String string2 = a3.getString(str3, null);
                    SharedPreferences.Editor edit = a3.edit();
                    edit.remove(str2);
                    edit.remove(str3);
                    edit.apply();
                    if (!TextUtils.isEmpty(string)) {
                        str = string2;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
                    m(AbstractC0822g.I("Failed to find registration for this reCAPTCHA event"));
                }
                if (intent.getBooleanExtra("encryptionEnabled", true)) {
                    stringExtra = I.a(getApplicationContext(), h.e(str).f()).c(stringExtra);
                }
                String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
                f4380x = 0L;
                this.f4382w = false;
                Intent intent2 = new Intent();
                intent2.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!c.a(this).b(intent2)) {
                    SharedPreferences.Editor edit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
                    edit2.putString("recaptchaToken", queryParameter);
                    edit2.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                    edit2.putLong("timestamp", System.currentTimeMillis());
                    edit2.commit();
                } else {
                    f4381y.a(this);
                }
                finish();
            } else {
                n();
            }
        } else if (!this.f4382w) {
            Intent intent3 = getIntent();
            String packageName2 = getPackageName();
            try {
                String lowerCase = AbstractC0614a.a(AbstractC0614a.c(this, packageName2)).toLowerCase(Locale.US);
                h e3 = h.e(intent3.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(e3);
                if (!zzafm.zza(e3)) {
                    new zzadq(packageName2, lowerCase, intent3, e3, this).executeOnExecutor(firebaseAuth.f4375y, new Void[0]);
                } else {
                    e3.a();
                    zza(l(Uri.parse(zzafm.zza(e3.f764c.f772a)).buildUpon(), getIntent(), packageName2, lowerCase).build(), packageName2, firebaseAuth.f4372v);
                }
            } catch (PackageManager.NameNotFoundException e4) {
                Log.e("RecaptchaActivity", "Could not get package signature: " + packageName2 + " " + String.valueOf(e4));
                zzadv.zzb(this, packageName2);
            }
            this.f4382w = true;
        } else {
            n();
        }
    }

    @Override // c.n, l.i, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f4382w);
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
            zzads.zza.c("Error generating connection", new Object[0]);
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
            d dVar = new d(21, false);
            dVar.f59b = this;
            dVar.f60c = str;
            forResult.addOnCompleteListener(dVar);
            return;
        }
        throw new ClassCastException();
    }
}
