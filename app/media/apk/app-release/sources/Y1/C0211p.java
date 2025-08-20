package Y1;

import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: Y1.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0211p {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f2543a = Logger.getLogger(C0211p.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final C0211p f2544b = new Object();

    public static C0211p b() {
        ((t0) AbstractC0209n.f2538a).getClass();
        C0211p c0211p = (C0211p) t0.f2572b.get();
        C0211p c0211p2 = f2544b;
        if (c0211p == null) {
            c0211p = c0211p2;
        }
        if (c0211p == null) {
            return c0211p2;
        }
        return c0211p;
    }

    public final C0211p a() {
        ((t0) AbstractC0209n.f2538a).getClass();
        ThreadLocal threadLocal = t0.f2572b;
        C0211p c0211p = (C0211p) threadLocal.get();
        C0211p c0211p2 = f2544b;
        if (c0211p == null) {
            c0211p = c0211p2;
        }
        threadLocal.set(this);
        if (c0211p == null) {
            return c0211p2;
        }
        return c0211p;
    }

    public final void c(C0211p c0211p) {
        if (c0211p != null) {
            ((t0) AbstractC0209n.f2538a).getClass();
            ThreadLocal threadLocal = t0.f2572b;
            C0211p c0211p2 = (C0211p) threadLocal.get();
            C0211p c0211p3 = f2544b;
            if (c0211p2 == null) {
                c0211p2 = c0211p3;
            }
            if (c0211p2 != this) {
                t0.f2571a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
            }
            if (c0211p != c0211p3) {
                threadLocal.set(c0211p);
                return;
            } else {
                threadLocal.set(null);
                return;
            }
        }
        throw new NullPointerException("toAttach");
    }
}
