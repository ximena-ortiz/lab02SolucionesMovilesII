package c1;

import com.google.android.gms.tasks.Tasks;
import d1.C0514f;
import x0.AbstractC0832d;
/* renamed from: c1.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0398p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D1.d f3755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Z1.c f3756c;

    public /* synthetic */ RunnableC0398p(D1.d dVar, Z1.c cVar, int i3) {
        this.f3754a = i3;
        this.f3755b = dVar;
        this.f3756c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3754a) {
            case 0:
                this.f3755b.a(this.f3756c);
                return;
            case 1:
                D1.d dVar = this.f3755b;
                dVar.getClass();
                AbstractC0832d.s(1, "GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
                if (((A1.b) dVar.d) != null) {
                    AbstractC0832d.s(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
                    ((A1.b) dVar.d).G();
                    dVar.d = null;
                }
                ((C0514f) dVar.f372b).a(new RunnableC0398p(dVar, this.f3756c, 4));
                return;
            case 2:
                D1.d dVar2 = this.f3755b;
                dVar2.getClass();
                ((C0514f) dVar2.f372b).a(new RunnableC0398p(dVar2, this.f3756c, 3));
                return;
            case 3:
                this.f3755b.a(this.f3756c);
                return;
            default:
                D1.d dVar3 = this.f3755b;
                dVar3.getClass();
                this.f3756c.x();
                dVar3.f371a = Tasks.call(d1.m.f4667c, new CallableC0397o(dVar3, 0));
                return;
        }
    }
}
