package com.softlabs.bet20.architecture.features.bet_duration.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.request.bet_duration.BetDurationBetType;
import com.softlabs.network.model.response.coupon.CouponBet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CreateBetDurationMetricUseCase.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_duration/domain/BetDurationDTO;", "", "time", "", "bets", "", "Lcom/softlabs/network/model/response/coupon/CouponBet;", "betType", "Lcom/softlabs/network/model/request/bet_duration/BetDurationBetType;", "sportIds", "", "(JLjava/util/List;Lcom/softlabs/network/model/request/bet_duration/BetDurationBetType;Ljava/lang/String;)V", "getBetType", "()Lcom/softlabs/network/model/request/bet_duration/BetDurationBetType;", "getBets", "()Ljava/util/List;", "getSportIds", "()Ljava/lang/String;", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetDurationDTO {
    public static final int $stable = 8;
    private final BetDurationBetType betType;
    private final List<CouponBet> bets;
    private final String sportIds;
    private final long time;

    public static /* synthetic */ BetDurationDTO copy$default(BetDurationDTO betDurationDTO, long j, List list, BetDurationBetType betDurationBetType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = betDurationDTO.time;
        }
        long j2 = j;
        List<CouponBet> list2 = list;
        if ((i & 2) != 0) {
            list2 = betDurationDTO.bets;
        }
        List list3 = list2;
        if ((i & 4) != 0) {
            betDurationBetType = betDurationDTO.betType;
        }
        BetDurationBetType betDurationBetType2 = betDurationBetType;
        if ((i & 8) != 0) {
            str = betDurationDTO.sportIds;
        }
        return betDurationDTO.copy(j2, list3, betDurationBetType2, str);
    }

    public final long component1() {
        return this.time;
    }

    public final List<CouponBet> component2() {
        return this.bets;
    }

    public final BetDurationBetType component3() {
        return this.betType;
    }

    public final String component4() {
        return this.sportIds;
    }

    public final BetDurationDTO copy(long j, List<CouponBet> list, BetDurationBetType betType, String sportIds) {
        Intrinsics.checkNotNullParameter(betType, "betType");
        Intrinsics.checkNotNullParameter(sportIds, "sportIds");
        return new BetDurationDTO(j, list, betType, sportIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetDurationDTO) {
            BetDurationDTO betDurationDTO = (BetDurationDTO) obj;
            return this.time == betDurationDTO.time && Intrinsics.areEqual(this.bets, betDurationDTO.bets) && this.betType == betDurationDTO.betType && Intrinsics.areEqual(this.sportIds, betDurationDTO.sportIds);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.time) * 31;
        List<CouponBet> list = this.bets;
        return ((((m + (list == null ? 0 : list.hashCode())) * 31) + this.betType.hashCode()) * 31) + this.sportIds.hashCode();
    }

    public String toString() {
        long j = this.time;
        List<CouponBet> list = this.bets;
        BetDurationBetType betDurationBetType = this.betType;
        String str = this.sportIds;
        return "BetDurationDTO(time=" + j + ", bets=" + list + ", betType=" + betDurationBetType + ", sportIds=" + str + ")";
    }

    public BetDurationDTO(long j, List<CouponBet> list, BetDurationBetType betType, String sportIds) {
        Intrinsics.checkNotNullParameter(betType, "betType");
        Intrinsics.checkNotNullParameter(sportIds, "sportIds");
        this.time = j;
        this.bets = list;
        this.betType = betType;
        this.sportIds = sportIds;
    }

    public final long getTime() {
        return this.time;
    }

    public final List<CouponBet> getBets() {
        return this.bets;
    }

    public final BetDurationBetType getBetType() {
        return this.betType;
    }

    public final String getSportIds() {
        return this.sportIds;
    }
}
