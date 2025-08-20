package q;

import W0.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
/* renamed from: q.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0716e implements InterfaceC0717f {

    /* renamed from: b  reason: collision with root package name */
    public static final Locale[] f5587b = new Locale[0];

    /* renamed from: a  reason: collision with root package name */
    public final Locale[] f5588a;

    static {
        new Locale("en", "XA");
        new Locale("ar", "XB");
        String[] split = "en-Latn".split("-", -1);
        if (split.length > 2) {
            new Locale(split[0], split[1], split[2]);
        } else if (split.length > 1) {
            new Locale(split[0], split[1]);
        } else if (split.length == 1) {
            new Locale(split[0]);
        } else {
            throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
        }
    }

    public C0716e(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f5588a = f5587b;
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < localeArr.length; i3++) {
            Locale locale = localeArr[i3];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    locale2.getLanguage();
                    String country = locale2.getCountry();
                    if (country != null && !country.isEmpty()) {
                        locale2.getCountry();
                    }
                    hashSet.add(locale2);
                }
            } else {
                throw new NullPointerException(z.e("list[", i3, "] is null"));
            }
        }
        this.f5588a = (Locale[]) arrayList.toArray(new Locale[0]);
    }

    @Override // q.InterfaceC0717f
    public final Object a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0716e)) {
            return false;
        }
        Locale[] localeArr = ((C0716e) obj).f5588a;
        Locale[] localeArr2 = this.f5588a;
        if (localeArr2.length != localeArr.length) {
            return false;
        }
        for (int i3 = 0; i3 < localeArr2.length; i3++) {
            if (!localeArr2[i3].equals(localeArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // q.InterfaceC0717f
    public final Locale get() {
        Locale[] localeArr = this.f5588a;
        if (localeArr.length > 0) {
            return localeArr[0];
        }
        return null;
    }

    public final int hashCode() {
        int i3 = 1;
        for (Locale locale : this.f5588a) {
            i3 = (i3 * 31) + locale.hashCode();
        }
        return i3;
    }

    @Override // q.InterfaceC0717f
    public final boolean isEmpty() {
        if (this.f5588a.length == 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i3 = 0;
        while (true) {
            Locale[] localeArr = this.f5588a;
            if (i3 < localeArr.length) {
                sb.append(localeArr[i3]);
                if (i3 < localeArr.length - 1) {
                    sb.append(',');
                }
                i3++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
