package n2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.p;
import l2.C0631j;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public abstract class g extends a implements kotlin.jvm.internal.f {

    /* renamed from: a  reason: collision with root package name */
    public final int f5527a;

    public g(InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        if (interfaceC0625d != null && interfaceC0625d.getContext() != C0631j.f5426a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
        this.f5527a = 2;
    }

    @Override // kotlin.jvm.internal.f
    public final int getArity() {
        return this.f5527a;
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return C0631j.f5426a;
    }

    @Override // n2.a
    public final String toString() {
        if (getCompletion() == null) {
            o.f5351a.getClass();
            String a3 = p.a(this);
            i.d(a3, "renderLambdaToString(...)");
            return a3;
        }
        return super.toString();
    }
}
