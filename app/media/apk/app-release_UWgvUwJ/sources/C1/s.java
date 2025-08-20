package C1;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class s extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f300a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f301b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, Handler handler, int i3) {
        super(handler);
        this.f300a = i3;
        this.f301b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f300a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3, Uri uri) {
        switch (this.f300a) {
            case 1:
                io.flutter.view.j jVar = (io.flutter.view.j) this.f301b;
                if (jVar.u) {
                    return;
                }
                if (Settings.Global.getFloat(jVar.f5215f, "transition_animation_scale", 1.0f) == 0.0f) {
                    jVar.f5221l |= 4;
                } else {
                    jVar.f5221l &= -5;
                }
                ((FlutterJNI) jVar.f5212b.f6b).setAccessibilityFeatures(jVar.f5221l);
                return;
            default:
                super.onChange(z3, uri);
                return;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        switch (this.f300a) {
            case 0:
                super.onChange(z3);
                u uVar = (u) this.f301b;
                if (uVar.f311h == null) {
                    return;
                }
                uVar.d();
                return;
            default:
                onChange(z3, null);
                return;
        }
    }
}
