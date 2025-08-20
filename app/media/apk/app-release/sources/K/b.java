package K;

import C1.AbstractC0046i;
import android.graphics.Rect;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f783a;

    /* renamed from: b  reason: collision with root package name */
    public final int f784b;

    /* renamed from: c  reason: collision with root package name */
    public final int f785c;
    public final int d;

    public b(Rect rect) {
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        this.f783a = i3;
        this.f784b = i4;
        this.f785c = i5;
        this.d = i6;
        if (i3 <= i5) {
            if (i4 <= i6) {
                return;
            }
            throw new IllegalArgumentException(AbstractC0046i.d("top must be less than or equal to bottom, top: ", i4, i6, ", bottom: ").toString());
        }
        throw new IllegalArgumentException(AbstractC0046i.d("Left must be less than or equal to right, left: ", i3, i5, ", right: ").toString());
    }

    public final int a() {
        return this.d - this.f784b;
    }

    public final int b() {
        return this.f785c - this.f783a;
    }

    public final Rect c() {
        return new Rect(this.f783a, this.f784b, this.f785c, this.d);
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
        if (!b.class.equals(cls)) {
            return false;
        }
        kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        if (this.f783a == bVar.f783a && this.f784b == bVar.f784b && this.f785c == bVar.f785c && this.d == bVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f783a * 31) + this.f784b) * 31) + this.f785c) * 31) + this.d;
    }

    public final String toString() {
        return b.class.getSimpleName() + " { [" + this.f783a + ',' + this.f784b + ',' + this.f785c + ',' + this.d + "] }";
    }
}
