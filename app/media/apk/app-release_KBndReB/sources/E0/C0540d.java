package e0;

import W0.z;
import W1.C0173z;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import com.example.ubicacion_amigos.R;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.InterfaceC0426m;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.x;
import com.google.android.gms.common.internal.y;
import l0.AbstractC0614a;
import y.AbstractActivityC0859w;
import y.C0838a;
import y.J;
import y.V;
/* renamed from: e0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0540d extends C0541e {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f4749c = new Object();
    public static final C0540d d = new Object();

    public static AlertDialog e(Activity activity, int i3, y yVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i3 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843529, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(x.c(activity, i3));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String b3 = x.b(activity, i3);
        if (b3 != null) {
            builder.setPositiveButton(b3, yVar);
        }
        String d3 = x.d(activity, i3);
        if (d3 != null) {
            builder.setTitle(d3);
        }
        Log.w("GoogleApiAvailability", V.d(i3, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [e0.b, android.app.DialogFragment] */
    public static void f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC0859w) {
                J j3 = ((AbstractActivityC0859w) activity).j();
                C0546j c0546j = new C0546j();
                F.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                c0546j.f4760g0 = alertDialog;
                if (onCancelListener != null) {
                    c0546j.f4761h0 = onCancelListener;
                }
                c0546j.f6120d0 = false;
                c0546j.f6121e0 = true;
                j3.getClass();
                C0838a c0838a = new C0838a(j3);
                c0838a.f6070o = true;
                c0838a.e(0, c0546j, str);
                c0838a.d(false);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        F.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.f4743a = alertDialog;
        if (onCancelListener != null) {
            dialogFragment.f4744b = onCancelListener;
        }
        dialogFragment.show(fragmentManager, str);
    }

    @Override // e0.C0541e
    public final int b(Context context) {
        return c(context, C0541e.f4750a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i3, GoogleApiActivity googleApiActivity2) {
        AlertDialog e3 = e(googleApiActivity, i3, new y(super.a(googleApiActivity, i3, "d"), googleApiActivity, 0), googleApiActivity2);
        if (e3 == null) {
            return;
        }
        f(googleApiActivity, e3, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void g(Context context, int i3, PendingIntent pendingIntent) {
        String d3;
        String e3;
        int i4;
        NotificationChannel notificationChannel;
        CharSequence name;
        Log.w("GoogleApiAvailability", z.e("GMS core API Availability. ConnectionResult=", i3, ", tag=null"), new IllegalArgumentException());
        if (i3 == 18) {
            new k(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i3 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i3 == 6) {
                d3 = x.f(context, "common_google_play_services_resolution_required_title");
            } else {
                d3 = x.d(context, i3);
            }
            if (d3 == null) {
                d3 = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            if (i3 != 6 && i3 != 19) {
                e3 = x.c(context, i3);
            } else {
                e3 = x.e(context, "common_google_play_services_resolution_required_text", x.a(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            F.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            l.m mVar = new l.m(context, null);
            mVar.f5380l = true;
            mVar.f5387s.flags |= 16;
            mVar.f5373e = l.m.b(d3);
            C0173z c0173z = new C0173z(21, false);
            c0173z.f2208c = l.m.b(e3);
            mVar.c(c0173z);
            PackageManager packageManager = context.getPackageManager();
            if (AbstractC0614a.f5398b == null) {
                AbstractC0614a.f5398b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            }
            if (AbstractC0614a.f5398b.booleanValue()) {
                mVar.f5387s.icon = context.getApplicationInfo().icon;
                mVar.f5376h = 2;
                if (AbstractC0614a.d(context)) {
                    mVar.f5371b.add(new l.l(resources.getString(R.string.common_open_on_phone), pendingIntent));
                } else {
                    mVar.f5375g = pendingIntent;
                }
            } else {
                mVar.f5387s.icon = 17301642;
                mVar.f5387s.tickerText = l.m.b(resources.getString(R.string.common_google_play_services_notification_ticker));
                mVar.f5387s.when = System.currentTimeMillis();
                mVar.f5375g = pendingIntent;
                mVar.f5374f = l.m.b(e3);
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 26) {
                if (i5 >= 26) {
                    synchronized (f4749c) {
                    }
                    notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                    String string = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
                    if (notificationChannel == null) {
                        notificationManager.createNotificationChannel(A1.a.B(string));
                    } else {
                        name = notificationChannel.getName();
                        if (!string.contentEquals(name)) {
                            notificationChannel.setName(string);
                            notificationManager.createNotificationChannel(notificationChannel);
                        }
                    }
                    mVar.f5385q = "com.google.android.gms.availability";
                } else {
                    throw new IllegalStateException();
                }
            }
            Notification a3 = mVar.a();
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                i4 = 39789;
            } else {
                AbstractC0544h.f4753a.set(false);
                i4 = 10436;
            }
            notificationManager.notify(i4, a3);
        }
    }

    public final void h(Activity activity, InterfaceC0426m interfaceC0426m, int i3, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e3 = e(activity, i3, new y(super.a(activity, i3, "d"), interfaceC0426m, 1), onCancelListener);
        if (e3 == null) {
            return;
        }
        f(activity, e3, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
