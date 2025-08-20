package h2;

import Y1.AbstractC0218x;
import Y1.C0196a;
import Y1.C0197b;
import Y1.M;
import Y1.N;
import java.util.IdentityHashMap;
import java.util.Map;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class g extends b {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f4839a;

    /* renamed from: b  reason: collision with root package name */
    public final M f4840b;

    public g(AbstractC0218x abstractC0218x, M m3) {
        AbstractC0832d.h(abstractC0218x, "delegate");
        this.f4839a = abstractC0218x;
        AbstractC0832d.h(m3, "healthListener");
        this.f4840b = m3;
    }

    @Override // Y1.AbstractC0218x
    public final C0197b c() {
        C0197b c3 = this.f4839a.c();
        c3.getClass();
        C0196a c0196a = N.d;
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(c0196a, bool);
        for (Map.Entry entry : c3.f2442a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C0196a) entry.getKey(), entry.getValue());
            }
        }
        return new C0197b(identityHashMap);
    }

    @Override // Y1.AbstractC0218x
    public final void o(M m3) {
        this.f4839a.o(new f(this, m3, 0));
    }

    @Override // h2.b
    public final AbstractC0218x q() {
        return this.f4839a;
    }
}
