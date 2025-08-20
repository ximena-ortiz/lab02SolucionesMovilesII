package G2;

import B2.C;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class e implements C {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0630i f644a;

    public e(InterfaceC0630i interfaceC0630i) {
        this.f644a = interfaceC0630i;
    }

    @Override // B2.C
    public final InterfaceC0630i d() {
        return this.f644a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f644a + ')';
    }
}
