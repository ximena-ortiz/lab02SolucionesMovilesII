package Z1;

import B2.x0;
import Y1.AbstractC0201f;
import Y1.C0199d;
import Y1.EnumC0207l;
import Y1.Q;
import Y1.d0;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Log;
import c1.RunnableC0398p;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class c extends Q {
    public final Q d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f2683e;

    /* renamed from: f  reason: collision with root package name */
    public final ConnectivityManager f2684f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2685g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public Runnable f2686h;

    public c(Q q3, Context context) {
        this.d = q3;
        this.f2683e = context;
        if (context != null) {
            this.f2684f = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                y();
                return;
            } catch (SecurityException e3) {
                Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e3);
                return;
            }
        }
        this.f2684f = null;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0201f n(d0 d0Var, C0199d c0199d) {
        return this.d.n(d0Var, c0199d);
    }

    @Override // Y1.Q
    public final boolean s(long j3, TimeUnit timeUnit) {
        return this.d.s(j3, timeUnit);
    }

    @Override // Y1.Q
    public final void t() {
        this.d.t();
    }

    @Override // Y1.Q
    public final EnumC0207l u() {
        return this.d.u();
    }

    @Override // Y1.Q
    public final void v(EnumC0207l enumC0207l, RunnableC0398p runnableC0398p) {
        this.d.v(enumC0207l, runnableC0398p);
    }

    @Override // Y1.Q
    public final Q w() {
        synchronized (this.f2685g) {
            try {
                Runnable runnable = this.f2686h;
                if (runnable != null) {
                    runnable.run();
                    this.f2686h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.d.w();
    }

    @Override // Y1.Q
    public final Q x() {
        synchronized (this.f2685g) {
            try {
                Runnable runnable = this.f2686h;
                if (runnable != null) {
                    runnable.run();
                    this.f2686h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.d.x();
    }

    public final void y() {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT >= 24 && (connectivityManager = this.f2684f) != null) {
            a aVar = new a(this, 0);
            connectivityManager.registerDefaultNetworkCallback(aVar);
            this.f2686h = new x0(7, this, aVar);
            return;
        }
        b bVar = new b(this, 0);
        this.f2683e.registerReceiver(bVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f2686h = new x0(8, this, bVar);
    }
}
