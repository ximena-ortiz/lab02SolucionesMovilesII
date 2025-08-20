package N0;

import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public final class B {

    /* renamed from: c  reason: collision with root package name */
    public static final B f1104c = new B();

    /* renamed from: a  reason: collision with root package name */
    public final u f1105a;

    /* renamed from: b  reason: collision with root package name */
    public final B.b f1106b;

    public B() {
        u uVar = u.d;
        if (B.b.d == null) {
            B.b bVar = new B.b();
            bVar.f54b = false;
            B.b.d = bVar;
        }
        B.b bVar2 = B.b.d;
        this.f1105a = uVar;
        this.f1106b = bVar2;
    }

    public final void a(AbstractActivityC0859w abstractActivityC0859w) {
        u uVar = this.f1105a;
        uVar.getClass();
        u.d(abstractActivityC0859w.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        uVar.f1190b = 0L;
    }
}
