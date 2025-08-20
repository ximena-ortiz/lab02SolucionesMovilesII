package c1;

import p0.AbstractC0708h;
/* renamed from: c1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0383a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractC0384b f3697b;

    public /* synthetic */ RunnableC0383a(AbstractC0384b abstractC0384b, int i3) {
        this.f3696a = i3;
        this.f3697b = abstractC0384b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        AbstractC0384b abstractC0384b = this.f3697b;
        switch (this.f3696a) {
            case 0:
                EnumC0403u enumC0403u = abstractC0384b.f3709h;
                if (enumC0403u == EnumC0403u.f3779f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("State should still be backoff but was %s", z3, enumC0403u);
                abstractC0384b.f3709h = EnumC0403u.f3775a;
                abstractC0384b.g();
                AbstractC0708h.B("Stream should have started", abstractC0384b.d(), new Object[0]);
                return;
            default:
                if (abstractC0384b.c()) {
                    abstractC0384b.f3709h = EnumC0403u.d;
                    return;
                }
                return;
        }
    }
}
