package io.flutter.plugin.platform;

import android.view.ViewTreeObserver;
import w0.C0821f;
/* loaded from: classes.dex */
public final class w implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0821f f5118a;

    /* renamed from: b  reason: collision with root package name */
    public v f5119b;

    public w(C0821f c0821f, v vVar) {
        this.f5118a = c0821f;
        this.f5119b = vVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        v vVar = this.f5119b;
        if (vVar == null) {
            return;
        }
        vVar.run();
        this.f5119b = null;
        this.f5118a.post(new v(this, 1));
    }
}
