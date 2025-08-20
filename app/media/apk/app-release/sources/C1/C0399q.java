package c1;

import W0.C0135h;
import W0.C0136i;
import W0.H;
import W0.N;
import W0.O;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: c1.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0399q implements io.flutter.plugin.platform.h {

    /* renamed from: a  reason: collision with root package name */
    public int f3757a;

    /* renamed from: b  reason: collision with root package name */
    public int f3758b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3759c;
    public Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f3760e;

    /* renamed from: f  reason: collision with root package name */
    public Object f3761f;

    @Override // io.flutter.plugin.platform.h
    public long a() {
        return ((io.flutter.embedding.engine.renderer.i) this.d).f4967a;
    }

    @Override // io.flutter.plugin.platform.h
    public void b(int i3, int i4) {
        this.f3757a = i3;
        this.f3758b = i4;
        SurfaceTexture surfaceTexture = (SurfaceTexture) this.f3760e;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i3, i4);
        }
    }

    public void c(String str) {
        String l3 = W0.z.l("Could not reach Cloud Firestore backend. ", str, "\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.");
        if (this.f3759c) {
            AbstractC0832d.s(2, "OnlineStateTracker", "%s", l3);
            this.f3759c = false;
            return;
        }
        AbstractC0832d.s(1, "OnlineStateTracker", "%s", l3);
    }

    public void d(int i3) {
        boolean z3;
        B.d dVar;
        if (i3 != this.f3757a) {
            this.f3757a = i3;
            H e3 = ((W0.y) ((j1.c) ((R1.d) this.f3761f).f1477b).f5300b).e();
            e3.a("handleOnlineStateChange");
            ArrayList arrayList = new ArrayList();
            Iterator it = e3.f1794c.entrySet().iterator();
            while (true) {
                z3 = false;
                if (!it.hasNext()) {
                    break;
                }
                N n3 = ((W0.E) ((Map.Entry) it.next()).getValue()).f1789c;
                if (n3.f1827c && i3 == 3) {
                    n3.f1827c = false;
                    dVar = n3.a(new E0.f(n3.d, new C0545i(11), n3.f1830g, false), null, false);
                } else {
                    dVar = new B.d(29, null, Collections.emptyList());
                }
                AbstractC0708h.B("OnlineState should not affect limbo documents.", ((List) dVar.f60c).isEmpty(), new Object[0]);
                O o3 = (O) dVar.f59b;
                if (o3 != null) {
                    arrayList.add(o3);
                }
            }
            e3.f1803m.c(arrayList);
            C0136i c0136i = e3.f1803m;
            c0136i.f1858a = i3;
            for (C0135h c0135h : ((HashMap) c0136i.f1860c).values()) {
                Iterator it2 = c0135h.f1856a.iterator();
                while (it2.hasNext()) {
                    W0.D d = (W0.D) it2.next();
                    d.f1785e = i3;
                    O o4 = d.f1786f;
                    if (o4 != null && !d.d && d.d(o4, i3)) {
                        d.c(d.f1786f);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                c0136i.d();
            }
        }
    }

    public void e(int i3) {
        A1.b bVar = (A1.b) this.d;
        if (bVar != null) {
            bVar.G();
            this.d = null;
        }
        this.f3758b = 0;
        if (i3 == 2) {
            this.f3759c = false;
        }
        d(i3);
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return this.f3758b;
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        boolean isReleased;
        Surface surface = (Surface) this.f3761f;
        if (surface == null || this.f3759c) {
            if (surface != null) {
                surface.release();
                this.f3761f = null;
            }
            this.f3761f = new Surface((SurfaceTexture) this.f3760e);
            this.f3759c = false;
        }
        SurfaceTexture surfaceTexture = (SurfaceTexture) this.f3760e;
        if (surfaceTexture != null) {
            isReleased = surfaceTexture.isReleased();
            if (!isReleased) {
                return (Surface) this.f3761f;
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return this.f3757a;
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        this.f3760e = null;
        Surface surface = (Surface) this.f3761f;
        if (surface != null) {
            surface.release();
            this.f3761f = null;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public /* synthetic */ void scheduleFrame() {
    }
}
