package com.softlabs.bet20.model.events;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.network.model.response.AttributesPayload;
import com.softlabs.network.model.response.coupon.CouponBetItem;
import com.softlabs.network.model.response.market.Market;
import com.softlabs.network.model.response.sport_status.SportStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Payload.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u001e\u001a\u00020\u0012\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007¢\u0006\u0002\u0010!J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00101J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010H\u001a\u00020\u0012HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010J\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010K\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0012HÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020 0\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010V\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u008e\u0002\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00122\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007HÆ\u0001¢\u0006\u0002\u0010YJ\u0013\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\u0012HÖ\u0001J\t\u0010^\u001a\u00020\u000eHÖ\u0001R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u001e\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0018\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u00104R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b;\u0010)R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00106R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010*\u001a\u0004\b>\u0010)R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00102\u001a\u0004\b?\u00101R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006_"}, d2 = {"Lcom/softlabs/bet20/model/events/Payload;", "", "id", "", GlobalKt.ARG_EVENT_ID, "messageId", "markets", "", "Lcom/softlabs/network/model/response/market/Market;", "status", "Lcom/softlabs/network/model/response/sport_status/SportStatus;", "marketId", "outcomeId", "specifiers", "", "attributes", "Lcom/softlabs/network/model/response/AttributesPayload;", "rejectCode", "", "betItems", "Lcom/softlabs/network/model/response/coupon/CouponBetItem;", "link", "alternativeStake", "", "eventType", MyBetsFragment.ARG_BET_ID, "amount", "errorCode", "lang", "errorMessage", "couponId", "bets", "Lcom/softlabs/bet20/model/events/PayloadBets;", "(JJJLjava/util/List;Lcom/softlabs/network/model/response/sport_status/SportStatus;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/softlabs/network/model/response/AttributesPayload;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;ILjava/lang/Long;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getAlternativeStake", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getAmount", "getAttributes", "()Lcom/softlabs/network/model/response/AttributesPayload;", "getBetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBetItems", "()Ljava/util/List;", "getBets", "getCouponId", "()I", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorMessage", "()Ljava/lang/String;", "getEventId", "()J", "getEventType", "getId", "getLang", "getLink", "getMarketId", "getMarkets", "getMessageId", "getOutcomeId", "getRejectCode", "getSpecifiers", "getStatus", "()Lcom/softlabs/network/model/response/sport_status/SportStatus;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJJLjava/util/List;Lcom/softlabs/network/model/response/sport_status/SportStatus;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/softlabs/network/model/response/AttributesPayload;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;ILjava/lang/Long;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Lcom/softlabs/bet20/model/events/Payload;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Payload {
    public static final int $stable = 8;
    private final Float alternativeStake;
    private final Float amount;
    private final AttributesPayload attributes;
    private final Long betId;
    private final List<CouponBetItem> betItems;
    private final List<PayloadBets> bets;
    private final int couponId;
    private final Integer errorCode;
    private final String errorMessage;
    private final long eventId;
    private final int eventType;
    private final long id;
    private final String lang;
    private final String link;
    private final Long marketId;
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private final List<Market> markets;
    private final long messageId;
    private final Long outcomeId;
    private final Integer rejectCode;
    private final String specifiers;
    private final SportStatus status;

    public final long component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.rejectCode;
    }

    public final List<CouponBetItem> component11() {
        return this.betItems;
    }

    public final String component12() {
        return this.link;
    }

    public final Float component13() {
        return this.alternativeStake;
    }

    public final int component14() {
        return this.eventType;
    }

    public final Long component15() {
        return this.betId;
    }

    public final Float component16() {
        return this.amount;
    }

    public final Integer component17() {
        return this.errorCode;
    }

    public final String component18() {
        return this.lang;
    }

    public final String component19() {
        return this.errorMessage;
    }

    public final long component2() {
        return this.eventId;
    }

    public final int component20() {
        return this.couponId;
    }

    public final List<PayloadBets> component21() {
        return this.bets;
    }

    public final long component3() {
        return this.messageId;
    }

    public final List<Market> component4() {
        return this.markets;
    }

    public final SportStatus component5() {
        return this.status;
    }

    public final Long component6() {
        return this.marketId;
    }

    public final Long component7() {
        return this.outcomeId;
    }

    public final String component8() {
        return this.specifiers;
    }

    public final AttributesPayload component9() {
        return this.attributes;
    }

    public final Payload copy(long j, long j2, long j3, List<Market> markets, SportStatus sportStatus, Long l, Long l2, String str, AttributesPayload attributesPayload, Integer num, List<CouponBetItem> list, String str2, Float f, int i, Long l3, Float f2, Integer num2, String str3, String str4, int i2, List<PayloadBets> bets) {
        Intrinsics.checkNotNullParameter(markets, "markets");
        Intrinsics.checkNotNullParameter(bets, "bets");
        return new Payload(j, j2, j3, markets, sportStatus, l, l2, str, attributesPayload, num, list, str2, f, i, l3, f2, num2, str3, str4, i2, bets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Payload) {
            Payload payload = (Payload) obj;
            return this.id == payload.id && this.eventId == payload.eventId && this.messageId == payload.messageId && Intrinsics.areEqual(this.markets, payload.markets) && Intrinsics.areEqual(this.status, payload.status) && Intrinsics.areEqual(this.marketId, payload.marketId) && Intrinsics.areEqual(this.outcomeId, payload.outcomeId) && Intrinsics.areEqual(this.specifiers, payload.specifiers) && Intrinsics.areEqual(this.attributes, payload.attributes) && Intrinsics.areEqual(this.rejectCode, payload.rejectCode) && Intrinsics.areEqual(this.betItems, payload.betItems) && Intrinsics.areEqual(this.link, payload.link) && Intrinsics.areEqual((Object) this.alternativeStake, (Object) payload.alternativeStake) && this.eventType == payload.eventType && Intrinsics.areEqual(this.betId, payload.betId) && Intrinsics.areEqual((Object) this.amount, (Object) payload.amount) && Intrinsics.areEqual(this.errorCode, payload.errorCode) && Intrinsics.areEqual(this.lang, payload.lang) && Intrinsics.areEqual(this.errorMessage, payload.errorMessage) && this.couponId == payload.couponId && Intrinsics.areEqual(this.bets, payload.bets);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.messageId)) * 31) + this.markets.hashCode()) * 31;
        SportStatus sportStatus = this.status;
        int hashCode = (m + (sportStatus == null ? 0 : sportStatus.hashCode())) * 31;
        Long l = this.marketId;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.outcomeId;
        int hashCode3 = (hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.specifiers;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        AttributesPayload attributesPayload = this.attributes;
        int hashCode5 = (hashCode4 + (attributesPayload == null ? 0 : attributesPayload.hashCode())) * 31;
        Integer num = this.rejectCode;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        List<CouponBetItem> list = this.betItems;
        int hashCode7 = (hashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.link;
        int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.alternativeStake;
        int hashCode9 = (((hashCode8 + (f == null ? 0 : f.hashCode())) * 31) + this.eventType) * 31;
        Long l3 = this.betId;
        int hashCode10 = (hashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Float f2 = this.amount;
        int hashCode11 = (hashCode10 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num2 = this.errorCode;
        int hashCode12 = (hashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.lang;
        int hashCode13 = (hashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorMessage;
        return ((((hashCode13 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.couponId) * 31) + this.bets.hashCode();
    }

    public String toString() {
        long j = this.id;
        long j2 = this.eventId;
        long j3 = this.messageId;
        List<Market> list = this.markets;
        SportStatus sportStatus = this.status;
        Long l = this.marketId;
        Long l2 = this.outcomeId;
        String str = this.specifiers;
        AttributesPayload attributesPayload = this.attributes;
        Integer num = this.rejectCode;
        List<CouponBetItem> list2 = this.betItems;
        String str2 = this.link;
        Float f = this.alternativeStake;
        int i = this.eventType;
        Long l3 = this.betId;
        Float f2 = this.amount;
        Integer num2 = this.errorCode;
        String str3 = this.lang;
        String str4 = this.errorMessage;
        int i2 = this.couponId;
        List<PayloadBets> list3 = this.bets;
        return "Payload(id=" + j + ", eventId=" + j2 + ", messageId=" + j3 + ", markets=" + list + ", status=" + sportStatus + ", marketId=" + l + ", outcomeId=" + l2 + ", specifiers=" + str + ", attributes=" + attributesPayload + ", rejectCode=" + num + ", betItems=" + list2 + ", link=" + str2 + ", alternativeStake=" + f + ", eventType=" + i + ", betId=" + l3 + ", amount=" + f2 + ", errorCode=" + num2 + ", lang=" + str3 + ", errorMessage=" + str4 + ", couponId=" + i2 + ", bets=" + list3 + ")";
    }

    public Payload(long j, long j2, long j3, List<Market> markets, SportStatus sportStatus, Long l, Long l2, String str, AttributesPayload attributesPayload, Integer num, List<CouponBetItem> list, String str2, Float f, int i, Long l3, Float f2, Integer num2, String str3, String str4, int i2, List<PayloadBets> bets) {
        Intrinsics.checkNotNullParameter(markets, "markets");
        Intrinsics.checkNotNullParameter(bets, "bets");
        this.id = j;
        this.eventId = j2;
        this.messageId = j3;
        this.markets = markets;
        this.status = sportStatus;
        this.marketId = l;
        this.outcomeId = l2;
        this.specifiers = str;
        this.attributes = attributesPayload;
        this.rejectCode = num;
        this.betItems = list;
        this.link = str2;
        this.alternativeStake = f;
        this.eventType = i;
        this.betId = l3;
        this.amount = f2;
        this.errorCode = num2;
        this.lang = str3;
        this.errorMessage = str4;
        this.couponId = i2;
        this.bets = bets;
    }

    public final long getId() {
        return this.id;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final long getMessageId() {
        return this.messageId;
    }

    public /* synthetic */ Payload(long j, long j2, long j3, List list, SportStatus sportStatus, Long l, Long l2, String str, AttributesPayload attributesPayload, Integer num, List list2, String str2, Float f, int i, Long l3, Float f2, Integer num2, String str3, String str4, int i2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? 0L : j3, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list, (i3 & 16) != 0 ? null : sportStatus, (i3 & 32) != 0 ? null : l, (i3 & 64) != 0 ? null : l2, (i3 & 128) != 0 ? null : str, (i3 & 256) != 0 ? null : attributesPayload, (i3 & 512) != 0 ? null : num, (i3 & 1024) != 0 ? null : list2, (i3 & 2048) != 0 ? null : str2, (i3 & 4096) != 0 ? null : f, (i3 & 8192) != 0 ? 0 : i, (i3 & 16384) != 0 ? null : l3, (32768 & i3) != 0 ? null : f2, (65536 & i3) != 0 ? null : num2, (131072 & i3) != 0 ? null : str3, (i3 & 262144) != 0 ? null : str4, i2, list3);
    }

    public final List<Market> getMarkets() {
        return this.markets;
    }

    public final SportStatus getStatus() {
        return this.status;
    }

    public final Long getMarketId() {
        return this.marketId;
    }

    public final Long getOutcomeId() {
        return this.outcomeId;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final AttributesPayload getAttributes() {
        return this.attributes;
    }

    public final Integer getRejectCode() {
        return this.rejectCode;
    }

    public final List<CouponBetItem> getBetItems() {
        return this.betItems;
    }

    public final String getLink() {
        return this.link;
    }

    public final Float getAlternativeStake() {
        return this.alternativeStake;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final Long getBetId() {
        return this.betId;
    }

    public final Float getAmount() {
        return this.amount;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getCouponId() {
        return this.couponId;
    }

    public final List<PayloadBets> getBets() {
        return this.bets;
    }
}
