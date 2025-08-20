package L;

import B2.C;
import C1.r;
import E2.c;
import d0.j;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class a extends h implements p {

    /* renamed from: a  reason: collision with root package name */
    public int f824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f826c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, r rVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.f825b = cVar;
        this.f826c = rVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new a(this.f825b, this.f826c, interfaceC0625d);
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.f824a;
        if (i3 != 0) {
            if (i3 == 1) {
                AbstractC0832d.B(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            AbstractC0832d.B(obj);
            j jVar = new j(this.f826c, 2);
            this.f824a = 1;
            if (this.f825b.a(jVar, this) == enumC0635a) {
                return enumC0635a;
            }
        }
        return i.f5311a;
    }
}
