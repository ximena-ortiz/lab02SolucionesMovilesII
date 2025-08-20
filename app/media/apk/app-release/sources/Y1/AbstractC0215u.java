package Y1;

import p0.AbstractC0708h;
/* renamed from: Y1.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0215u extends S {
    @Override // Y1.S
    public Q a() {
        return d().a();
    }

    public abstract S d();

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(d(), "delegate");
        return X2.toString();
    }
}
