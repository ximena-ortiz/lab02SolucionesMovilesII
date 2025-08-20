package B2;
/* renamed from: B2.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0008d extends AbstractC0019j {

    /* renamed from: a  reason: collision with root package name */
    public final C0006c[] f123a;

    public C0008d(C0006c[] c0006cArr) {
        this.f123a = c0006cArr;
    }

    @Override // B2.AbstractC0019j
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (C0006c c0006c : this.f123a) {
            O o3 = c0006c.f120f;
            if (o3 != null) {
                o3.a();
            } else {
                kotlin.jvm.internal.i.g("handle");
                throw null;
            }
        }
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        b();
        return j2.i.f5311a;
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f123a + ']';
    }
}
