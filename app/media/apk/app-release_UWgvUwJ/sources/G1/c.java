package G1;

import a.AbstractC0221a;
import android.content.Context;
import android.os.Trace;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public final class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f625a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f626b;

    public c(e eVar, Context context) {
        this.f626b = eVar;
        this.f625a = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        Context context = this.f625a;
        e eVar = this.f626b;
        X1.a.d("FlutterLoader initTask");
        try {
            eVar.getClass();
            FlutterJNI flutterJNI = (FlutterJNI) eVar.f632e;
            try {
                flutterJNI.loadLibrary(context);
                flutterJNI.updateRefreshRate();
                ((ExecutorService) eVar.f633f).execute(new b(this, 0));
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    filesDir = new File(AbstractC0221a.l(context), "files");
                }
                String path = filesDir.getPath();
                File codeCacheDir = context.getCodeCacheDir();
                if (codeCacheDir == null) {
                    codeCacheDir = context.getCacheDir();
                }
                if (codeCacheDir == null) {
                    codeCacheDir = new File(AbstractC0221a.l(context), "cache");
                }
                String path2 = codeCacheDir.getPath();
                File dir = context.getDir("flutter", 0);
                if (dir == null) {
                    dir = new File(AbstractC0221a.l(context), "app_flutter");
                }
                dir.getPath();
                d dVar = new d(path, path2);
                Trace.endSection();
                return dVar;
            } catch (UnsatisfiedLinkError e3) {
                if (!e3.toString().contains("couldn't find \"libflutter.so\"") && !e3.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                    throw e3;
                }
                String property = System.getProperty("os.arch");
                File file = new File((String) ((E1.b) eVar.d).f506g);
                String[] list = file.list();
                StringBuilder sb = new StringBuilder("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                sb.append(property);
                sb.append(", and the native libraries directory (with path ");
                sb.append(file.getAbsolutePath());
                sb.append(") ");
                if (file.exists()) {
                    str = "contains the following files: " + Arrays.toString(list);
                } else {
                    str = "does not exist.";
                }
                sb.append(str);
                throw new UnsupportedOperationException(sb.toString(), e3);
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
