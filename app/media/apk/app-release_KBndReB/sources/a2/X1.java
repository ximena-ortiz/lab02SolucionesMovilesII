package a2;
/* loaded from: classes.dex */
public final class X1 extends b2 {
    @Override // a2.b2
    public final boolean r(Y1 y12) {
        synchronized (y12) {
            try {
                if (y12.f3049c == 0) {
                    y12.f3049c = -1;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.b2
    public final void s(Y1 y12) {
        synchronized (y12) {
            y12.f3049c = 0;
        }
    }
}
