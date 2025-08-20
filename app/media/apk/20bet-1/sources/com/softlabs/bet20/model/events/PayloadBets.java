package com.softlabs.bet20.model.events;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Payload.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001:\u0001/Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001d\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u008c\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u000f\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/softlabs/bet20/model/events/PayloadBets;", "", "id", "", "amount", "status", "freebetId", "", "freebetType", "rejectCode", "betItems", "Ljava/util/ArrayList;", "Lcom/softlabs/bet20/model/events/PayloadBets$PayloadBetItem;", "Lkotlin/collections/ArrayList;", "alternativeStake", "isSingle", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAlternativeStake", "()Ljava/lang/String;", "getAmount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBetItems", "()Ljava/util/ArrayList;", "getFreebetId", "getFreebetType", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRejectCode", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/softlabs/bet20/model/events/PayloadBets;", "equals", "other", "hashCode", "toString", "PayloadBetItem", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PayloadBets {
    public static final int $stable = 8;
    private final String alternativeStake;
    private final Integer amount;
    private final ArrayList<PayloadBetItem> betItems;
    private final String freebetId;
    private final String freebetType;
    private final Integer id;
    private final Boolean isSingle;
    private final String rejectCode;
    private final Integer status;

    public final Integer component1() {
        return this.id;
    }

    public final Integer component2() {
        return this.amount;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.freebetId;
    }

    public final String component5() {
        return this.freebetType;
    }

    public final String component6() {
        return this.rejectCode;
    }

    public final ArrayList<PayloadBetItem> component7() {
        return this.betItems;
    }

    public final String component8() {
        return this.alternativeStake;
    }

    public final Boolean component9() {
        return this.isSingle;
    }

    public final PayloadBets copy(Integer num, Integer num2, Integer num3, String str, String str2, String str3, ArrayList<PayloadBetItem> arrayList, String str4, Boolean bool) {
        return new PayloadBets(num, num2, num3, str, str2, str3, arrayList, str4, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PayloadBets) {
            PayloadBets payloadBets = (PayloadBets) obj;
            return Intrinsics.areEqual(this.id, payloadBets.id) && Intrinsics.areEqual(this.amount, payloadBets.amount) && Intrinsics.areEqual(this.status, payloadBets.status) && Intrinsics.areEqual(this.freebetId, payloadBets.freebetId) && Intrinsics.areEqual(this.freebetType, payloadBets.freebetType) && Intrinsics.areEqual(this.rejectCode, payloadBets.rejectCode) && Intrinsics.areEqual(this.betItems, payloadBets.betItems) && Intrinsics.areEqual(this.alternativeStake, payloadBets.alternativeStake) && Intrinsics.areEqual(this.isSingle, payloadBets.isSingle);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.amount;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.status;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.freebetId;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.freebetType;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rejectCode;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<PayloadBetItem> arrayList = this.betItems;
        int hashCode7 = (hashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str4 = this.alternativeStake;
        int hashCode8 = (hashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isSingle;
        return hashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.amount;
        Integer num3 = this.status;
        String str = this.freebetId;
        String str2 = this.freebetType;
        String str3 = this.rejectCode;
        ArrayList<PayloadBetItem> arrayList = this.betItems;
        String str4 = this.alternativeStake;
        Boolean bool = this.isSingle;
        return "PayloadBets(id=" + num + ", amount=" + num2 + ", status=" + num3 + ", freebetId=" + str + ", freebetType=" + str2 + ", rejectCode=" + str3 + ", betItems=" + arrayList + ", alternativeStake=" + str4 + ", isSingle=" + bool + ")";
    }

    public PayloadBets(Integer num, Integer num2, Integer num3, String str, String str2, String str3, ArrayList<PayloadBetItem> arrayList, String str4, Boolean bool) {
        this.id = num;
        this.amount = num2;
        this.status = num3;
        this.freebetId = str;
        this.freebetType = str2;
        this.rejectCode = str3;
        this.betItems = arrayList;
        this.alternativeStake = str4;
        this.isSingle = bool;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getFreebetId() {
        return this.freebetId;
    }

    public final String getFreebetType() {
        return this.freebetType;
    }

    public final String getRejectCode() {
        return this.rejectCode;
    }

    public final ArrayList<PayloadBetItem> getBetItems() {
        return this.betItems;
    }

    public final String getAlternativeStake() {
        return this.alternativeStake;
    }

    public final Boolean isSingle() {
        return this.isSingle;
    }

    /* compiled from: Payload.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010 \u001a\u00020\tHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJl\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u001a\u0010\u000f¨\u0006*"}, d2 = {"Lcom/softlabs/bet20/model/events/PayloadBets$PayloadBetItem;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "marketId", "outcomeId", "outcomeType", "specifiers", "", FullLeagueRepositoryKt.RELATION_ODDS, "", "status", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)V", "getEventId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEventType", "getMarketId", "getOdds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOutcomeId", "getOutcomeType", "getSpecifiers", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)Lcom/softlabs/bet20/model/events/PayloadBets$PayloadBetItem;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class PayloadBetItem {
        public static final int $stable = 0;
        private final Integer eventId;
        private final Integer eventType;
        private final Integer marketId;
        private final Double odds;
        private final Integer outcomeId;
        private final Integer outcomeType;
        private final String specifiers;
        private final Integer status;

        public final Integer component1() {
            return this.eventId;
        }

        public final Integer component2() {
            return this.eventType;
        }

        public final Integer component3() {
            return this.marketId;
        }

        public final Integer component4() {
            return this.outcomeId;
        }

        public final Integer component5() {
            return this.outcomeType;
        }

        public final String component6() {
            return this.specifiers;
        }

        public final Double component7() {
            return this.odds;
        }

        public final Integer component8() {
            return this.status;
        }

        public final PayloadBetItem copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String specifiers, Double d, Integer num6) {
            Intrinsics.checkNotNullParameter(specifiers, "specifiers");
            return new PayloadBetItem(num, num2, num3, num4, num5, specifiers, d, num6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PayloadBetItem) {
                PayloadBetItem payloadBetItem = (PayloadBetItem) obj;
                return Intrinsics.areEqual(this.eventId, payloadBetItem.eventId) && Intrinsics.areEqual(this.eventType, payloadBetItem.eventType) && Intrinsics.areEqual(this.marketId, payloadBetItem.marketId) && Intrinsics.areEqual(this.outcomeId, payloadBetItem.outcomeId) && Intrinsics.areEqual(this.outcomeType, payloadBetItem.outcomeType) && Intrinsics.areEqual(this.specifiers, payloadBetItem.specifiers) && Intrinsics.areEqual((Object) this.odds, (Object) payloadBetItem.odds) && Intrinsics.areEqual(this.status, payloadBetItem.status);
            }
            return false;
        }

        public int hashCode() {
            Integer num = this.eventId;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.eventType;
            int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.marketId;
            int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.outcomeId;
            int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.outcomeType;
            int hashCode5 = (((hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31) + this.specifiers.hashCode()) * 31;
            Double d = this.odds;
            int hashCode6 = (hashCode5 + (d == null ? 0 : d.hashCode())) * 31;
            Integer num6 = this.status;
            return hashCode6 + (num6 != null ? num6.hashCode() : 0);
        }

        public String toString() {
            Integer num = this.eventId;
            Integer num2 = this.eventType;
            Integer num3 = this.marketId;
            Integer num4 = this.outcomeId;
            Integer num5 = this.outcomeType;
            String str = this.specifiers;
            Double d = this.odds;
            Integer num6 = this.status;
            return "PayloadBetItem(eventId=" + num + ", eventType=" + num2 + ", marketId=" + num3 + ", outcomeId=" + num4 + ", outcomeType=" + num5 + ", specifiers=" + str + ", odds=" + d + ", status=" + num6 + ")";
        }

        public PayloadBetItem(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String specifiers, Double d, Integer num6) {
            Intrinsics.checkNotNullParameter(specifiers, "specifiers");
            this.eventId = num;
            this.eventType = num2;
            this.marketId = num3;
            this.outcomeId = num4;
            this.outcomeType = num5;
            this.specifiers = specifiers;
            this.odds = d;
            this.status = num6;
        }

        public final Integer getEventId() {
            return this.eventId;
        }

        public final Integer getEventType() {
            return this.eventType;
        }

        public final Integer getMarketId() {
            return this.marketId;
        }

        public final Integer getOutcomeId() {
            return this.outcomeId;
        }

        public final Integer getOutcomeType() {
            return this.outcomeType;
        }

        public final String getSpecifiers() {
            return this.specifiers;
        }

        public final Double getOdds() {
            return this.odds;
        }

        public final Integer getStatus() {
            return this.status;
        }
    }
}
