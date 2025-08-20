package j2;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class g implements c, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public u2.a f5307a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f5308b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5309c;

    public g(u2.a initializer) {
        kotlin.jvm.internal.i.e(initializer, "initializer");
        this.f5307a = initializer;
        this.f5308b = h.f5310a;
        this.f5309c = this;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.f5308b;
        h hVar = h.f5310a;
        if (obj2 != hVar) {
            return obj2;
        }
        synchronized (this.f5309c) {
            obj = this.f5308b;
            if (obj == hVar) {
                u2.a aVar = this.f5307a;
                kotlin.jvm.internal.i.b(aVar);
                obj = aVar.invoke();
                this.f5308b = obj;
                this.f5307a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f5308b != h.f5310a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
