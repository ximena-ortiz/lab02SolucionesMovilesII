package C1;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
/* renamed from: C1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0041d implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0042e f266a;

    public C0041d(AbstractActivityC0042e abstractActivityC0042e) {
        this.f266a = abstractActivityC0042e;
    }

    public final void onBackCancelled() {
        AbstractActivityC0042e abstractActivityC0042e = this.f266a;
        if (abstractActivityC0042e.m("cancelBackGesture")) {
            C0045h c0045h = abstractActivityC0042e.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                ((A1.b) cVar.f360j.f5300b).W("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC0042e abstractActivityC0042e = this.f266a;
        if (abstractActivityC0042e.m("commitBackGesture")) {
            C0045h c0045h = abstractActivityC0042e.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                ((A1.b) cVar.f360j.f5300b).W("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0042e abstractActivityC0042e = this.f266a;
        if (abstractActivityC0042e.m("updateBackGestureProgress")) {
            C0045h c0045h = abstractActivityC0042e.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                j1.c cVar2 = cVar.f360j;
                cVar2.getClass();
                ((A1.b) cVar2.f5300b).W("updateBackGestureProgress", j1.c.k(backEvent), null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0042e abstractActivityC0042e = this.f266a;
        if (abstractActivityC0042e.m("startBackGesture")) {
            C0045h c0045h = abstractActivityC0042e.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                j1.c cVar2 = cVar.f360j;
                cVar2.getClass();
                ((A1.b) cVar2.f5300b).W("startBackGesture", j1.c.k(backEvent), null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
        }
    }
}
