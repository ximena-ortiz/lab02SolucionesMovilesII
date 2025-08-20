package g;

import a.AbstractC0221a;
import android.os.Looper;
/* renamed from: g.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0563a extends AbstractC0221a {

    /* renamed from: b  reason: collision with root package name */
    public static volatile C0563a f4793b;

    /* renamed from: a  reason: collision with root package name */
    public final c f4794a = new c();

    public static C0563a M() {
        if (f4793b != null) {
            return f4793b;
        }
        synchronized (C0563a.class) {
            try {
                if (f4793b == null) {
                    f4793b = new C0563a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4793b;
    }

    public final void N(Runnable runnable) {
        c cVar = this.f4794a;
        if (cVar.f4797c == null) {
            synchronized (cVar.f4795a) {
                try {
                    if (cVar.f4797c == null) {
                        cVar.f4797c = c.M(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        cVar.f4797c.post(runnable);
    }
}
