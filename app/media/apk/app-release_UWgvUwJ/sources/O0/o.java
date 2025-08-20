package O0;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public final class o implements f1.b {

    /* renamed from: a  reason: collision with root package name */
    public volatile Set f1236a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Set f1237b;

    public final synchronized void a() {
        try {
            for (f1.b bVar : this.f1236a) {
                this.f1237b.add(bVar.get());
            }
            this.f1236a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // f1.b
    public final Object get() {
        if (this.f1237b == null) {
            synchronized (this) {
                try {
                    if (this.f1237b == null) {
                        this.f1237b = Collections.newSetFromMap(new ConcurrentHashMap());
                        a();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f1237b);
    }
}
