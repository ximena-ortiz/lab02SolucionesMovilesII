package W0;

import T0.S;
import T0.T;
import T0.V;
import W1.C0173z;
import Y0.C0178e;
import Y0.C0186m;
import Y0.U;
import android.content.Context;
import d1.C0514f;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class F extends y {
    /* JADX WARN: Type inference failed for: r2v1, types: [E1.b, Y0.U, java.lang.Object] */
    @Override // W0.y
    public final U a(A1.b bVar) {
        AbstractC0708h abstractC0708h = this.f1909c;
        AbstractC0708h.C(abstractC0708h, "persistence not initialized yet", new Object[0]);
        Y0.r rVar = ((Y0.O) abstractC0708h).f2301i.d;
        C0186m d = d();
        rVar.getClass();
        ?? obj = new Object();
        obj.f506g = rVar;
        obj.f503a = false;
        obj.f504b = (C0514f) bVar.f6b;
        obj.f505c = d;
        return obj;
    }

    @Override // W0.y
    public final C0178e b(A1.b bVar) {
        AbstractC0708h abstractC0708h = this.f1909c;
        AbstractC0708h.C(abstractC0708h, "persistence not initialized yet", new Object[0]);
        return new C0178e(abstractC0708h, (C0514f) bVar.f6b, d());
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, W0.x] */
    @Override // W0.y
    public final AbstractC0708h c(A1.b bVar) {
        long j3;
        C0173z c0173z = (C0173z) this.f1908b.f958c;
        AbstractC0708h.C(c0173z, "remoteSerializer not initialized yet", new Object[0]);
        D1.i iVar = new D1.i(c0173z, 13);
        T0.J j4 = this.f1907a;
        S s2 = j4.f1608e;
        if (s2 != null) {
            if (s2 instanceof V) {
                j3 = ((V) s2).f1630a;
            } else {
                T t2 = (T) s2;
                j3 = -1;
            }
        } else {
            j3 = j4.d;
        }
        ?? obj = new Object();
        obj.f1906a = j3;
        E0.f fVar = (E0.f) bVar.f7c;
        return new Y0.O((Context) bVar.f5a, (String) fVar.f491b, (Z0.f) fVar.d, iVar, obj);
    }
}
