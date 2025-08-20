package q;

import android.content.res.Configuration;
import android.os.LocaleList;
/* renamed from: q.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0712a {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, C0715d c0715d) {
        configuration.setLocales((LocaleList) c0715d.f5586a.a());
    }
}
