package N1;

import A1.b;
import B.d;
import C1.AbstractActivityC0042e;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import j1.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final d f1200a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractActivityC0042e f1201b;

    public a(AbstractActivityC0042e abstractActivityC0042e, d dVar) {
        c cVar = new c(this, 9);
        this.f1201b = abstractActivityC0042e;
        this.f1200a = dVar;
        dVar.f60c = cVar;
    }

    public static Locale a(String str) {
        String str2;
        String[] split = str.replace('_', '-').split("-", -1);
        String str3 = split[0];
        String str4 = "";
        int i3 = 1;
        if (split.length <= 1 || split[1].length() != 4) {
            str2 = "";
        } else {
            str2 = split[1];
            i3 = 2;
        }
        if (split.length > i3 && split[i3].length() >= 2 && split[i3].length() <= 3) {
            str4 = split[i3];
        }
        return new Locale(str3, str4, str2);
    }

    public final void b(Configuration configuration) {
        LocaleList locales;
        int size;
        Locale locale;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            locales = configuration.getLocales();
            size = locales.size();
            for (int i3 = 0; i3 < size; i3++) {
                locale = locales.get(i3);
                arrayList.add(locale);
            }
        } else {
            arrayList.add(configuration.locale);
        }
        d dVar = this.f1200a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Locale locale2 = (Locale) it.next();
            locale2.getLanguage();
            locale2.getCountry();
            locale2.getVariant();
            arrayList2.add(locale2.getLanguage());
            arrayList2.add(locale2.getCountry());
            arrayList2.add(locale2.getScript());
            arrayList2.add(locale2.getVariant());
        }
        ((b) dVar.f59b).W("setLocale", arrayList2, null);
    }
}
