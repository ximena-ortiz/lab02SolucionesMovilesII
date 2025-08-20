package G2;

import B2.C0031w;
import B2.E;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u2.l f668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f669b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InterfaceC0630i f670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u2.l lVar, Object obj, InterfaceC0630i interfaceC0630i) {
        super(1);
        this.f668a = lVar;
        this.f669b = obj;
        this.f670c = interfaceC0630i;
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        C0031w a3 = a.a(this.f668a, this.f669b, null);
        if (a3 != null) {
            E.k(this.f670c, a3);
        }
        return j2.i.f5311a;
    }
}
