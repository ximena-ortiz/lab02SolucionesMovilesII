package T0;
/* loaded from: classes.dex */
public final class I {
    public S d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1604e = false;

    /* renamed from: a  reason: collision with root package name */
    public String f1601a = "firestore.googleapis.com";

    /* renamed from: b  reason: collision with root package name */
    public boolean f1602b = true;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1603c = true;

    public final J a() {
        if (!this.f1602b && this.f1601a.equals("firestore.googleapis.com")) {
            throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
        }
        return new J(this);
    }

    public final void b(S s2) {
        if (!this.f1604e) {
            if (!(s2 instanceof T) && !(s2 instanceof V)) {
                throw new IllegalArgumentException("Only MemoryCacheSettings and PersistentCacheSettings are accepted");
            }
            this.d = s2;
            return;
        }
        throw new IllegalStateException("Deprecated setPersistenceEnabled() or setCacheSizeBytes() is already used, remove those first.");
    }
}
