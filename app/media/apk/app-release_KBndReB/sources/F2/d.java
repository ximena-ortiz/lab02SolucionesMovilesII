package F2;

import D2.q;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d extends h implements p {

    /* renamed from: a  reason: collision with root package name */
    public int f602a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f603b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ E2.b f604c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(E2.b bVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.f604c = bVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        d dVar = new d(this.f604c, interfaceC0625d);
        dVar.f603b = obj;
        return dVar;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((q) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.f602a;
        if (i3 != 0) {
            if (i3 == 1) {
                AbstractC0832d.B(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            AbstractC0832d.B(obj);
            this.f602a = 1;
            if (this.f604c.b((q) this.f603b, this) == enumC0635a) {
                return enumC0635a;
            }
        }
        return i.f5311a;
    }
}
