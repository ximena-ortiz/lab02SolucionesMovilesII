package a2;
/* renamed from: a2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0248a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3058b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3059c;
    public final /* synthetic */ Object d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3060e;

    public /* synthetic */ RunnableC0248a(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f3057a = i3;
        this.f3060e = obj;
        this.f3058b = obj2;
        this.f3059c = obj3;
        this.d = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3057a) {
            case 0:
                ((AbstractC0251b) this.f3060e).b((Y1.m0) this.f3058b, (EnumC0313w) this.f3059c, (Y1.b0) this.d);
                return;
            case 1:
                ((S) this.f3060e).f2886a.C((Y1.m0) this.f3058b, (EnumC0313w) this.f3059c, (Y1.b0) this.d);
                return;
            case 2:
                J0 j02 = (J0) this.f3060e;
                j02.f2802z = true;
                j02.u.C((Y1.m0) this.f3058b, (EnumC0313w) this.f3059c, (Y1.b0) this.d);
                return;
            default:
                synchronized (((e2) this.f3060e)) {
                    try {
                        if (((c2) this.f3058b).f3098b == 0) {
                            ((d2) this.f3059c).f(this.d);
                            ((e2) this.f3060e).f3124a.remove((d2) this.f3059c);
                            if (((e2) this.f3060e).f3124a.isEmpty()) {
                                ((e2) this.f3060e).f3126c.shutdown();
                                ((e2) this.f3060e).f3126c = null;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
