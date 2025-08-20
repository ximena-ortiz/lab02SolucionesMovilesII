package Q;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.v;
import io.flutter.plugin.platform.w;
import java.lang.ref.WeakReference;
import w0.C0821f;
/* loaded from: classes.dex */
public final class i implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1292a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1293b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1294c;

    public i(C0821f c0821f, io.flutter.plugin.platform.l lVar) {
        this.f1293b = c0821f;
        this.f1294c = lVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        IBinder iBinder;
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f1292a) {
            case 0:
                kotlin.jvm.internal.i.e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f1294c).get();
                if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                } else {
                    iBinder = null;
                }
                if (activity != null && iBinder != null) {
                    ((j) this.f1293b).g(iBinder, activity);
                    return;
                }
                return;
            default:
                v vVar = new v(this, 0);
                C0821f c0821f = (C0821f) this.f1293b;
                c0821f.getViewTreeObserver().addOnDrawListener(new w(c0821f, vVar));
                c0821f.removeOnAttachStateChangeListener(this);
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f1292a) {
            case 0:
                kotlin.jvm.internal.i.e(view, "view");
                return;
            default:
                return;
        }
    }

    public i(j sidecarCompat, Activity activity) {
        kotlin.jvm.internal.i.e(sidecarCompat, "sidecarCompat");
        this.f1293b = sidecarCompat;
        this.f1294c = new WeakReference(activity);
    }

    private final void a(View view) {
    }
}
