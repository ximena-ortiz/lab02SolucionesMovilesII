package n;

import android.content.res.Resources;
import java.util.Objects;
/* renamed from: n.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0641f {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f5445a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources.Theme f5446b;

    public C0641f(Resources resources, Resources.Theme theme) {
        this.f5445a = resources;
        this.f5446b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0641f.class != obj.getClass()) {
            return false;
        }
        C0641f c0641f = (C0641f) obj;
        if (this.f5445a.equals(c0641f.f5445a) && Objects.equals(this.f5446b, c0641f.f5446b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f5445a, this.f5446b);
    }
}
