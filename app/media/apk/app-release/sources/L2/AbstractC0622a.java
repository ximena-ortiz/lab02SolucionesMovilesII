package l2;

import p0.AbstractC0708h;
import u2.p;
/* renamed from: l2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0622a implements InterfaceC0628g {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0629h f5419a;

    public AbstractC0622a(InterfaceC0629h interfaceC0629h) {
        this.f5419a = interfaceC0629h;
    }

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // l2.InterfaceC0630i
    public InterfaceC0628g get(InterfaceC0629h interfaceC0629h) {
        return AbstractC0708h.s(this, interfaceC0629h);
    }

    @Override // l2.InterfaceC0628g
    public final InterfaceC0629h getKey() {
        return this.f5419a;
    }

    @Override // l2.InterfaceC0630i
    public InterfaceC0630i minusKey(InterfaceC0629h interfaceC0629h) {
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
}
