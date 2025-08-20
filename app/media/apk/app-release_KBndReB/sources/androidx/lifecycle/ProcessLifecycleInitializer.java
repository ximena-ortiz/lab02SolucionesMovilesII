package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements G.b {
    @Override // G.b
    public final List a() {
        return k2.o.f5324a;
    }

    @Override // G.b
    public final Object b(Context context) {
        kotlin.jvm.internal.i.e(context, "context");
        G.a c3 = G.a.c(context);
        kotlin.jvm.internal.i.d(c3, "getInstance(context)");
        if (c3.f608b.contains(ProcessLifecycleInitializer.class)) {
            if (!o.f3403a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0338n());
            }
            D d = D.f3364i;
            d.getClass();
            d.f3368e = new Handler();
            d.f3369f.e(EnumC0335k.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C(d));
            return d;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
