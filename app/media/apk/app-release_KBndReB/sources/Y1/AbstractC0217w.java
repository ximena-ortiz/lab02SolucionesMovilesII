package Y1;

import p0.AbstractC0708h;
/* renamed from: Y1.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0217w extends AbstractC0201f {
    @Override // Y1.AbstractC0201f
    public void a(String str, Throwable th) {
        f().a(str, th);
    }

    @Override // Y1.AbstractC0201f
    public void b() {
        f().b();
    }

    @Override // Y1.AbstractC0201f
    public final void c(int i3) {
        f().c(i3);
    }

    @Override // Y1.AbstractC0201f
    public final void d(com.google.protobuf.G g3) {
        f().d(g3);
    }

    @Override // Y1.AbstractC0201f
    public void e(AbstractC0218x abstractC0218x, b0 b0Var) {
        f().e(abstractC0218x, b0Var);
    }

    public abstract AbstractC0201f f();

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(f(), "delegate");
        return X2.toString();
    }
}
