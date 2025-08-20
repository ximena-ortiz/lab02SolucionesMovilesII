package Q1;

import M0.AbstractC0065o;
import a.AbstractC0221a;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
/* renamed from: Q1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0086c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1406a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ J0.h f1407b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1408c;

    public /* synthetic */ RunnableC0086c(J0.h hVar, TaskCompletionSource taskCompletionSource, int i3) {
        this.f1406a = i3;
        this.f1407b = hVar;
        this.f1408c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M w3;
        J0.h hVar = this.f1407b;
        TaskCompletionSource taskCompletionSource = this.f1408c;
        switch (this.f1406a) {
            case 0:
                HashMap hashMap = C0087d.f1409i;
                try {
                    HashMap hashMap2 = new HashMap();
                    FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(hVar);
                    AbstractC0065o abstractC0065o = firebaseAuth.f4357f;
                    String a3 = firebaseAuth.a();
                    if (abstractC0065o == null) {
                        w3 = null;
                    } else {
                        w3 = AbstractC0221a.w(abstractC0065o);
                    }
                    if (a3 != null) {
                        hashMap2.put("APP_LANGUAGE_CODE", a3);
                    }
                    if (w3 != null) {
                        hashMap2.put("APP_CURRENT_USER", AbstractC0221a.r(w3));
                    }
                    taskCompletionSource.setResult(hashMap2);
                    return;
                } catch (Exception e3) {
                    taskCompletionSource.setException(e3);
                    return;
                }
            default:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(hVar, taskCompletionSource);
                return;
        }
    }
}
