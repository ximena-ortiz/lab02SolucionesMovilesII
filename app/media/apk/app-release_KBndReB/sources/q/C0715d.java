package q;

import android.os.Build;
import java.util.Locale;
/* renamed from: q.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0715d {

    /* renamed from: b  reason: collision with root package name */
    public static final C0715d f5585b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0717f f5586a;

    public C0715d(InterfaceC0717f interfaceC0717f) {
        this.f5586a = interfaceC0717f;
    }

    public static C0715d a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new C0715d(new C0719h(AbstractC0714c.a(localeArr)));
        }
        return new C0715d(new C0716e(localeArr));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0715d) {
            if (this.f5586a.equals(((C0715d) obj).f5586a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5586a.hashCode();
    }

    public final String toString() {
        return this.f5586a.toString();
    }
}
