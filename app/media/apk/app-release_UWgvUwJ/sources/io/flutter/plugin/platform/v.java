package io.flutter.plugin.platform;

import w0.C0821f;
/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5116a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5117b;

    public /* synthetic */ v(Object obj, int i3) {
        this.f5116a = i3;
        this.f5117b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5116a) {
            case 0:
                Q.i iVar = (Q.i) this.f5117b;
                ((C0821f) iVar.f1293b).postDelayed((l) iVar.f1294c, 128L);
                return;
            default:
                w wVar = (w) this.f5117b;
                wVar.f5118a.getViewTreeObserver().removeOnDrawListener(wVar);
                return;
        }
    }
}
