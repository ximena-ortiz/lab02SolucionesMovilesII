package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.example.ubicacion_amigos.R;
import e0.AbstractC0544h;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractC0614a;
import n0.C0645b;
import n1.A0;
import n1.H0;
import q.AbstractC0712a;
import q.C0715d;
import q.C0719h;
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public static final i.k f4163a = new i.k();

    /* renamed from: b  reason: collision with root package name */
    public static Locale f4164b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = (Context) C0645b.a(context).f4627b;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i3) {
        Resources resources = context.getResources();
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return resources.getString(17039370);
                }
                return resources.getString(R.string.common_google_play_services_enable_button);
            }
            return resources.getString(R.string.common_google_play_services_update_button);
        }
        return resources.getString(R.string.common_google_play_services_install_button);
    }

    public static String c(Context context, int i3) {
        Resources resources = context.getResources();
        String a3 = a(context);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        if (i3 != 7) {
                            if (i3 != 9) {
                                if (i3 != 20) {
                                    switch (i3) {
                                        case 16:
                                            return e(context, "common_google_play_services_api_unavailable_text", a3);
                                        case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                            return e(context, "common_google_play_services_sign_in_failed_text", a3);
                                        case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                            return resources.getString(R.string.common_google_play_services_updating_text, a3);
                                        default:
                                            return resources.getString(R.string.common_google_play_services_unknown_issue, a3);
                                    }
                                }
                                return e(context, "common_google_play_services_restricted_profile_text", a3);
                            }
                            return resources.getString(R.string.common_google_play_services_unsupported_text, a3);
                        }
                        return e(context, "common_google_play_services_network_error_text", a3);
                    }
                    return e(context, "common_google_play_services_invalid_account_text", a3);
                }
                return resources.getString(R.string.common_google_play_services_enable_text, a3);
            } else if (AbstractC0614a.d(context)) {
                return resources.getString(R.string.common_google_play_services_wear_update_text);
            } else {
                return resources.getString(R.string.common_google_play_services_update_text, a3);
            }
        }
        return resources.getString(R.string.common_google_play_services_install_text, a3);
    }

    public static String d(Context context, int i3) {
        Resources resources = context.getResources();
        switch (i3) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return f(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return f(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i3);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return f(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return f(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String f3 = f(context, str);
        if (f3 == null) {
            f3 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, f3, str2);
    }

    public static String f(Context context, String str) {
        C0715d a3;
        Resources resources;
        i.k kVar = f4163a;
        synchronized (kVar) {
            try {
                Configuration configuration = context.getResources().getConfiguration();
                if (Build.VERSION.SDK_INT >= 24) {
                    a3 = new C0715d(new C0719h(AbstractC0712a.a(configuration)));
                } else {
                    a3 = C0715d.a(configuration.locale);
                }
                Locale locale = a3.f5586a.get();
                if (!locale.equals(f4164b)) {
                    kVar.clear();
                    f4164b = locale;
                }
                String str2 = (String) kVar.getOrDefault(str, null);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources == null) {
                    return null;
                }
                int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    return null;
                }
                String string = resources.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    return null;
                }
                f4163a.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
