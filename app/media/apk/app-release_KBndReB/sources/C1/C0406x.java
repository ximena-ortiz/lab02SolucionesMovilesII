package c1;

import W0.EnumC0132e;
import com.google.protobuf.AbstractC0482m;
import java.util.HashMap;
import java.util.Map;
import p0.AbstractC0708h;
/* renamed from: c1.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0406x {

    /* renamed from: a  reason: collision with root package name */
    public int f3785a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3786b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public boolean f3787c = true;
    public AbstractC0482m d = AbstractC0482m.f4525b;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3788e = false;

    public final C0405w a() {
        Q0.e eVar = Z0.h.f2647c;
        Q0.e eVar2 = eVar;
        Q0.e eVar3 = eVar2;
        Q0.e eVar4 = eVar3;
        for (Map.Entry entry : this.f3786b.entrySet()) {
            Z0.h hVar = (Z0.h) entry.getKey();
            EnumC0132e enumC0132e = (EnumC0132e) entry.getValue();
            int ordinal = enumC0132e.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        eVar3 = eVar3.f(hVar);
                    } else {
                        AbstractC0708h.r("Encountered invalid change type: %s", enumC0132e);
                        throw null;
                    }
                } else {
                    eVar2 = eVar2.f(hVar);
                }
            } else {
                eVar4 = eVar4.f(hVar);
            }
        }
        return new C0405w(this.d, this.f3788e, eVar2, eVar3, eVar4);
    }
}
