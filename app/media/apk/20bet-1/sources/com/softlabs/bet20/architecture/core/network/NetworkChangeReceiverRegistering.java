package com.softlabs.bet20.architecture.core.network;

import kotlin.Metadata;
/* compiled from: NetworkChangeReceiverRegistering.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkChangeReceiverRegistering;", "", "()V", "isNetworkNotDisabled", "", "()Z", "setNetworkNotDisabled", "(Z)V", "registerReceiver", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class NetworkChangeReceiverRegistering {
    public static final int $stable = 8;
    private boolean isNetworkNotDisabled = true;

    public void registerReceiver() {
    }

    public boolean isNetworkNotDisabled() {
        return this.isNetworkNotDisabled;
    }

    public void setNetworkNotDisabled(boolean z) {
        this.isNetworkNotDisabled = z;
    }
}
