package A1;

import C1.AbstractActivityC0042e;
import android.content.Intent;
import android.util.Log;
import com.lyokone.location.FlutterLocationService;
import java.util.HashSet;
/* loaded from: classes.dex */
public class n implements I1.a, J1.a {

    /* renamed from: a  reason: collision with root package name */
    public b f34a;

    /* renamed from: b  reason: collision with root package name */
    public p f35b;

    /* renamed from: c  reason: collision with root package name */
    public FlutterLocationService f36c;
    public D1.d d;

    /* renamed from: e  reason: collision with root package name */
    public final m f37e = new m(this, 0);

    public final void a() {
        this.f35b.f45b = null;
        b bVar = this.f34a;
        bVar.f6b = null;
        bVar.f5a = null;
        D1.d dVar = this.d;
        FlutterLocationService flutterLocationService = this.f36c;
        flutterLocationService.getClass();
        ((HashSet) dVar.f373c).remove(flutterLocationService);
        D1.d dVar2 = this.d;
        ((HashSet) dVar2.f373c).remove(this.f36c.f4599e);
        D1.d dVar3 = this.d;
        ((HashSet) dVar3.d).remove(this.f36c.f4599e);
        this.f36c.d(null);
        this.f36c = null;
        ((AbstractActivityC0042e) this.d.f371a).unbindService(this.f37e);
        this.d = null;
    }

    @Override // I1.a
    public final void b(b bVar) {
        b bVar2 = this.f34a;
        if (bVar2 != null) {
            b bVar3 = (b) bVar2.f7c;
            if (bVar3 == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                bVar3.j0(null);
                bVar2.f7c = null;
            }
            this.f34a = null;
        }
        p pVar = this.f35b;
        if (pVar != null) {
            M1.i iVar = (M1.i) pVar.f46c;
            if (iVar == null) {
                Log.d("StreamHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                iVar.a(null);
                pVar.f46c = null;
            }
            this.f35b = null;
        }
    }

    @Override // J1.a
    public final void c(D1.d dVar) {
        this.d = dVar;
        ((AbstractActivityC0042e) dVar.f371a).bindService(new Intent((AbstractActivityC0042e) dVar.f371a, FlutterLocationService.class), this.f37e, 1);
    }

    @Override // J1.a
    public final void d(D1.d dVar) {
        this.d = dVar;
        ((AbstractActivityC0042e) dVar.f371a).bindService(new Intent((AbstractActivityC0042e) dVar.f371a, FlutterLocationService.class), this.f37e, 1);
    }

    @Override // J1.a
    public final void e() {
        a();
    }

    @Override // J1.a
    public final void f() {
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [M1.m, java.lang.Object, A1.b] */
    @Override // I1.a
    public final void g(b bVar) {
        ?? obj = new Object();
        this.f34a = obj;
        M1.f fVar = (M1.f) bVar.f6b;
        if (((b) obj.f7c) != null) {
            Log.wtf("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            b bVar2 = (b) obj.f7c;
            if (bVar2 == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                bVar2.j0(null);
                obj.f7c = null;
            }
        }
        b bVar3 = new b(fVar, "lyokone/location");
        obj.f7c = bVar3;
        bVar3.j0(obj);
        p pVar = new p(0);
        this.f35b = pVar;
        if (((M1.i) pVar.f46c) != null) {
            Log.wtf("StreamHandlerImpl", "Setting a method call handler before the last was disposed.");
            M1.i iVar = (M1.i) pVar.f46c;
            if (iVar == null) {
                Log.d("StreamHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                iVar.a(null);
                pVar.f46c = null;
            }
        }
        M1.i iVar2 = new M1.i((M1.f) bVar.f6b, "lyokone/locationstream");
        pVar.f46c = iVar2;
        iVar2.a(pVar);
    }
}
