package B2;

import l2.AbstractC0622a;
import l2.C0626e;
import l2.C0631j;
import l2.InterfaceC0627f;
import l2.InterfaceC0628g;
import l2.InterfaceC0629h;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public abstract class A extends AbstractC0622a implements InterfaceC0627f {

    /* renamed from: b  reason: collision with root package name */
    public static final C0034z f75b = new C0034z(C0626e.f5425a, C0033y.f182a);

    public A() {
        super(C0626e.f5425a);
    }

    public abstract void e(InterfaceC0630i interfaceC0630i, Runnable runnable);

    public boolean f() {
        return !(this instanceof E0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.internal.j, u2.l] */
    @Override // l2.AbstractC0622a, l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        if (key instanceof C0034z) {
            C0034z c0034z = (C0034z) key;
            InterfaceC0629h interfaceC0629h = this.f5419a;
            if (interfaceC0629h != c0034z && c0034z.f184b != interfaceC0629h) {
                return null;
            }
            InterfaceC0628g interfaceC0628g = (InterfaceC0628g) c0034z.f183a.invoke(this);
            if (!(interfaceC0628g instanceof InterfaceC0628g)) {
                return null;
            }
            return interfaceC0628g;
        } else if (C0626e.f5425a != key) {
            return null;
        } else {
            return this;
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.internal.j, u2.l] */
    @Override // l2.AbstractC0622a, l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        boolean z3 = key instanceof C0034z;
        C0631j c0631j = C0631j.f5426a;
        if (z3) {
            C0034z c0034z = (C0034z) key;
            InterfaceC0629h interfaceC0629h = this.f5419a;
            if ((interfaceC0629h == c0034z || c0034z.f184b == interfaceC0629h) && ((InterfaceC0628g) c0034z.f183a.invoke(this)) != null) {
                return c0631j;
            }
        } else if (C0626e.f5425a == key) {
            return c0631j;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + E.i(this);
    }
}
