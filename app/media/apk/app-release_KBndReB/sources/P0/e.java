package P0;
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f1271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f1272c;
    public final /* synthetic */ d0.j d;

    public /* synthetic */ e(g gVar, Runnable runnable, d0.j jVar, int i3) {
        this.f1270a = i3;
        this.f1271b = gVar;
        this.f1272c = runnable;
        this.d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1270a) {
            case 0:
                g gVar = this.f1271b;
                gVar.getClass();
                final d0.j jVar = this.d;
                final Runnable runnable = this.f1272c;
                gVar.f1276a.execute(new Runnable() { // from class: P0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (r3) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e3) {
                                    jVar.y(e3);
                                    throw e3;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e4) {
                                    jVar.y(e4);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                d0.j jVar2 = jVar;
                                try {
                                    runnable2.run();
                                    i iVar = (i) jVar2.f4627b;
                                    iVar.getClass();
                                    if (j.h.f5264f.g(iVar, null, j.h.f5265i)) {
                                        j.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e5) {
                                    jVar2.y(e5);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                g gVar2 = this.f1271b;
                gVar2.getClass();
                final d0.j jVar2 = this.d;
                final Runnable runnable2 = this.f1272c;
                gVar2.f1276a.execute(new Runnable() { // from class: P0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (r3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e3) {
                                    jVar2.y(e3);
                                    throw e3;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e4) {
                                    jVar2.y(e4);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                d0.j jVar22 = jVar2;
                                try {
                                    runnable22.run();
                                    i iVar = (i) jVar22.f4627b;
                                    iVar.getClass();
                                    if (j.h.f5264f.g(iVar, null, j.h.f5265i)) {
                                        j.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e5) {
                                    jVar22.y(e5);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                g gVar3 = this.f1271b;
                gVar3.getClass();
                final d0.j jVar3 = this.d;
                final Runnable runnable3 = this.f1272c;
                gVar3.f1276a.execute(new Runnable() { // from class: P0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (r3) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e3) {
                                    jVar3.y(e3);
                                    throw e3;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e4) {
                                    jVar3.y(e4);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                d0.j jVar22 = jVar3;
                                try {
                                    runnable22.run();
                                    i iVar = (i) jVar22.f4627b;
                                    iVar.getClass();
                                    if (j.h.f5264f.g(iVar, null, j.h.f5265i)) {
                                        j.h.c(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e5) {
                                    jVar22.y(e5);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
