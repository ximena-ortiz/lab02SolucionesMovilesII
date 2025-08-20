package io.flutter.plugin.platform;

import C1.C0047j;
import android.view.MotionEvent;
/* loaded from: classes.dex */
public final class d extends C0047j {

    /* renamed from: g  reason: collision with root package name */
    public a f5061g;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean e3;
        a aVar = this.f5061g;
        if (aVar != null) {
            io.flutter.view.j jVar = aVar.f5054a;
            if (jVar == null) {
                e3 = false;
            } else {
                e3 = jVar.e(motionEvent, true);
            }
            if (e3) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
