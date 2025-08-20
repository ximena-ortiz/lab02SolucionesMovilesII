package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.lifecycle.D;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f4988a;

    /* renamed from: c  reason: collision with root package name */
    public Surface f4990c;

    /* renamed from: h  reason: collision with root package name */
    public final a f4994h;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f4989b = new AtomicLong(0);
    public boolean d = false;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f4991e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f4992f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f4993g = new ArrayList();

    public k(FlutterJNI flutterJNI) {
        a aVar = new a(this);
        this.f4994h = aVar;
        this.f4988a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(aVar);
        D.f3364i.f3369f.a(new b(this));
    }

    public final void a(io.flutter.view.n nVar) {
        HashSet hashSet = this.f4992f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((io.flutter.view.n) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(nVar));
    }

    public final TextureRegistry$ImageTextureEntry b() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f4989b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f4988a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer c() {
        if (Build.VERSION.SDK_INT >= 29) {
            long andIncrement = this.f4989b.getAndIncrement();
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
            this.f4988a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer);
            a(flutterRenderer$ImageReaderSurfaceProducer);
            this.f4993g.add(flutterRenderer$ImageReaderSurfaceProducer);
            return flutterRenderer$ImageReaderSurfaceProducer;
        }
        i d = d();
        return new n(d.f4967a, this.f4991e, this.f4988a, d);
    }

    public final i d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f4989b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        i iVar = new i(this, andIncrement, surfaceTexture);
        this.f4988a.registerTexture(iVar.f4967a, iVar.f4968b);
        a(iVar);
        return iVar;
    }

    public final void e(int i3) {
        Iterator it = this.f4992f.iterator();
        while (it.hasNext()) {
            io.flutter.view.n nVar = (io.flutter.view.n) ((WeakReference) it.next()).get();
            if (nVar != null) {
                nVar.onTrimMemory(i3);
            } else {
                it.remove();
            }
        }
    }

    public final void f(io.flutter.view.n nVar) {
        HashSet hashSet = this.f4992f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == nVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void g() {
        if (this.f4990c != null) {
            this.f4988a.onSurfaceDestroyed();
            if (this.d) {
                this.f4994h.a();
            }
            this.d = false;
            this.f4990c = null;
        }
    }
}
