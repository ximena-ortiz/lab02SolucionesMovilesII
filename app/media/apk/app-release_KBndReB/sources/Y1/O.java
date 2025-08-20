package Y1;

import java.util.Map;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public abstract class O {
    public abstract String a();

    public abstract int b();

    public abstract boolean c();

    public abstract N d(AbstractC0200e abstractC0200e);

    public abstract f0 e(Map map);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(a(), "policy");
        X2.d("priority", String.valueOf(b()));
        X2.c("available", c());
        return X2.toString();
    }
}
