package W1;

import android.content.Context;
import androidx.lifecycle.AbstractC0337m;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
/* renamed from: W1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0160l implements I1.a, J1.a {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0337m f2106a;

    @Override // J1.a
    public final void c(D1.d dVar) {
        this.f2106a = ((HiddenLifecycleReference) dVar.f372b).getLifecycle();
    }

    @Override // J1.a
    public final void d(D1.d dVar) {
        c(dVar);
    }

    @Override // J1.a
    public final void e() {
        this.f2106a = null;
    }

    @Override // J1.a
    public final void f() {
        this.f2106a = null;
    }

    @Override // I1.a
    public final void g(A1.b bVar) {
        C0158j c0158j = new C0158j((M1.f) bVar.f6b, (Context) bVar.f5a, new D1.i(this, 12));
        HashMap hashMap = (HashMap) ((io.flutter.plugin.platform.m) bVar.f7c).f5082a;
        if (!hashMap.containsKey("plugins.flutter.dev/google_maps_android")) {
            hashMap.put("plugins.flutter.dev/google_maps_android", c0158j);
        }
    }

    @Override // I1.a
    public final void b(A1.b bVar) {
    }
}
