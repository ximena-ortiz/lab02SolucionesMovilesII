package E;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import i2.C0583c;
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final j.i f477a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f478b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static C0583c f479c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return l.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i2.c] */
    public static C0583c b() {
        ?? obj = new Object();
        f479c = obj;
        j.i iVar = f477a;
        iVar.getClass();
        if (j.h.f5264f.g(iVar, null, obj)) {
            j.h.c(iVar);
        }
        return f479c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:79)(1:18)|19|(1:78)(1:23)|24|25|26|(2:64|65)(1:28)|29|(8:36|(1:40)|(1:59)(1:47)|48|(2:55|56)|52|53|54)|(1:63)|(1:40)|(1:42)|59|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009d, code lost:
        r4 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E.n.c(android.content.Context, boolean):void");
    }
}
