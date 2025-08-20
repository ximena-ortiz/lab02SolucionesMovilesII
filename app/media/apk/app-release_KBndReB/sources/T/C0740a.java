package t;

import android.view.DisplayCutout;
import java.util.Objects;
/* renamed from: t.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0740a {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f5662a;

    public C0740a(DisplayCutout displayCutout) {
        this.f5662a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0740a.class == obj.getClass()) {
            return Objects.equals(this.f5662a, ((C0740a) obj).f5662a);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f5662a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f5662a + "}";
    }
}
