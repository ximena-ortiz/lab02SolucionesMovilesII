package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
/* renamed from: androidx.lifecycle.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0329e implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3394a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final q f3395b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3396c;

    public C0329e(DefaultLifecycleObserver defaultLifecycleObserver, p pVar) {
        this.f3395b = defaultLifecycleObserver;
        this.f3396c = pVar;
    }

    @Override // androidx.lifecycle.p
    public final void l(r rVar, EnumC0335k enumC0335k) {
        switch (this.f3394a) {
            case 0:
                int i3 = AbstractC0328d.f3393a[enumC0335k.ordinal()];
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) this.f3395b;
                switch (i3) {
                    case 1:
                        defaultLifecycleObserver.g(rVar);
                        break;
                    case 2:
                        defaultLifecycleObserver.u(rVar);
                        break;
                    case 3:
                        defaultLifecycleObserver.e();
                        break;
                    case 4:
                        defaultLifecycleObserver.r(rVar);
                        break;
                    case 5:
                        defaultLifecycleObserver.t(rVar);
                        break;
                    case 6:
                        defaultLifecycleObserver.f(rVar);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                p pVar = (p) this.f3396c;
                if (pVar != null) {
                    pVar.l(rVar, enumC0335k);
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0325a) this.f3396c).f3386a;
                q qVar = this.f3395b;
                C0325a.a((List) hashMap.get(enumC0335k), rVar, enumC0335k, qVar);
                C0325a.a((List) hashMap.get(EnumC0335k.ON_ANY), rVar, enumC0335k, qVar);
                return;
        }
    }

    public C0329e(q qVar) {
        this.f3395b = qVar;
        C0327c c0327c = C0327c.f3390c;
        Class<?> cls = qVar.getClass();
        C0325a c0325a = (C0325a) c0327c.f3391a.get(cls);
        this.f3396c = c0325a == null ? c0327c.a(cls, null) : c0325a;
    }
}
