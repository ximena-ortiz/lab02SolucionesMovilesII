package c1;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: c1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0386d implements ComponentCallbacks2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f3716a;

    public ComponentCallbacks2C0386d(AtomicBoolean atomicBoolean) {
        this.f3716a = atomicBoolean;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        if (i3 == 20) {
            this.f3716a.set(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
