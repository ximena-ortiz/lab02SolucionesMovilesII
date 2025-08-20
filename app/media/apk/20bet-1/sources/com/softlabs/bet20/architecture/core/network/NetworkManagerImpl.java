package com.softlabs.bet20.architecture.core.network;

import com.softlabs.bet20.architecture.core.network.NetworkManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
/* compiled from: NetworkManager.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManagerImpl;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "()V", "_networkStateFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "networkStateFlow", "Lkotlinx/coroutines/flow/Flow;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/Flow;", "setNetworkState", "", "newNetworkState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkManagerImpl implements NetworkManager {
    public static final int $stable = 8;
    private final MutableSharedFlow<NetworkManager.NetworkState> _networkStateFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 4, null);

    @Override // com.softlabs.bet20.architecture.core.network.NetworkManager
    public Flow<NetworkManager.NetworkState> getNetworkStateFlow() {
        return this._networkStateFlow;
    }

    @Override // com.softlabs.bet20.architecture.core.network.NetworkManager
    public void setNetworkState(NetworkManager.NetworkState newNetworkState) {
        Intrinsics.checkNotNullParameter(newNetworkState, "newNetworkState");
        this._networkStateFlow.tryEmit(newNetworkState);
    }
}
