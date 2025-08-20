package k0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.internal.N;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import n0.C0645b;
/* renamed from: k0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0597a {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f5313a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static volatile C0597a f5314b;

    public final void a(Context context, N n3) {
        try {
            context.unbindService(n3);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public final boolean b(Context context, String str, Intent intent, N n3, Executor executor) {
        boolean bindService;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((((Context) C0645b.a(context).f4627b).getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        if (Build.VERSION.SDK_INT >= 29 && executor != null) {
            bindService = context.bindService(intent, 4225, executor, n3);
        } else {
            bindService = context.bindService(intent, n3, 4225);
        }
        return bindService;
    }
}
