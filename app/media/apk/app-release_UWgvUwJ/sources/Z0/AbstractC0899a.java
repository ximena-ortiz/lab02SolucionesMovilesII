package z0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.F;
import e0.AbstractC0544h;
import e0.C0541e;
import e0.C0542f;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import p0.C0702b;
import p0.C0706f;
/* renamed from: z0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0899a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0541e f6303a = C0541e.f4751b;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f6304b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static Method f6305c;
    public static Method d;

    public static void a(Context context) {
        Context context2;
        Context context3;
        F.i(context, "Context must not be null");
        f6303a.getClass();
        AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
        C0541e c0541e = C0541e.f4751b;
        int c3 = c0541e.c(context, 11925000);
        if (c3 != 0) {
            Intent a3 = c0541e.a(context, c3, "e");
            Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + c3);
            if (a3 == null) {
                throw new C0542f(c3);
            }
            throw new Exception("Google Play Services not available");
        }
        synchronized (f6304b) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                context2 = C0706f.b(context, C0706f.f5557c, "com.google.android.gms.providerinstaller.dynamite").f5567a;
            } catch (C0702b e3) {
                Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e3.getMessage())));
                context2 = null;
            }
            if (context2 != null) {
                b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                context3 = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                context3 = null;
            }
            if (context3 != null) {
                try {
                    if (d == null) {
                        Class<?> cls = Long.TYPE;
                        d = context3.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("reportRequestStats", Context.class, cls, cls);
                    }
                    d.invoke(null, context, Long.valueOf(elapsedRealtime), Long.valueOf(elapsedRealtime2));
                } catch (Exception e4) {
                    Log.w("ProviderInstaller", "Failed to report request stats: ".concat(String.valueOf(e4.getMessage())));
                }
            }
            if (context3 != null) {
                b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new C0542f(8);
            }
        }
    }

    public static void b(Context context, String str) {
        String message;
        try {
            if (f6305c == null) {
                f6305c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f6305c.invoke(null, context);
        } catch (Exception e3) {
            Throwable cause = e3.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                if (cause == null) {
                    message = e3.getMessage();
                } else {
                    message = cause.getMessage();
                }
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(message)));
            }
            throw new C0542f(8);
        }
    }
}
