package T1;

import M1.g;
import java.util.HashMap;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1699a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f1700b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HashMap f1701c;

    public /* synthetic */ d(g gVar, HashMap hashMap, int i3) {
        this.f1699a = i3;
        this.f1700b = gVar;
        this.f1701c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1699a) {
            case 0:
                g gVar = this.f1700b;
                gVar.c(this.f1701c);
                gVar.a();
                return;
            default:
                this.f1700b.c(this.f1701c);
                return;
        }
    }
}
