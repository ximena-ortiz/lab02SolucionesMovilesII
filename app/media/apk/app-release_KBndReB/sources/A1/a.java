package A1;

import android.app.NotificationChannel;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ NotificationChannel B(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ NotificationChannel d(String str) {
        return new NotificationChannel("flutter_location_channel_01", str, 0);
    }

    public static /* synthetic */ Locale.LanguageRange p(String str) {
        return new Locale.LanguageRange(str);
    }

    public static /* synthetic */ void r() {
    }
}
