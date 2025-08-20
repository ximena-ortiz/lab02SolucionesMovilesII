package com.softlabs.bet20.architecture.core.network;

import android.content.Context;
import android.content.IntentFilter;
import com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: NetworkChangeReceiverRegisteringImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiverRegisteringImpl;", "Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiverRegistering;", "applicationContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "intentFilter", "Landroid/content/IntentFilter;", "getIntentFilter", "()Landroid/content/IntentFilter;", "isNetworkNotDisabled", "", "()Z", "setNetworkNotDisabled", "(Z)V", "isRegisteredReceiver", "receiver", "Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver;", "getReceiver", "()Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiver;", "registerReceiver", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkChangeReceiverRegisteringImpl extends NetworkChangeReceiverRegistering {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final IntentFilter intentFilter;
    private boolean isNetworkNotDisabled;
    private boolean isRegisteredReceiver;
    private final NetworkChangeReceiver receiver;

    public NetworkChangeReceiverRegisteringImpl(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.receiver = new NetworkChangeReceiver(null, 1, null);
        this.isNetworkNotDisabled = true;
    }

    public final IntentFilter getIntentFilter() {
        return this.intentFilter;
    }

    public final NetworkChangeReceiver getReceiver() {
        return this.receiver;
    }

    @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiverRegistering
    public boolean isNetworkNotDisabled() {
        return this.isNetworkNotDisabled;
    }

    @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiverRegistering
    public void setNetworkNotDisabled(boolean z) {
        this.isNetworkNotDisabled = z;
    }

    @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiverRegistering
    public void registerReceiver() {
        if (this.isRegisteredReceiver) {
            return;
        }
        this.applicationContext.registerReceiver(this.receiver, this.intentFilter);
        this.receiver.setListener(new NetworkChangeReceiver.OnNetworkStateChangeListener() { // from class: com.softlabs.bet20.architecture.core.network.NetworkChangeReceiverRegisteringImpl$registerReceiver$1
            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onHideMessage() {
            }

            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onReloadRequested() {
            }

            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onShowMessage(boolean z) {
                NetworkChangeReceiverRegisteringImpl.this.setNetworkNotDisabled(!z);
            }
        });
    }
}
