package com.softlabs.bet20.model.events;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SequenceGroupRow.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/model/events/SequenceGroupRow;", "", "groups", "", "", "markets", "", "(Ljava/util/List;Ljava/util/List;)V", "getGroups", "()Ljava/util/List;", "setGroups", "(Ljava/util/List;)V", "getMarkets", "setMarkets", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SequenceGroupRow {
    public static final int $stable = 8;
    private List<String> groups;
    private List<Long> markets;

    public SequenceGroupRow() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SequenceGroupRow copy$default(SequenceGroupRow sequenceGroupRow, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sequenceGroupRow.groups;
        }
        if ((i & 2) != 0) {
            list2 = sequenceGroupRow.markets;
        }
        return sequenceGroupRow.copy(list, list2);
    }

    public final List<String> component1() {
        return this.groups;
    }

    public final List<Long> component2() {
        return this.markets;
    }

    public final SequenceGroupRow copy(List<String> list, List<Long> list2) {
        return new SequenceGroupRow(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SequenceGroupRow) {
            SequenceGroupRow sequenceGroupRow = (SequenceGroupRow) obj;
            return Intrinsics.areEqual(this.groups, sequenceGroupRow.groups) && Intrinsics.areEqual(this.markets, sequenceGroupRow.markets);
        }
        return false;
    }

    public int hashCode() {
        List<String> list = this.groups;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.markets;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.groups;
        List<Long> list2 = this.markets;
        return "SequenceGroupRow(groups=" + list + ", markets=" + list2 + ")";
    }

    public SequenceGroupRow(List<String> list, List<Long> list2) {
        this.groups = list;
        this.markets = list2;
    }

    public /* synthetic */ SequenceGroupRow(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final List<Long> getMarkets() {
        return this.markets;
    }

    public final void setGroups(List<String> list) {
        this.groups = list;
    }

    public final void setMarkets(List<Long> list) {
        this.markets = list;
    }
}
