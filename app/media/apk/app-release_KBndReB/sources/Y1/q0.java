package Y1;
/* loaded from: classes.dex */
public final class q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r0 f2554a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p0 f2555b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f2556c;
    public final /* synthetic */ s0 d;

    public q0(s0 s0Var, r0 r0Var, p0 p0Var, long j3) {
        this.d = s0Var;
        this.f2554a = r0Var;
        this.f2555b = p0Var;
        this.f2556c = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.execute(this.f2554a);
    }

    public final String toString() {
        return this.f2555b.toString() + "(scheduled in SynchronizationContext with delay of " + this.f2556c + ")";
    }
}
