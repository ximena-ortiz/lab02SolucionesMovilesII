package g1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import m.h;
/* renamed from: g1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0568a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4800a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f4801b;

    /* renamed from: c  reason: collision with root package name */
    public final S0.b f4802c;
    public boolean d;

    public C0568a(Context context, String str, S0.b bVar) {
        boolean a3;
        context = Build.VERSION.SDK_INT >= 24 ? h.createDeviceProtectedStorageContext(context) : context;
        this.f4800a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f4801b = sharedPreferences;
        this.f4802c = bVar;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            a3 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            a3 = a();
        }
        this.d = a3;
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f4800a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final synchronized void b(boolean z3) {
        if (this.d != z3) {
            this.d = z3;
            this.f4802c.a(new S0.a(new J0.b(0)));
        }
    }
}
