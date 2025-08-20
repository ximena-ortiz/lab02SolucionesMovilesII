package N0;

import B2.x0;
import android.app.Application;
import android.content.Context;
import android.os.HandlerThread;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0417d;
import com.google.android.gms.internal.p002firebaseauthapi.zze;
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public volatile int f1197a;

    /* renamed from: b  reason: collision with root package name */
    public final C0078j f1198b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f1199c;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, N0.j] */
    public y(J0.h hVar) {
        hVar.a();
        Context context = hVar.f762a;
        ?? obj = new Object();
        C0078j.f1166f.e("Initializing TokenRefresher", new Object[0]);
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        obj.d = new zze(handlerThread.getLooper());
        hVar.a();
        obj.f1170e = new x0((C0078j) obj, hVar.f763b);
        obj.f1169c = 300000L;
        this.f1199c = false;
        this.f1197a = 0;
        this.f1198b = obj;
        ComponentCallbacks2C0417d.b((Application) context.getApplicationContext());
        ComponentCallbacks2C0417d.f4006e.a(new x(this));
    }

    public final void a(int i3) {
        if (i3 > 0 && this.f1197a == 0) {
            this.f1197a = i3;
            if (this.f1197a > 0 && !this.f1199c) {
                this.f1198b.a();
            }
        } else if (i3 == 0 && this.f1197a != 0) {
            C0078j c0078j = this.f1198b;
            c0078j.d.removeCallbacks(c0078j.f1170e);
        }
        this.f1197a = i3;
    }
}
