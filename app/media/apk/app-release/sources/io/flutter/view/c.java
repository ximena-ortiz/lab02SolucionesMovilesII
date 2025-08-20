package io.flutter.view;

import C1.u;
import android.view.accessibility.AccessibilityManager;
/* loaded from: classes.dex */
public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f5132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f5133b;

    public c(j jVar, AccessibilityManager accessibilityManager) {
        this.f5133b = jVar;
        this.f5132a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        j jVar = this.f5133b;
        if (jVar.u) {
            return;
        }
        boolean z4 = false;
        if (!z3) {
            jVar.i(false);
            g gVar = jVar.f5224o;
            if (gVar != null) {
                jVar.g(gVar.f5184b, 256);
                jVar.f5224o = null;
            }
        }
        d0.j jVar2 = jVar.f5228s;
        if (jVar2 != null) {
            boolean isEnabled = this.f5132a.isEnabled();
            u uVar = (u) jVar2.f4627b;
            if (!uVar.f311h.f353b.f4988a.getIsSoftwareRenderingEnabled()) {
                if (!isEnabled && !z3) {
                    z4 = true;
                }
                uVar.setWillNotDraw(z4);
                return;
            }
            uVar.setWillNotDraw(false);
        }
    }
}
