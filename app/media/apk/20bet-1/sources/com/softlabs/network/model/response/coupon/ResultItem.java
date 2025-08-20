package com.softlabs.network.model.response.coupon;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JX\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017¨\u0006("}, d2 = {"Lcom/softlabs/network/model/response/coupon/ResultItem;", "", GlobalKt.ARG_EVENT_ID, "", "matchStatusId", "", "team1Score", "team2Score", "periods", "", "Lcom/softlabs/network/model/response/coupon/PeriodItem;", "clock", "Lcom/softlabs/network/model/response/coupon/ClockItem;", "(IJLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/softlabs/network/model/response/coupon/ClockItem;)V", "getClock", "()Lcom/softlabs/network/model/response/coupon/ClockItem;", "getEventId", "()I", "getMatchStatusId", "()J", "getPeriods", "()Ljava/util/List;", "getTeam1Score", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTeam2Score", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IJLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lcom/softlabs/network/model/response/coupon/ClockItem;)Lcom/softlabs/network/model/response/coupon/ResultItem;", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ResultItem {
    private final ClockItem clock;
    private final int eventId;
    private final long matchStatusId;
    private final List<PeriodItem> periods;
    private final Integer team1Score;
    private final Integer team2Score;

    public static /* synthetic */ ResultItem copy$default(ResultItem resultItem, int i, long j, Integer num, Integer num2, List list, ClockItem clockItem, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = resultItem.eventId;
        }
        if ((i2 & 2) != 0) {
            j = resultItem.matchStatusId;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            num = resultItem.team1Score;
        }
        Integer num3 = num;
        if ((i2 & 8) != 0) {
            num2 = resultItem.team2Score;
        }
        Integer num4 = num2;
        List<PeriodItem> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = resultItem.periods;
        }
        List list3 = list2;
        if ((i2 & 32) != 0) {
            clockItem = resultItem.clock;
        }
        return resultItem.copy(i, j2, num3, num4, list3, clockItem);
    }

    public final int component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.matchStatusId;
    }

    public final Integer component3() {
        return this.team1Score;
    }

    public final Integer component4() {
        return this.team2Score;
    }

    public final List<PeriodItem> component5() {
        return this.periods;
    }

    public final ClockItem component6() {
        return this.clock;
    }

    public final ResultItem copy(int i, long j, Integer num, Integer num2, List<PeriodItem> list, ClockItem clockItem) {
        return new ResultItem(i, j, num, num2, list, clockItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResultItem) {
            ResultItem resultItem = (ResultItem) obj;
            return this.eventId == resultItem.eventId && this.matchStatusId == resultItem.matchStatusId && Intrinsics.areEqual(this.team1Score, resultItem.team1Score) && Intrinsics.areEqual(this.team2Score, resultItem.team2Score) && Intrinsics.areEqual(this.periods, resultItem.periods) && Intrinsics.areEqual(this.clock, resultItem.clock);
        }
        return false;
    }

    public int hashCode() {
        int m = ((this.eventId * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.matchStatusId)) * 31;
        Integer num = this.team1Score;
        int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.team2Score;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<PeriodItem> list = this.periods;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ClockItem clockItem = this.clock;
        return hashCode3 + (clockItem != null ? clockItem.hashCode() : 0);
    }

    public String toString() {
        int i = this.eventId;
        long j = this.matchStatusId;
        Integer num = this.team1Score;
        Integer num2 = this.team2Score;
        List<PeriodItem> list = this.periods;
        ClockItem clockItem = this.clock;
        return "ResultItem(eventId=" + i + ", matchStatusId=" + j + ", team1Score=" + num + ", team2Score=" + num2 + ", periods=" + list + ", clock=" + clockItem + ")";
    }

    public ResultItem(int i, long j, Integer num, Integer num2, List<PeriodItem> list, ClockItem clockItem) {
        this.eventId = i;
        this.matchStatusId = j;
        this.team1Score = num;
        this.team2Score = num2;
        this.periods = list;
        this.clock = clockItem;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final long getMatchStatusId() {
        return this.matchStatusId;
    }

    public final Integer getTeam1Score() {
        return this.team1Score;
    }

    public final Integer getTeam2Score() {
        return this.team2Score;
    }

    public final List<PeriodItem> getPeriods() {
        return this.periods;
    }

    public final ClockItem getClock() {
        return this.clock;
    }
}
