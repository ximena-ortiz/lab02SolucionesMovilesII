package C1;
/* loaded from: classes.dex */
public final class t implements io.flutter.embedding.engine.renderer.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.k f302a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ G1.b f303b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u f304c;

    public t(u uVar, io.flutter.embedding.engine.renderer.k kVar, G1.b bVar) {
        this.f304c = uVar;
        this.f302a = kVar;
        this.f303b = bVar;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        C0047j c0047j;
        this.f302a.f4988a.removeIsDisplayingFlutterUiListener(this);
        this.f303b.run();
        u uVar = this.f304c;
        if (!(uVar.d instanceof C0047j) && (c0047j = uVar.f307c) != null) {
            c0047j.c();
            C0047j c0047j2 = uVar.f307c;
            if (c0047j2 != null) {
                c0047j2.f285a.close();
                uVar.removeView(uVar.f307c);
                uVar.f307c = null;
            }
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a() {
    }
}
