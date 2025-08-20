package Z1;

import L1.m;
import android.net.ConnectivityManager;
import android.net.Network;
/* loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2679b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f2678a = i3;
        this.f2679b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.f2678a) {
            case 0:
                ((c) this.f2679b).d.t();
                return;
            default:
                ((m) this.f2679b).t(true);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z3) {
        switch (this.f2678a) {
            case 0:
                if (!z3) {
                    ((c) this.f2679b).d.t();
                    return;
                }
                return;
            default:
                super.onBlockedStatusChanged(network, z3);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.f2678a) {
            case 1:
                ((m) this.f2679b).t(false);
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
