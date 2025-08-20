package n0;

import android.content.Context;
import d0.j;
/* renamed from: n0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0645b {

    /* renamed from: b  reason: collision with root package name */
    public static final C0645b f5462b;

    /* renamed from: a  reason: collision with root package name */
    public j f5463a;

    /* JADX WARN: Type inference failed for: r0v0, types: [n0.b, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f5463a = null;
        f5462b = obj;
    }

    public static j a(Context context) {
        j jVar;
        C0645b c0645b = f5462b;
        synchronized (c0645b) {
            try {
                if (c0645b.f5463a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c0645b.f5463a = new j(context, 17);
                }
                jVar = c0645b.f5463a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }
}
