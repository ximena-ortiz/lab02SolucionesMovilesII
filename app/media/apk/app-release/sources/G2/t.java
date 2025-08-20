package G2;

import B2.AbstractC0002a;
import B2.E;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class t extends AbstractC0002a implements n2.d {
    public final InterfaceC0625d d;

    public t(InterfaceC0630i interfaceC0630i, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0630i, true);
        this.d = interfaceC0625d;
    }

    @Override // B2.r0
    public final boolean A() {
        return true;
    }

    @Override // B2.r0
    public void g(Object obj) {
        a.h(AbstractC0832d.t(this.d), E.r(obj), null);
    }

    @Override // n2.d
    public final n2.d getCallerFrame() {
        InterfaceC0625d interfaceC0625d = this.d;
        if (interfaceC0625d instanceof n2.d) {
            return (n2.d) interfaceC0625d;
        }
        return null;
    }

    @Override // B2.r0
    public void h(Object obj) {
        this.d.resumeWith(E.r(obj));
    }
}
