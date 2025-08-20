package t;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final r f5689a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i3 = q.f5686l;
        } else {
            int i4 = r.f5687b;
        }
    }

    public s(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f5689a = new q(this, windowInsets);
        } else if (i3 >= 29) {
            this.f5689a = new p(this, windowInsets);
        } else if (i3 >= 28) {
            this.f5689a = new o(this, windowInsets);
        } else {
            this.f5689a = new n(this, windowInsets);
        }
    }

    public static s a(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        s sVar = new s(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i3 = h.f5672a;
            s a3 = f.a(view);
            r rVar = sVar.f5689a;
            rVar.k(a3);
            rVar.d(view.getRootView());
        }
        return sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        return Objects.equals(this.f5689a, ((s) obj).f5689a);
    }

    public final int hashCode() {
        r rVar = this.f5689a;
        if (rVar == null) {
            return 0;
        }
        return rVar.hashCode();
    }

    public s() {
        this.f5689a = new r(this);
    }
}
