package J0;

import N0.w;
import android.content.Context;
import e1.C0554h;
import g1.C0568a;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements f1.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f753a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f754b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f755c;

    public /* synthetic */ d(int i3, Object obj, Object obj2) {
        this.f753a = i3;
        this.f754b = obj;
        this.f755c = obj2;
    }

    @Override // f1.b
    public final Object get() {
        switch (this.f753a) {
            case 0:
                h hVar = (h) this.f754b;
                return new C0568a((Context) this.f755c, hVar.f(), (S0.b) hVar.d.a(S0.b.class));
            case 1:
                O0.g gVar = (O0.g) this.f754b;
                gVar.getClass();
                O0.b bVar = (O0.b) this.f755c;
                return bVar.f1210e.c(new w(bVar, gVar));
            default:
                return new C0554h((Context) this.f755c, (String) this.f754b);
        }
    }

    public /* synthetic */ d(Context context, String str) {
        this.f753a = 2;
        this.f755c = context;
        this.f754b = str;
    }
}
