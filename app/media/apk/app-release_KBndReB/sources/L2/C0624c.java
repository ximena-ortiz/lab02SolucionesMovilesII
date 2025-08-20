package l2;

import java.io.Serializable;
import u2.p;
/* renamed from: l2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0624c implements InterfaceC0630i, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0630i f5423a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0628g f5424b;

    public C0624c(InterfaceC0630i left, InterfaceC0628g element) {
        kotlin.jvm.internal.i.e(left, "left");
        kotlin.jvm.internal.i.e(element, "element");
        this.f5423a = left;
        this.f5424b = element;
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this != obj) {
            if (!(obj instanceof C0624c)) {
                return false;
            }
            C0624c c0624c = (C0624c) obj;
            c0624c.getClass();
            int i3 = 2;
            C0624c c0624c2 = c0624c;
            int i4 = 2;
            while (true) {
                InterfaceC0630i interfaceC0630i = c0624c2.f5423a;
                if (interfaceC0630i instanceof C0624c) {
                    c0624c2 = (C0624c) interfaceC0630i;
                } else {
                    c0624c2 = null;
                }
                if (c0624c2 == null) {
                    break;
                }
                i4++;
            }
            C0624c c0624c3 = this;
            while (true) {
                InterfaceC0630i interfaceC0630i2 = c0624c3.f5423a;
                if (interfaceC0630i2 instanceof C0624c) {
                    c0624c3 = (C0624c) interfaceC0630i2;
                } else {
                    c0624c3 = null;
                }
                if (c0624c3 == null) {
                    break;
                }
                i3++;
            }
            if (i4 != i3) {
                return false;
            }
            C0624c c0624c4 = this;
            while (true) {
                InterfaceC0628g interfaceC0628g = c0624c4.f5424b;
                if (!kotlin.jvm.internal.i.a(c0624c.get(interfaceC0628g.getKey()), interfaceC0628g)) {
                    z3 = false;
                    break;
                }
                InterfaceC0630i interfaceC0630i3 = c0624c4.f5423a;
                if (interfaceC0630i3 instanceof C0624c) {
                    c0624c4 = (C0624c) interfaceC0630i3;
                } else {
                    kotlin.jvm.internal.i.c(interfaceC0630i3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    InterfaceC0628g interfaceC0628g2 = (InterfaceC0628g) interfaceC0630i3;
                    z3 = kotlin.jvm.internal.i.a(c0624c.get(interfaceC0628g2.getKey()), interfaceC0628g2);
                    break;
                }
            }
            if (!z3) {
                return false;
            }
        }
        return true;
    }

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, p pVar) {
        return pVar.invoke(this.f5423a.fold(obj, pVar), this.f5424b);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        C0624c c0624c = this;
        while (true) {
            InterfaceC0628g interfaceC0628g = c0624c.f5424b.get(key);
            if (interfaceC0628g != null) {
                return interfaceC0628g;
            }
            InterfaceC0630i interfaceC0630i = c0624c.f5423a;
            if (interfaceC0630i instanceof C0624c) {
                c0624c = (C0624c) interfaceC0630i;
            } else {
                return interfaceC0630i.get(key);
            }
        }
    }

    public final int hashCode() {
        return this.f5424b.hashCode() + this.f5423a.hashCode();
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h key) {
        kotlin.jvm.internal.i.e(key, "key");
        InterfaceC0628g interfaceC0628g = this.f5424b;
        InterfaceC0628g interfaceC0628g2 = interfaceC0628g.get(key);
        InterfaceC0630i interfaceC0630i = this.f5423a;
        if (interfaceC0628g2 != null) {
            return interfaceC0630i;
        }
        InterfaceC0630i minusKey = interfaceC0630i.minusKey(key);
        if (minusKey == interfaceC0630i) {
            return this;
        }
        if (minusKey != C0631j.f5426a) {
            return new C0624c(minusKey, interfaceC0628g);
        }
        return interfaceC0628g;
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i plus(InterfaceC0630i context) {
        kotlin.jvm.internal.i.e(context, "context");
        if (context == C0631j.f5426a) {
            return this;
        }
        return (InterfaceC0630i) context.fold(this, C0623b.f5421c);
    }

    public final String toString() {
        return "[" + ((String) fold("", C0623b.f5420b)) + ']';
    }
}
