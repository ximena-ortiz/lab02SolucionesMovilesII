package com.softlabs.bet20.architecture.core.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;
/* compiled from: NetworkManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "", "networkStateFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/Flow;", "setNetworkState", "", "newNetworkState", "NetworkState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface NetworkManager {
    Flow<NetworkState> getNetworkStateFlow();

    void setNetworkState(NetworkState networkState);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: NetworkManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "", "(Ljava/lang/String;I)V", "ACTIVE", "DEACTIVATED", "DEFAULT", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class NetworkState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NetworkState[] $VALUES;
        public static final NetworkState ACTIVE = new NetworkState("ACTIVE", 0);
        public static final NetworkState DEACTIVATED = new NetworkState("DEACTIVATED", 1);
        public static final NetworkState DEFAULT = new NetworkState("DEFAULT", 2);

        private static final /* synthetic */ NetworkState[] $values() {
            return new NetworkState[]{ACTIVE, DEACTIVATED, DEFAULT};
        }

        public static EnumEntries<NetworkState> getEntries() {
            return $ENTRIES;
        }

        public static NetworkState valueOf(String str) {
            return (NetworkState) Enum.valueOf(NetworkState.class, str);
        }

        public static NetworkState[] values() {
            return (NetworkState[]) $VALUES.clone();
        }

        private NetworkState(String str, int i) {
        }

        static {
            NetworkState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
