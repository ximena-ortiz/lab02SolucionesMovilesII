package com.softlabs.network.model.response.market;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MarketDescription.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/market/MarketDescription;", "", "id", "", "name", "", "marketGroups", "", "Lcom/softlabs/network/model/response/market/MarketDescription$MarketGroup;", "(ILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getMarketGroups", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "MarketGroup", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketDescription {
    private final int id;
    private final List<MarketGroup> marketGroups;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketDescription copy$default(MarketDescription marketDescription, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = marketDescription.id;
        }
        if ((i2 & 2) != 0) {
            str = marketDescription.name;
        }
        if ((i2 & 4) != 0) {
            list = marketDescription.marketGroups;
        }
        return marketDescription.copy(i, str, list);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<MarketGroup> component3() {
        return this.marketGroups;
    }

    public final MarketDescription copy(int i, String name, List<MarketGroup> marketGroups) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(marketGroups, "marketGroups");
        return new MarketDescription(i, name, marketGroups);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MarketDescription) {
            MarketDescription marketDescription = (MarketDescription) obj;
            return this.id == marketDescription.id && Intrinsics.areEqual(this.name, marketDescription.name) && Intrinsics.areEqual(this.marketGroups, marketDescription.marketGroups);
        }
        return false;
    }

    public int hashCode() {
        return (((this.id * 31) + this.name.hashCode()) * 31) + this.marketGroups.hashCode();
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        List<MarketGroup> list = this.marketGroups;
        return "MarketDescription(id=" + i + ", name=" + str + ", marketGroups=" + list + ")";
    }

    public MarketDescription(int i, String name, List<MarketGroup> marketGroups) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(marketGroups, "marketGroups");
        this.id = i;
        this.name = name;
        this.marketGroups = marketGroups;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<MarketGroup> getMarketGroups() {
        return this.marketGroups;
    }

    /* compiled from: MarketDescription.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/softlabs/network/model/response/market/MarketDescription$MarketGroup;", "", "isMain", "", "(I)V", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class MarketGroup {
        private final int isMain;

        public static /* synthetic */ MarketGroup copy$default(MarketGroup marketGroup, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = marketGroup.isMain;
            }
            return marketGroup.copy(i);
        }

        public final int component1() {
            return this.isMain;
        }

        public final MarketGroup copy(int i) {
            return new MarketGroup(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MarketGroup) && this.isMain == ((MarketGroup) obj).isMain;
        }

        public int hashCode() {
            return this.isMain;
        }

        public String toString() {
            int i = this.isMain;
            return "MarketGroup(isMain=" + i + ")";
        }

        public MarketGroup(int i) {
            this.isMain = i;
        }

        public final int isMain() {
            return this.isMain;
        }
    }
}
