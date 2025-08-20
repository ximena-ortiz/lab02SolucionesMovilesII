package R1;

import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1482b;

    public /* synthetic */ f(int i3, TaskCompletionSource taskCompletionSource) {
        this.f1481a = i3;
        this.f1482b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TaskCompletionSource taskCompletionSource = this.f1482b;
        switch (this.f1481a) {
            case 0:
                FlutterFirebasePluginRegistry.a(taskCompletionSource);
                return;
            default:
                HashMap hashMap = S1.g.f1520h;
                try {
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Exception e3) {
                    taskCompletionSource.setException(e3);
                    return;
                }
        }
    }
}
