package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: e  reason: collision with root package name */
    public static s f5245e;

    /* renamed from: f  reason: collision with root package name */
    public static q f5246f;

    /* renamed from: b  reason: collision with root package name */
    public final FlutterJNI f5248b;

    /* renamed from: a  reason: collision with root package name */
    public long f5247a = -1;

    /* renamed from: c  reason: collision with root package name */
    public r f5249c = new r(this, 0);
    public final a d = new a(this);

    public s(FlutterJNI flutterJNI) {
        this.f5248b = flutterJNI;
    }

    public static s a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f5245e == null) {
            f5245e = new s(flutterJNI);
        }
        if (f5246f == null) {
            s sVar = f5245e;
            Objects.requireNonNull(sVar);
            q qVar = new q(sVar, displayManager);
            f5246f = qVar;
            displayManager.registerDisplayListener(qVar, null);
        }
        if (f5245e.f5247a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f5245e.f5247a = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f5245e;
    }
}
