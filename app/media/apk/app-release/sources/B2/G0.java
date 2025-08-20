package B2;

import l2.C0623b;
import l2.C0631j;
import l2.InterfaceC0628g;
import l2.InterfaceC0629h;
import l2.InterfaceC0630i;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class G0 implements InterfaceC0628g, InterfaceC0629h {

    /* renamed from: a  reason: collision with root package name */
    public static final G0 f95a = new Object();

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, u2.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h interfaceC0629h) {
        return AbstractC0708h.s(this, interfaceC0629h);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h interfaceC0629h) {
        return AbstractC0708h.E(this, interfaceC0629h);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i plus(InterfaceC0630i context) {
        kotlin.jvm.internal.i.e(context, "context");
        if (context == C0631j.f5426a) {
            return this;
        }
        return (InterfaceC0630i) context.fold(this, C0623b.f5421c);
    }

    @Override // l2.InterfaceC0628g
    public final InterfaceC0629h getKey() {
        return this;
    }
}
