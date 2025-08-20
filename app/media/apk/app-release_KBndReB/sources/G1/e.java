package G1;

import T0.U;
import W0.z;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public long f629a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f630b;

    /* renamed from: c  reason: collision with root package name */
    public Object f631c;
    public Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f632e;

    /* renamed from: f  reason: collision with root package name */
    public Object f633f;

    /* renamed from: g  reason: collision with root package name */
    public Future f634g;

    public void a(Context context, String[] strArr) {
        int i3;
        boolean z3;
        String str;
        ActivityManager.MemoryInfo memoryInfo;
        if (this.f630b) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (((U) this.f631c) != null) {
                try {
                    X1.a.d("FlutterLoader#ensureInitializationComplete");
                    d dVar = (d) this.f634g.get();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                    StringBuilder sb = new StringBuilder("--icu-native-lib-path=");
                    sb.append((String) ((E1.b) this.d).f506g);
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append("libflutter.so");
                    arrayList.add(sb.toString());
                    if (strArr != null) {
                        Collections.addAll(arrayList, strArr);
                    }
                    arrayList.add("--aot-shared-library-name=".concat((String) ((E1.b) this.d).f504b));
                    arrayList.add("--aot-shared-library-name=" + ((String) ((E1.b) this.d).f506g) + str2 + ((String) ((E1.b) this.d).f504b));
                    StringBuilder sb2 = new StringBuilder("--cache-dir-path=");
                    sb2.append(dVar.f628b);
                    arrayList.add(sb2.toString());
                    arrayList.add("--domain-network-policy=".concat((String) ((E1.b) this.d).d));
                    ((U) this.f631c).getClass();
                    Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                    if (bundle != null) {
                        i3 = bundle.getInt("io.flutter.embedding.android.OldGenHeapSize");
                    } else {
                        i3 = 0;
                    }
                    if (i3 == 0) {
                        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
                        i3 = (int) ((memoryInfo.totalMem / 1000000.0d) / 2.0d);
                    }
                    arrayList.add("--old-gen-heap-size=" + i3);
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                    arrayList.add("--prefetched-default-font-manager");
                    if (bundle != null) {
                        if (bundle.containsKey("io.flutter.embedding.android.EnableImpeller")) {
                            if (bundle.getBoolean("io.flutter.embedding.android.EnableImpeller")) {
                                arrayList.add("--enable-impeller=true");
                            } else {
                                arrayList.add("--enable-impeller=false");
                            }
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanValidation", false)) {
                            arrayList.add("--enable-vulkan-validation");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableOpenGLGPUTracing", false)) {
                            arrayList.add("--enable-opengl-gpu-tracing");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanGPUTracing", false)) {
                            arrayList.add("--enable-vulkan-gpu-tracing");
                        }
                        if (bundle.containsKey("io.flutter.embedding.android.DisableMergedPlatformUIThread") && bundle.getBoolean("io.flutter.embedding.android.DisableMergedPlatformUIThread")) {
                            arrayList.add("--no-enable-merged-platform-ui-thread");
                        }
                        if (bundle.getBoolean("io.flutter.embedding.android.EnableSurfaceControl", false)) {
                            arrayList.add("--enable-surface-control");
                        }
                        String string = bundle.getString("io.flutter.embedding.android.ImpellerBackend");
                        if (string != null) {
                            arrayList.add("--impeller-backend=".concat(string));
                        }
                    }
                    if (bundle == null) {
                        z3 = true;
                    } else {
                        z3 = bundle.getBoolean("io.flutter.embedding.android.LeakVM", true);
                    }
                    if (z3) {
                        str = "true";
                    } else {
                        str = "false";
                    }
                    arrayList.add("--leak-vm=".concat(str));
                    ((FlutterJNI) this.f632e).init(context, (String[]) arrayList.toArray(new String[0]), null, dVar.f627a, dVar.f628b, SystemClock.uptimeMillis() - this.f629a);
                    this.f630b = true;
                    Trace.endSection();
                    return;
                } catch (Exception e3) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e3);
                    throw new RuntimeException(e3);
                }
            }
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
    }

    public String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) ((E1.b) this.d).f505c);
        return z.h(sb, File.separator, str);
    }

    public void c(Context context) {
        U u = new U(3);
        if (((U) this.f631c) == null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                X1.a.d("FlutterLoader#startInitialization");
                try {
                    Context applicationContext = context.getApplicationContext();
                    this.f631c = u;
                    this.f629a = SystemClock.uptimeMillis();
                    this.d = a.a(applicationContext);
                    s a3 = s.a((DisplayManager) applicationContext.getSystemService("display"), (FlutterJNI) this.f632e);
                    a3.f5248b.setAsyncWaitForVsyncDelegate(a3.d);
                    this.f634g = ((ExecutorService) this.f633f).submit(new c(this, applicationContext));
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
    }
}
