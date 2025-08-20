package P0;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1265a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f1266b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f1267c;
    public final /* synthetic */ long d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f1268e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f1269f;

    public /* synthetic */ d(g gVar, Runnable runnable, long j3, long j4, TimeUnit timeUnit, int i3) {
        this.f1265a = i3;
        this.f1266b = gVar;
        this.f1267c = runnable;
        this.d = j3;
        this.f1268e = j4;
        this.f1269f = timeUnit;
    }

    @Override // P0.h
    public final ScheduledFuture a(d0.j jVar) {
        switch (this.f1265a) {
            case 0:
                g gVar = this.f1266b;
                gVar.getClass();
                return gVar.f1277b.scheduleAtFixedRate(new e(gVar, this.f1267c, jVar, 0), this.d, this.f1268e, this.f1269f);
            default:
                g gVar2 = this.f1266b;
                gVar2.getClass();
                return gVar2.f1277b.scheduleWithFixedDelay(new e(gVar2, this.f1267c, jVar, 2), this.d, this.f1268e, this.f1269f);
        }
    }
}
