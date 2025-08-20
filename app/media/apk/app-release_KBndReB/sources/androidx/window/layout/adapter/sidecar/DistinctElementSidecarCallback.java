package androidx.window.layout.adapter.sidecar;

import Q.f;
import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: b  reason: collision with root package name */
    public SidecarDeviceState f3433b;
    public final f d;

    /* renamed from: e  reason: collision with root package name */
    public final SidecarInterface.SidecarCallback f3435e;

    /* renamed from: a  reason: collision with root package name */
    public final Object f3432a = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f3434c = new WeakHashMap();

    public DistinctElementSidecarCallback(f fVar, SidecarInterface.SidecarCallback sidecarCallback) {
        this.d = fVar;
        this.f3435e = sidecarCallback;
    }

    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f3432a) {
            try {
                f fVar = this.d;
                SidecarDeviceState sidecarDeviceState2 = this.f3433b;
                fVar.getClass();
                if (f.a(sidecarDeviceState2, sidecarDeviceState)) {
                    return;
                }
                this.f3433b = sidecarDeviceState;
                this.f3435e.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.f3432a) {
            try {
                this.d.getClass();
                if (f.d((SidecarWindowLayoutInfo) this.f3434c.get(iBinder), sidecarWindowLayoutInfo)) {
                    return;
                }
                this.f3434c.put(iBinder, sidecarWindowLayoutInfo);
                this.f3435e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
