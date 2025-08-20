package T0;

import W0.C0129b;
import W0.RunnableC0142o;
/* renamed from: T0.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0115m implements N {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0129b f1668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ W0.s f1669c;
    public final /* synthetic */ W0.D d;

    public /* synthetic */ C0115m(C0129b c0129b, W0.s sVar, W0.D d, int i3) {
        this.f1667a = i3;
        this.f1668b = c0129b;
        this.f1669c = sVar;
        this.d = d;
    }

    @Override // T0.N
    public final void remove() {
        switch (this.f1667a) {
            case 0:
                C0129b c0129b = this.f1668b;
                W0.s sVar = this.f1669c;
                W0.D d = this.d;
                c0129b.f1841c = true;
                sVar.getClass();
                sVar.d.a(new RunnableC0142o(sVar, d, 0));
                return;
            default:
                C0129b c0129b2 = this.f1668b;
                W0.s sVar2 = this.f1669c;
                W0.D d3 = this.d;
                c0129b2.f1841c = true;
                sVar2.getClass();
                sVar2.d.a(new RunnableC0142o(sVar2, d3, 0));
                return;
        }
    }
}
