package io.flutter.embedding.engine.renderer;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.r;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4954a;

    public b(k kVar) {
        this.f4954a = kVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e() {
        Iterator it = this.f4954a.f4993g.iterator();
        while (it.hasNext()) {
            FlutterRenderer$ImageReaderSurfaceProducer.access$200((FlutterRenderer$ImageReaderSurfaceProducer) it.next());
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void r(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void t(r rVar) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void u(r rVar) {
    }
}
