package C0;
/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f225c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile h f226a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f227b;

    /* JADX WARN: Type inference failed for: r0v1, types: [C0.g, java.lang.Object] */
    public static g b(h hVar) {
        if (hVar instanceof g) {
            return (g) hVar;
        }
        ?? obj = new Object();
        obj.f227b = f225c;
        obj.f226a = hVar;
        return obj;
    }

    @Override // C0.i
    public final Object a() {
        Object obj = this.f227b;
        Object obj2 = f225c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f227b;
                    if (obj == obj2) {
                        obj = this.f226a.a();
                        Object obj3 = this.f227b;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f227b = obj;
                        this.f226a = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
