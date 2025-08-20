package q;

import android.os.LocaleList;
import java.util.Locale;
/* renamed from: q.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0719h implements InterfaceC0717f {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleList f5589a;

    public C0719h(Object obj) {
        this.f5589a = AbstractC0718g.b(obj);
    }

    @Override // q.InterfaceC0717f
    public final Object a() {
        return this.f5589a;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        equals = this.f5589a.equals(((InterfaceC0717f) obj).a());
        return equals;
    }

    @Override // q.InterfaceC0717f
    public final Locale get() {
        Locale locale;
        locale = this.f5589a.get(0);
        return locale;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f5589a.hashCode();
        return hashCode;
    }

    @Override // q.InterfaceC0717f
    public final boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.f5589a.isEmpty();
        return isEmpty;
    }

    public final String toString() {
        String localeList;
        localeList = this.f5589a.toString();
        return localeList;
    }
}
