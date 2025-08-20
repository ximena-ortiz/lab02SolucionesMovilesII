package O0;
/* loaded from: classes.dex */
public final class n implements f1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final Object f1233c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f1234a = f1233c;

    /* renamed from: b  reason: collision with root package name */
    public volatile f1.b f1235b;

    public n(f1.b bVar) {
        this.f1235b = bVar;
    }

    @Override // f1.b
    public final Object get() {
        Object obj = this.f1234a;
        Object obj2 = f1233c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f1234a;
                    if (obj == obj2) {
                        obj = this.f1235b.get();
                        this.f1234a = obj;
                        this.f1235b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
