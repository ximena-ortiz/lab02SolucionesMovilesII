package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import w0.C0821f;
/* loaded from: classes.dex */
public final class p extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final a f5106a;

    /* renamed from: b  reason: collision with root package name */
    public final C0821f f5107b;

    public p(Context context, a aVar, C0821f c0821f) {
        super(context);
        this.f5106a = aVar;
        this.f5107b = c0821f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.j jVar = this.f5106a.f5054a;
        if (jVar == null) {
            return false;
        }
        return jVar.a(this.f5107b, view, accessibilityEvent);
    }
}
