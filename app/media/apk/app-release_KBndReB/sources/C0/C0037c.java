package C0;
/* renamed from: C0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0037c extends z {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f208i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Object f209j;

    public /* synthetic */ C0037c(Object obj, int i3) {
        this.f208i = i3;
        this.f209j = obj;
    }

    @Override // C0.z
    public final void b() {
        switch (this.f208i) {
            case 0:
                A1.m mVar = (A1.m) this.f209j;
                d dVar = (d) mVar.f33b;
                dVar.f212b.b("unlinkToDeath", new Object[0]);
                dVar.f223n.asBinder().unlinkToDeath(dVar.f220k, 0);
                d dVar2 = (d) mVar.f33b;
                dVar2.f223n = null;
                dVar2.f216g = false;
                return;
            default:
                synchronized (((d) this.f209j).f215f) {
                    try {
                        if (((d) this.f209j).f221l.get() > 0 && ((d) this.f209j).f221l.decrementAndGet() > 0) {
                            ((d) this.f209j).f212b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        d dVar3 = (d) this.f209j;
                        if (dVar3.f223n != null) {
                            dVar3.f212b.b("Unbind from service.", new Object[0]);
                            d dVar4 = (d) this.f209j;
                            dVar4.f211a.unbindService(dVar4.f222m);
                            d dVar5 = (d) this.f209j;
                            dVar5.f216g = false;
                            dVar5.f223n = null;
                            dVar5.f222m = null;
                        }
                        ((d) this.f209j).e();
                        return;
                    } finally {
                    }
                }
        }
    }
}
