package com.softlabs.network.model.response.market;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MarketGroupRow.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/response/market/MarketGroupRow;", "", "name", "", "markets", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getMarkets", "()Ljava/util/List;", "setMarkets", "(Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketGroupRow {
    private List<Long> markets;
    private final String name;

    public MarketGroupRow() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketGroupRow copy$default(MarketGroupRow marketGroupRow, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = marketGroupRow.name;
        }
        if ((i & 2) != 0) {
            list = marketGroupRow.markets;
        }
        return marketGroupRow.copy(str, list);
    }

    public final String component1() {
        return this.name;
    }

    public final List<Long> component2() {
        return this.markets;
    }

    public final MarketGroupRow copy(String name, List<Long> markets) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markets, "markets");
        return new MarketGroupRow(name, markets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MarketGroupRow) {
            MarketGroupRow marketGroupRow = (MarketGroupRow) obj;
            return Intrinsics.areEqual(this.name, marketGroupRow.name) && Intrinsics.areEqual(this.markets, marketGroupRow.markets);
        }
        return false;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.markets.hashCode();
    }

    public String toString() {
        String str = this.name;
        List<Long> list = this.markets;
        return "MarketGroupRow(name=" + str + ", markets=" + list + ")";
    }

    public MarketGroupRow(String name, List<Long> markets) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markets, "markets");
        this.name = name;
        this.markets = markets;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ MarketGroupRow(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<Long> getMarkets() {
        return this.markets;
    }

    public final void setMarkets(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.markets = list;
    }
}
