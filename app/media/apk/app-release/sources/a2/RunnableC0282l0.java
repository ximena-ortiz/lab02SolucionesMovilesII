package a2;

import b2.C0357m;
/* renamed from: a2.l0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0282l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3211a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B0 f3212b;

    public RunnableC0282l0(B0 b02, long j3) {
        this.f3212b = b02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3211a) {
            case 0:
                this.f3212b.getClass();
                return;
            default:
                ((C0357m) this.f3212b.f2725a.f393b).c(Y1.m0.f2532n.g("Keepalive failed. The connection is likely gone"));
                return;
        }
    }

    public RunnableC0282l0(B0 b02, Y1.n0 n0Var) {
        this.f3212b = b02;
    }
}
