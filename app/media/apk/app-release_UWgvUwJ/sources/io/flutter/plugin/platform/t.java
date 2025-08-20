package io.flutter.plugin.platform;

import android.os.Build;
import c1.C0399q;
/* loaded from: classes.dex */
public final class t implements io.flutter.view.n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0399q f5115a;

    public t(C0399q c0399q) {
        this.f5115a = c0399q;
    }

    @Override // io.flutter.view.n
    public final void onTrimMemory(int i3) {
        if (i3 == 80 && Build.VERSION.SDK_INT >= 29) {
            this.f5115a.f3759c = true;
        }
    }
}
