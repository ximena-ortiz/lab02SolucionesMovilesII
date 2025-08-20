package O0;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements f1.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1214a;

    public /* synthetic */ f(int i3) {
        this.f1214a = i3;
    }

    @Override // f1.b
    public final Object get() {
        switch (this.f1214a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                n nVar = ExecutorsRegistrar.f4383a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i3 = Build.VERSION.SDK_INT;
                detectNetwork.detectResourceMismatches();
                if (i3 >= 26) {
                    detectNetwork.detectUnbufferedIo();
                }
                return new P0.g(Executors.newFixedThreadPool(4, new P0.a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                n nVar2 = ExecutorsRegistrar.f4383a;
                return new P0.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new P0.a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                n nVar3 = ExecutorsRegistrar.f4383a;
                return new P0.g(Executors.newCachedThreadPool(new P0.a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            default:
                n nVar4 = ExecutorsRegistrar.f4383a;
                return Executors.newSingleThreadScheduledExecutor(new P0.a("Firebase Scheduler", 0, null));
        }
    }
}
