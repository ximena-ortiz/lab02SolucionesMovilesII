package a2;
/* loaded from: classes.dex */
public final class O1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2849a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j2 f2850b;

    public /* synthetic */ O1(j2 j2Var, int i3) {
        this.f2849a = i3;
        this.f2850b = j2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2849a) {
            case 0:
                J0 j02 = (J0) this.f2850b.f3194c;
                j02.f2802z = true;
                InterfaceC0316x interfaceC0316x = j02.u;
                A1.b bVar = j02.f2796s;
                interfaceC0316x.C((Y1.m0) bVar.f5a, (EnumC0313w) bVar.f6b, (Y1.b0) bVar.f7c);
                return;
            default:
                J0 j03 = (J0) this.f2850b.f3194c;
                if (!j03.f2802z) {
                    j03.u.f();
                    return;
                }
                return;
        }
    }
}
