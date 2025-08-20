package P0;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f1259b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f1260c;
    public final /* synthetic */ TimeUnit d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1261e;

    public /* synthetic */ b(g gVar, Object obj, long j3, TimeUnit timeUnit, int i3) {
        this.f1258a = i3;
        this.f1259b = gVar;
        this.f1261e = obj;
        this.f1260c = j3;
        this.d = timeUnit;
    }

    @Override // P0.h
    public final ScheduledFuture a(d0.j jVar) {
        switch (this.f1258a) {
            case 0:
                g gVar = this.f1259b;
                gVar.getClass();
                return gVar.f1277b.schedule(new e(gVar, (Runnable) this.f1261e, jVar, 1), this.f1260c, this.d);
            default:
                g gVar2 = this.f1259b;
                gVar2.getClass();
                return gVar2.f1277b.schedule(new f(gVar2, (Callable) this.f1261e, jVar, 0), this.f1260c, this.d);
        }
    }
}
