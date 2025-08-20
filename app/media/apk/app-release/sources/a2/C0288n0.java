package a2;

import b2.C0357m;
/* renamed from: a2.n0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0288n0 extends A.b {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3227b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Y1.D f3228c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0288n0(Y1.D d, int i3) {
        super(1);
        this.f3227b = i3;
        this.f3228c = d;
    }

    @Override // A.b
    public final void a() {
        switch (this.f3227b) {
            case 0:
                C0314w0 c0314w0 = (C0314w0) this.f3228c;
                ((T0) c0314w0.d.f3194c).f2907j.f2944c0.d(c0314w0, true);
                return;
            case 1:
                ((U0) this.f3228c).C();
                return;
            default:
                ((C0357m) this.f3228c).f3554h.m(true);
                return;
        }
    }

    @Override // A.b
    public final void b() {
        switch (this.f3227b) {
            case 0:
                C0314w0 c0314w0 = (C0314w0) this.f3228c;
                ((T0) c0314w0.d.f3194c).f2907j.f2944c0.d(c0314w0, false);
                return;
            case 1:
                U0 u02 = (U0) this.f3228c;
                if (!u02.f2927J.get()) {
                    u02.E();
                    return;
                }
                return;
            default:
                ((C0357m) this.f3228c).f3554h.m(false);
                return;
        }
    }
}
