package E1;

import Y0.U;
import Y0.r;
import Y1.AbstractC0203h;
import Y1.InterfaceC0205j;
import Y1.b0;
import Y1.c0;
import Y1.d0;
import a2.AbstractC0254c;
import a2.InterfaceC0261e0;
import a2.f2;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import b2.C0354j;
import d1.C0514f;
import d1.EnumC0513e;
import f2.C0560a;
import f2.C0561b;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class b implements M1.f, U, InterfaceC0261e0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f503a;

    /* renamed from: b  reason: collision with root package name */
    public Object f504b;

    /* renamed from: c  reason: collision with root package name */
    public Object f505c;
    public Object d;

    /* renamed from: g  reason: collision with root package name */
    public Object f506g;

    @Override // a2.InterfaceC0261e0
    public void c(C0560a c0560a) {
        boolean z3;
        if (((byte[]) this.d) == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("writePayload should not be called multiple times", z3);
        try {
            this.d = G0.g.b(c0560a);
            f2 f2Var = (f2) this.f505c;
            for (AbstractC0203h abstractC0203h : f2Var.f3132a) {
                abstractC0203h.i(0);
            }
            byte[] bArr = (byte[]) this.d;
            long length = bArr.length;
            long length2 = bArr.length;
            for (AbstractC0203h abstractC0203h2 : f2Var.f3132a) {
                abstractC0203h2.j(0, length, length2);
            }
            long length3 = ((byte[]) this.d).length;
            AbstractC0203h[] abstractC0203hArr = f2Var.f3132a;
            for (AbstractC0203h abstractC0203h3 : abstractC0203hArr) {
                abstractC0203h3.k(length3);
            }
            long length4 = ((byte[]) this.d).length;
            for (AbstractC0203h abstractC0203h4 : abstractC0203hArr) {
                abstractC0203h4.l(length4);
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // a2.InterfaceC0261e0
    public void close() {
        boolean z3 = true;
        this.f503a = true;
        if (((byte[]) this.d) == null) {
            z3 = false;
        }
        AbstractC0832d.l("Lack of request message. GET request is only supported for unary requests", z3);
        ((C0354j) ((AbstractC0254c) this.f506g)).f3526o.s((b0) this.f504b, (byte[]) this.d);
        this.d = null;
        this.f504b = null;
    }

    @Override // a2.InterfaceC0261e0
    public boolean d() {
        return this.f503a;
    }

    @Override // M1.f
    public void e(String str, ByteBuffer byteBuffer) {
        ((j1.c) this.f506g).e(str, byteBuffer);
    }

    @Override // M1.f
    public void f(String str, M1.d dVar) {
        ((j1.c) this.f506g).f(str, dVar);
    }

    @Override // Y0.U
    public void g() {
        A1.b bVar = (A1.b) this.d;
        if (bVar != null) {
            bVar.G();
        }
    }

    @Override // M1.f
    public void h(String str, ByteBuffer byteBuffer, M1.e eVar) {
        ((j1.c) this.f506g).h(str, byteBuffer, eVar);
    }

    public d0 i() {
        return new d0((c0) this.d, (String) this.f506g, (C0561b) this.f504b, (C0561b) this.f505c, this.f503a);
    }

    public void j(a aVar, List list) {
        if (this.f503a) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        X1.a.d("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            ((FlutterJNI) this.f504b).runBundleAndSnapshotFromLibrary(aVar.f500a, aVar.f502c, aVar.f501b, (AssetManager) this.f505c, list);
            this.f503a = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Y0.U
    public void start() {
        long j3;
        if (((r) this.f506g).f2375b.f1906a != -1) {
            if (this.f503a) {
                j3 = r.d;
            } else {
                j3 = r.f2373c;
            }
            this.d = ((C0514f) this.f504b).b(EnumC0513e.f4642i, j3, new G1.b(this, 5));
        }
    }

    @Override // a2.InterfaceC0261e0
    public void flush() {
    }

    @Override // a2.InterfaceC0261e0
    public void a(int i3) {
    }

    @Override // a2.InterfaceC0261e0
    public InterfaceC0261e0 b(InterfaceC0205j interfaceC0205j) {
        return this;
    }
}
