package Z1;

import L1.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
/* loaded from: classes.dex */
public final class b extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2680a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2681b = false;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2682c;

    public /* synthetic */ b(Object obj, int i3) {
        this.f2680a = i3;
        this.f2682c = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z3;
        switch (this.f2680a) {
            case 0:
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z4 = this.f2681b;
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f2681b = z3;
                if (z3 && !z4) {
                    ((c) this.f2682c).d.t();
                    return;
                }
                return;
            default:
                m mVar = (m) this.f2682c;
                boolean o3 = mVar.o();
                if (mVar.o() && !this.f2681b) {
                    mVar.t(true);
                } else if (!o3 && this.f2681b) {
                    mVar.t(false);
                }
                this.f2681b = o3;
                return;
        }
    }
}
