package io.flutter.view;

import android.hardware.display.DisplayManager;
/* loaded from: classes.dex */
public final class q implements DisplayManager.DisplayListener {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayManager f5241a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f5242b;

    public q(s sVar, DisplayManager displayManager) {
        this.f5242b = sVar;
        this.f5241a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        if (i3 == 0) {
            float refreshRate = this.f5241a.getDisplay(0).getRefreshRate();
            s sVar = this.f5242b;
            sVar.f5247a = (long) (1.0E9d / refreshRate);
            sVar.f5248b.setRefreshRateFPS(refreshRate);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i3) {
    }
}
