package n2;

import B2.A;
import B2.C0021l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.i;
import l2.C0626e;
import l2.InterfaceC0625d;
import l2.InterfaceC0627f;
import l2.InterfaceC0628g;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public abstract class c extends a {
    private final InterfaceC0630i _context;
    private transient InterfaceC0625d intercepted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        InterfaceC0630i interfaceC0630i;
        if (interfaceC0625d != null) {
            interfaceC0630i = interfaceC0625d.getContext();
        } else {
            interfaceC0630i = null;
        }
        this._context = interfaceC0630i;
    }

    @Override // l2.InterfaceC0625d
    public InterfaceC0630i getContext() {
        InterfaceC0630i interfaceC0630i = this._context;
        i.b(interfaceC0630i);
        return interfaceC0630i;
    }

    public final InterfaceC0625d intercepted() {
        InterfaceC0625d interfaceC0625d;
        InterfaceC0625d interfaceC0625d2 = this.intercepted;
        InterfaceC0625d interfaceC0625d3 = interfaceC0625d2;
        if (interfaceC0625d2 == null) {
            InterfaceC0627f interfaceC0627f = (InterfaceC0627f) getContext().get(C0626e.f5425a);
            if (interfaceC0627f != null) {
                interfaceC0625d = new G2.h((A) interfaceC0627f, this);
            } else {
                interfaceC0625d = this;
            }
            this.intercepted = interfaceC0625d;
            interfaceC0625d3 = interfaceC0625d;
        }
        return interfaceC0625d3;
    }

    @Override // n2.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0021l c0021l;
        InterfaceC0625d interfaceC0625d = this.intercepted;
        if (interfaceC0625d != null && interfaceC0625d != this) {
            InterfaceC0628g interfaceC0628g = getContext().get(C0626e.f5425a);
            i.b(interfaceC0628g);
            InterfaceC0627f interfaceC0627f = (InterfaceC0627f) interfaceC0628g;
            G2.h hVar = (G2.h) interfaceC0625d;
            do {
                atomicReferenceFieldUpdater = G2.h.f647j;
            } while (atomicReferenceFieldUpdater.get(hVar) == G2.a.d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            if (obj instanceof C0021l) {
                c0021l = (C0021l) obj;
            } else {
                c0021l = null;
            }
            if (c0021l != null) {
                c0021l.o();
            }
        }
        this.intercepted = b.f5524a;
    }
}
