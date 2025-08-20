package e0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractC0614a;
import n0.C0645b;
/* renamed from: e0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0541e {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4750a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0541e f4751b;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, e0.e] */
    static {
        AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
        f4750a = 12451000;
        f4751b = new Object();
    }

    public Intent a(Context context, int i3, String str) {
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        } else if (context != null && AbstractC0614a.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        } else {
            StringBuilder sb = new StringBuilder("gcore_");
            sb.append(f4750a);
            sb.append("-");
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
            }
            sb.append("-");
            if (context != null) {
                sb.append(context.getPackageName());
            }
            sb.append("-");
            if (context != null) {
                try {
                    d0.j a3 = C0645b.a(context);
                    sb.append(((Context) a3.f4627b).getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            String sb2 = sb.toString();
            Intent intent3 = new Intent("android.intent.action.VIEW");
            Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
            if (!TextUtils.isEmpty(sb2)) {
                appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
            }
            intent3.setData(appendQueryParameter.build());
            intent3.setPackage("com.android.vending");
            intent3.addFlags(524288);
            return intent3;
        }
    }

    public int b(Context context) {
        return c(context, f4750a);
    }

    public int c(Context context, int i3) {
        int a3 = AbstractC0544h.a(context, i3);
        boolean z3 = true;
        if (a3 != 18) {
            if (a3 == 1) {
                z3 = AbstractC0544h.b(context);
            } else {
                z3 = false;
            }
        }
        if (z3) {
            return 18;
        }
        return a3;
    }
}
