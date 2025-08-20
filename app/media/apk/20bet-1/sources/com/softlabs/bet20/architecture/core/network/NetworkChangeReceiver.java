package com.softlabs.bet20.architecture.core.network;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.architecture.core.view.utils.NetworkUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
/* compiled from: NetworkChangeReceiver.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0017R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver;", "Landroid/content/BroadcastReceiver;", "doReload", "", "(Ljava/lang/Boolean;)V", "getDoReload", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "errorIsShown", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver$OnNetworkStateChangeListener;", "getListener", "()Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver$OnNetworkStateChangeListener;", "setListener", "(Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver$OnNetworkStateChangeListener;)V", "onReceive", "", "p0", "Landroid/content/Context;", "p1", "Landroid/content/Intent;", "OnNetworkStateChangeListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkChangeReceiver extends BroadcastReceiver {
    public static final int $stable = 8;
    private final Boolean doReload;
    private boolean errorIsShown;
    private OnNetworkStateChangeListener listener;

    /* compiled from: NetworkChangeReceiver.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver$OnNetworkStateChangeListener;", "", "onHideMessage", "", "onReloadRequested", "onShowMessage", "isNetworkError", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnNetworkStateChangeListener {
        void onHideMessage();

        void onReloadRequested();

        void onShowMessage(boolean z);
    }

    public NetworkChangeReceiver() {
        this(null, 1, null);
    }

    public NetworkChangeReceiver(Boolean bool) {
        this.doReload = bool;
    }

    public /* synthetic */ NetworkChangeReceiver(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : bool);
    }

    public final Boolean getDoReload() {
        return this.doReload;
    }

    public final OnNetworkStateChangeListener getListener() {
        return this.listener;
    }

    public final void setListener(OnNetworkStateChangeListener onNetworkStateChangeListener) {
        this.listener = onNetworkStateChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context p0, Intent intent) {
        OnNetworkStateChangeListener onNetworkStateChangeListener;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        boolean z = runningAppProcessInfo.importance != 100;
        if (!NetworkUtil.INSTANCE.isInternetAvailable(p0) && !z) {
            this.errorIsShown = true;
            OnNetworkStateChangeListener onNetworkStateChangeListener2 = this.listener;
            if (onNetworkStateChangeListener2 != null) {
                onNetworkStateChangeListener2.onShowMessage(true);
            }
        } else if (!this.errorIsShown || z) {
        } else {
            this.errorIsShown = false;
            OnNetworkStateChangeListener onNetworkStateChangeListener3 = this.listener;
            if (onNetworkStateChangeListener3 != null) {
                onNetworkStateChangeListener3.onShowMessage(false);
            }
            if (Intrinsics.areEqual((Object) this.doReload, (Object) true) && (onNetworkStateChangeListener = this.listener) != null) {
                onNetworkStateChangeListener.onReloadRequested();
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new NetworkChangeReceiver$onReceive$1(this, null), 3, null);
        }
    }
}
