package n2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.p;
import l2.InterfaceC0625d;
/* loaded from: classes.dex */
public abstract class h extends c implements kotlin.jvm.internal.f {
    private final int arity;

    public h(int i3, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.arity = i3;
    }

    @Override // kotlin.jvm.internal.f
    public int getArity() {
        return this.arity;
    }

    @Override // n2.a
    public String toString() {
        if (getCompletion() == null) {
            o.f5351a.getClass();
            String a3 = p.a(this);
            i.d(a3, "renderLambdaToString(...)");
            return a3;
        }
        return super.toString();
    }
}
