package io.flutter.embedding.engine.renderer;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4958a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ io.flutter.view.n f4959b;

    public /* synthetic */ d(io.flutter.view.n nVar, int i3) {
        this.f4958a = i3;
        this.f4959b = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4958a) {
            case 0:
                FlutterRenderer$ImageReaderSurfaceProducer.a((FlutterRenderer$ImageReaderSurfaceProducer) this.f4959b);
                return;
            default:
                ((i) this.f4959b).getClass();
                return;
        }
    }
}
