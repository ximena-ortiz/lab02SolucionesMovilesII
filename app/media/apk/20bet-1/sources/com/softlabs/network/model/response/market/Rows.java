package com.softlabs.network.model.response.market;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Rows.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/market/Rows;", "", "rows", "", "", "Lcom/softlabs/network/model/response/market/Rows$Order;", "(Ljava/util/Map;)V", "getRows", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Order", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Rows {
    private final Map<Integer, Order> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Rows copy$default(Rows rows, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = rows.rows;
        }
        return rows.copy(map);
    }

    public final Map<Integer, Order> component1() {
        return this.rows;
    }

    public final Rows copy(Map<Integer, Order> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new Rows(rows);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Rows) && Intrinsics.areEqual(this.rows, ((Rows) obj).rows);
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        Map<Integer, Order> map = this.rows;
        return "Rows(rows=" + map + ")";
    }

    public Rows(Map<Integer, Order> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.rows = rows;
    }

    public final Map<Integer, Order> getRows() {
        return this.rows;
    }

    /* compiled from: Rows.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/market/Rows$Order;", "", FullLeagueRepositoryKt.RELATION_MARKET_ORDERS, "", "", "(Ljava/util/List;)V", "getMarketOrder", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Order {
        @SerializedName("markets")
        private final List<Integer> marketOrder;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Order copy$default(Order order, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = order.marketOrder;
            }
            return order.copy(list);
        }

        public final List<Integer> component1() {
            return this.marketOrder;
        }

        public final Order copy(List<Integer> marketOrder) {
            Intrinsics.checkNotNullParameter(marketOrder, "marketOrder");
            return new Order(marketOrder);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Order) && Intrinsics.areEqual(this.marketOrder, ((Order) obj).marketOrder);
        }

        public int hashCode() {
            return this.marketOrder.hashCode();
        }

        public String toString() {
            List<Integer> list = this.marketOrder;
            return "Order(marketOrder=" + list + ")";
        }

        public Order(List<Integer> marketOrder) {
            Intrinsics.checkNotNullParameter(marketOrder, "marketOrder");
            this.marketOrder = marketOrder;
        }

        public final List<Integer> getMarketOrder() {
            return this.marketOrder;
        }
    }
}
