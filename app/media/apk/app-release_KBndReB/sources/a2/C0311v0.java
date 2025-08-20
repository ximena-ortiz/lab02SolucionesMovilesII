package a2;

import Y1.AbstractC0200e;
import java.text.MessageFormat;
import java.util.logging.Level;
/* renamed from: a2.v0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0311v0 extends AbstractC0200e {
    public Y1.E d;

    @Override // Y1.AbstractC0200e
    public final void l(int i3, String str) {
        Y1.E e3 = this.d;
        Level t2 = C0287n.t(i3);
        if (C0293p.f3237c.isLoggable(t2)) {
            C0293p.a(e3, t2, str);
        }
    }

    @Override // Y1.AbstractC0200e
    public final void m(int i3, String str, Object... objArr) {
        Y1.E e3 = this.d;
        Level t2 = C0287n.t(i3);
        if (C0293p.f3237c.isLoggable(t2)) {
            C0293p.a(e3, t2, MessageFormat.format(str, objArr));
        }
    }
}
