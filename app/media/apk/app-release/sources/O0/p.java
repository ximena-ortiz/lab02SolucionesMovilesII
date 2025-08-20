package O0;

import f1.InterfaceC0559a;
/* loaded from: classes.dex */
public final class p implements f1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final J0.i f1238c = new J0.i(4);
    public static final f d = new f(1);

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0559a f1239a;

    /* renamed from: b  reason: collision with root package name */
    public volatile f1.b f1240b;

    public p(J0.i iVar, f1.b bVar) {
        this.f1239a = iVar;
        this.f1240b = bVar;
    }

    public final void a(InterfaceC0559a interfaceC0559a) {
        f1.b bVar;
        f1.b bVar2;
        f1.b bVar3 = this.f1240b;
        f fVar = d;
        if (bVar3 != fVar) {
            interfaceC0559a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f1240b;
            if (bVar != fVar) {
                bVar2 = bVar;
            } else {
                this.f1239a = new A1.g(1, this.f1239a, interfaceC0559a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0559a.a(bVar);
        }
    }

    @Override // f1.b
    public final Object get() {
        return this.f1240b.get();
    }
}
