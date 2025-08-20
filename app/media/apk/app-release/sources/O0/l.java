package O0;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class l implements S0.c, S0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1230a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1231b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1232c;

    public l() {
        P0.j jVar = P0.j.f1279a;
        this.f1231b = new HashMap();
        this.f1232c = new ArrayDeque();
    }

    @Override // S0.b
    public final void a(S0.a aVar) {
        switch (this.f1230a) {
            case 0:
                aVar.getClass();
                synchronized (this) {
                    try {
                        ArrayDeque arrayDeque = (ArrayDeque) this.f1232c;
                        if (arrayDeque != null) {
                            arrayDeque.add(aVar);
                            return;
                        }
                        for (Map.Entry entry : b(aVar)) {
                            ((Executor) entry.getValue()).execute(new G1.b(1, entry, aVar));
                        }
                        return;
                    } finally {
                    }
                }
            default:
                if (((Set) this.f1231b).contains(J0.b.class)) {
                    ((S0.b) this.f1232c).a(aVar);
                    return;
                }
                throw new RuntimeException("Attempting to publish an undeclared event " + aVar + ".");
        }
    }

    public synchronized Set b(S0.a aVar) {
        Set entrySet;
        try {
            aVar.getClass();
            Map map = (Map) ((HashMap) this.f1231b).get(J0.b.class);
            if (map == null) {
                entrySet = Collections.emptySet();
            } else {
                entrySet = map.entrySet();
            }
        } catch (Throwable th) {
            throw th;
        }
        return entrySet;
    }

    public l(Set set, S0.b bVar) {
        this.f1231b = set;
        this.f1232c = bVar;
    }
}
