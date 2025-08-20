package N;

import android.graphics.Rect;
import t.s;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final K.b f1093a;

    /* renamed from: b  reason: collision with root package name */
    public final s f1094b;

    public l(K.b bVar, s _windowInsetsCompat) {
        kotlin.jvm.internal.i.e(_windowInsetsCompat, "_windowInsetsCompat");
        this.f1093a = bVar;
        this.f1094b = _windowInsetsCompat;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!l.class.equals(cls)) {
            return false;
        }
        kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        l lVar = (l) obj;
        if (kotlin.jvm.internal.i.a(this.f1093a, lVar.f1093a) && kotlin.jvm.internal.i.a(this.f1094b, lVar.f1094b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1094b.hashCode() + (this.f1093a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f1093a + ", windowInsetsCompat=" + this.f1094b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(Rect rect, s insets) {
        this(new K.b(rect), insets);
        kotlin.jvm.internal.i.e(insets, "insets");
    }
}
