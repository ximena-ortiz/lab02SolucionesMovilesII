package T0;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public Executor f1616a;

    /* renamed from: b  reason: collision with root package name */
    public R1.d f1617b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O.class == obj.getClass()) {
            return this.f1617b.equals(((O) obj).f1617b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1617b.hashCode();
    }
}
