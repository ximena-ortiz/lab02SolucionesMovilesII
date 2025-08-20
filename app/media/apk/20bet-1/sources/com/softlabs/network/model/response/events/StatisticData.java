package com.softlabs.network.model.response.events;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StatisticData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/softlabs/network/model/response/events/StatisticData;", "", "corners", "Lcom/softlabs/network/model/response/events/MatchStatisticData;", "greenCards", "redCards", "yellowCards", "yellowRedCards", "(Lcom/softlabs/network/model/response/events/MatchStatisticData;Lcom/softlabs/network/model/response/events/MatchStatisticData;Lcom/softlabs/network/model/response/events/MatchStatisticData;Lcom/softlabs/network/model/response/events/MatchStatisticData;Lcom/softlabs/network/model/response/events/MatchStatisticData;)V", "getCorners", "()Lcom/softlabs/network/model/response/events/MatchStatisticData;", "getGreenCards", "getRedCards", "getYellowCards", "getYellowRedCards", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StatisticData {
    private final MatchStatisticData corners;
    private final MatchStatisticData greenCards;
    private final MatchStatisticData redCards;
    private final MatchStatisticData yellowCards;
    private final MatchStatisticData yellowRedCards;

    public static /* synthetic */ StatisticData copy$default(StatisticData statisticData, MatchStatisticData matchStatisticData, MatchStatisticData matchStatisticData2, MatchStatisticData matchStatisticData3, MatchStatisticData matchStatisticData4, MatchStatisticData matchStatisticData5, int i, Object obj) {
        if ((i & 1) != 0) {
            matchStatisticData = statisticData.corners;
        }
        if ((i & 2) != 0) {
            matchStatisticData2 = statisticData.greenCards;
        }
        MatchStatisticData matchStatisticData6 = matchStatisticData2;
        if ((i & 4) != 0) {
            matchStatisticData3 = statisticData.redCards;
        }
        MatchStatisticData matchStatisticData7 = matchStatisticData3;
        if ((i & 8) != 0) {
            matchStatisticData4 = statisticData.yellowCards;
        }
        MatchStatisticData matchStatisticData8 = matchStatisticData4;
        if ((i & 16) != 0) {
            matchStatisticData5 = statisticData.yellowRedCards;
        }
        return statisticData.copy(matchStatisticData, matchStatisticData6, matchStatisticData7, matchStatisticData8, matchStatisticData5);
    }

    public final MatchStatisticData component1() {
        return this.corners;
    }

    public final MatchStatisticData component2() {
        return this.greenCards;
    }

    public final MatchStatisticData component3() {
        return this.redCards;
    }

    public final MatchStatisticData component4() {
        return this.yellowCards;
    }

    public final MatchStatisticData component5() {
        return this.yellowRedCards;
    }

    public final StatisticData copy(MatchStatisticData matchStatisticData, MatchStatisticData matchStatisticData2, MatchStatisticData matchStatisticData3, MatchStatisticData matchStatisticData4, MatchStatisticData matchStatisticData5) {
        return new StatisticData(matchStatisticData, matchStatisticData2, matchStatisticData3, matchStatisticData4, matchStatisticData5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StatisticData) {
            StatisticData statisticData = (StatisticData) obj;
            return Intrinsics.areEqual(this.corners, statisticData.corners) && Intrinsics.areEqual(this.greenCards, statisticData.greenCards) && Intrinsics.areEqual(this.redCards, statisticData.redCards) && Intrinsics.areEqual(this.yellowCards, statisticData.yellowCards) && Intrinsics.areEqual(this.yellowRedCards, statisticData.yellowRedCards);
        }
        return false;
    }

    public int hashCode() {
        MatchStatisticData matchStatisticData = this.corners;
        int hashCode = (matchStatisticData == null ? 0 : matchStatisticData.hashCode()) * 31;
        MatchStatisticData matchStatisticData2 = this.greenCards;
        int hashCode2 = (hashCode + (matchStatisticData2 == null ? 0 : matchStatisticData2.hashCode())) * 31;
        MatchStatisticData matchStatisticData3 = this.redCards;
        int hashCode3 = (hashCode2 + (matchStatisticData3 == null ? 0 : matchStatisticData3.hashCode())) * 31;
        MatchStatisticData matchStatisticData4 = this.yellowCards;
        int hashCode4 = (hashCode3 + (matchStatisticData4 == null ? 0 : matchStatisticData4.hashCode())) * 31;
        MatchStatisticData matchStatisticData5 = this.yellowRedCards;
        return hashCode4 + (matchStatisticData5 != null ? matchStatisticData5.hashCode() : 0);
    }

    public String toString() {
        MatchStatisticData matchStatisticData = this.corners;
        MatchStatisticData matchStatisticData2 = this.greenCards;
        MatchStatisticData matchStatisticData3 = this.redCards;
        MatchStatisticData matchStatisticData4 = this.yellowCards;
        MatchStatisticData matchStatisticData5 = this.yellowRedCards;
        return "StatisticData(corners=" + matchStatisticData + ", greenCards=" + matchStatisticData2 + ", redCards=" + matchStatisticData3 + ", yellowCards=" + matchStatisticData4 + ", yellowRedCards=" + matchStatisticData5 + ")";
    }

    public StatisticData(MatchStatisticData matchStatisticData, MatchStatisticData matchStatisticData2, MatchStatisticData matchStatisticData3, MatchStatisticData matchStatisticData4, MatchStatisticData matchStatisticData5) {
        this.corners = matchStatisticData;
        this.greenCards = matchStatisticData2;
        this.redCards = matchStatisticData3;
        this.yellowCards = matchStatisticData4;
        this.yellowRedCards = matchStatisticData5;
    }

    public final MatchStatisticData getCorners() {
        return this.corners;
    }

    public final MatchStatisticData getGreenCards() {
        return this.greenCards;
    }

    public final MatchStatisticData getRedCards() {
        return this.redCards;
    }

    public final MatchStatisticData getYellowCards() {
        return this.yellowCards;
    }

    public final MatchStatisticData getYellowRedCards() {
        return this.yellowRedCards;
    }
}
