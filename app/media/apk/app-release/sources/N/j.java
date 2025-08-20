package N;

import C1.r;
import D2.q;
import android.app.Activity;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class j extends n2.h implements p {

    /* renamed from: a  reason: collision with root package name */
    public int f1089a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f1090b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f1091c;
    public final /* synthetic */ Activity d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, Activity activity, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.f1091c = bVar;
        this.d = activity;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        j jVar = new j(this.f1091c, this.d, interfaceC0625d);
        jVar.f1090b = obj;
        return jVar;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((q) obj, (InterfaceC0625d) obj2)).invokeSuspend(j2.i.f5311a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, E.d] */
    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.f1089a;
        if (i3 != 0) {
            if (i3 == 1) {
                AbstractC0832d.B(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            AbstractC0832d.B(obj);
            q qVar = (q) this.f1090b;
            r rVar = new r(qVar, 1);
            b bVar = this.f1091c;
            ((O.a) bVar.f1073b).a(this.d, new Object(), rVar);
            i iVar = new i(bVar, rVar);
            this.f1089a = 1;
            if (D2.i.a(qVar, iVar, this) == enumC0635a) {
                return enumC0635a;
            }
        }
        return j2.i.f5311a;
    }
}
