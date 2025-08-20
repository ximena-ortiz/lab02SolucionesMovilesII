package a2;

import Y1.AbstractC0200e;
import Y1.EnumC0220z;
import java.text.MessageFormat;
import java.util.logging.Level;
import x0.AbstractC0832d;
/* renamed from: a2.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287n extends AbstractC0200e {
    public final C0293p d;

    /* renamed from: e  reason: collision with root package name */
    public final h2 f3226e;

    public C0287n(C0293p c0293p, h2 h2Var) {
        this.d = c0293p;
        AbstractC0832d.h(h2Var, "time");
        this.f3226e = h2Var;
    }

    public static Level t(int i3) {
        int g3 = y.V.g(i3);
        if (g3 != 1) {
            if (g3 != 2 && g3 != 3) {
                return Level.FINEST;
            }
            return Level.FINE;
        }
        return Level.FINER;
    }

    @Override // Y1.AbstractC0200e
    public final void l(int i3, String str) {
        EnumC0220z enumC0220z;
        C0293p c0293p = this.d;
        Y1.E e3 = c0293p.f3239b;
        Level t2 = t(i3);
        if (C0293p.f3237c.isLoggable(t2)) {
            C0293p.a(e3, t2, str);
        }
        if (s(i3) && i3 != 1) {
            int g3 = y.V.g(i3);
            if (g3 != 2) {
                if (g3 != 3) {
                    enumC0220z = EnumC0220z.f2580a;
                } else {
                    enumC0220z = EnumC0220z.f2582c;
                }
            } else {
                enumC0220z = EnumC0220z.f2581b;
            }
            EnumC0220z enumC0220z2 = enumC0220z;
            long c3 = this.f3226e.c();
            AbstractC0832d.h(str, "description");
            new Y1.A(str, enumC0220z2, c3, null);
            synchronized (c0293p.f3238a) {
            }
        }
    }

    @Override // Y1.AbstractC0200e
    public final void m(int i3, String str, Object... objArr) {
        String format;
        Level t2 = t(i3);
        if (!s(i3) && !C0293p.f3237c.isLoggable(t2)) {
            format = null;
        } else {
            format = MessageFormat.format(str, objArr);
        }
        l(i3, format);
    }

    public final boolean s(int i3) {
        if (i3 != 1) {
            synchronized (this.d.f3238a) {
            }
        }
        return false;
    }
}
