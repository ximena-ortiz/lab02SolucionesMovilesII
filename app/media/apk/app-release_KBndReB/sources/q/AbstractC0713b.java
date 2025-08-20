package q;

import java.util.Locale;
/* renamed from: q.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0713b {

    /* renamed from: a  reason: collision with root package name */
    public static final Locale[] f5584a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }

    public static boolean b(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        }
        Locale[] localeArr = f5584a;
        int length = localeArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                if (localeArr[i3].equals(locale)) {
                    break;
                }
                i3++;
            } else {
                for (Locale locale3 : localeArr) {
                    if (!locale3.equals(locale2)) {
                    }
                }
                String a3 = r.c.a(locale);
                if (a3.isEmpty()) {
                    String country = locale.getCountry();
                    if (country.isEmpty() || country.equals(locale2.getCountry())) {
                        return true;
                    }
                    return false;
                }
                return a3.equals(r.c.a(locale2));
            }
        }
        return false;
    }
}
