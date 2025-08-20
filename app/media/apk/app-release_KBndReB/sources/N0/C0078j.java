package N0;

import B2.x0;
import com.google.android.gms.internal.p002firebaseauthapi.zze;
import h0.C0573a;
/* renamed from: N0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0078j {

    /* renamed from: f  reason: collision with root package name */
    public static final C0573a f1166f = new C0573a("TokenRefresher", "FirebaseAuth:");

    /* renamed from: a  reason: collision with root package name */
    public volatile long f1167a;

    /* renamed from: b  reason: collision with root package name */
    public volatile long f1168b;

    /* renamed from: c  reason: collision with root package name */
    public long f1169c;
    public zze d;

    /* renamed from: e  reason: collision with root package name */
    public x0 f1170e;

    public final void a() {
        C0573a c0573a = f1166f;
        long j3 = this.f1167a - this.f1169c;
        c0573a.e("Scheduling refresh for " + j3, new Object[0]);
        this.d.removeCallbacks(this.f1170e);
        this.f1168b = Math.max((this.f1167a - System.currentTimeMillis()) - this.f1169c, 0L) / 1000;
        this.d.postDelayed(this.f1170e, this.f1168b * 1000);
    }
}
