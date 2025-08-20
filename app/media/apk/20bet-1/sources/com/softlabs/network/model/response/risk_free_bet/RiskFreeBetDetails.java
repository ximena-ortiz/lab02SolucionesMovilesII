package com.softlabs.network.model.response.risk_free_bet;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetItem.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012.\u0010\n\u001a*\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u0001`\r\u0018\u00010\b\u0012\u0016\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0018\u00010\b\u0012\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\b\u0012\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b\u0012\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b\u0012\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b0\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J\u0013\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J\u0013\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\bHÆ\u0003J\u0013\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J\u0013\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bHÆ\u0003J\u0017\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b0\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003J1\u00105\u001a*\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u0001`\r\u0018\u00010\bHÆ\u0003J\u0019\u00106\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0018\u00010\bHÆ\u0003J\u0013\u00107\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J\u0013\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J\u0013\u00109\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bHÆ\u0003J×\u0002\u0010:\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b20\b\u0002\u0010\n\u001a*\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u0001`\r\u0018\u00010\b2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0018\u00010\b2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\b2\u0012\b\u0002\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\u0012\b\u0002\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b0\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\fHÖ\u0001R\u001b\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR!\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u001b\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u001b\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u001b\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u001b\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u001b\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001f\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u001b\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u001b\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR9\u0010\n\u001a*\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u0001`\r\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001b¨\u0006@"}, d2 = {"Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;", "", GlobalKt.ARG_SPORT_ID, "", "", "leagueId", GlobalKt.ARG_EVENT_ID, "matchAll", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;", "", "state", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "betType", "minOddsReqS", "maxOddsReqS", "minOddsReqM", "maxOddsReqM", "minOutcomes", "returnType", "Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "returnPercentage", "availableTill", "otherRules", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;Ljava/util/List;)V", "getAvailableTill", "()Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;", "getBetType", "getEventId", "()Ljava/util/List;", "getLeagueId", "getMatchAll", "getMaxOddsReqM", "getMaxOddsReqS", "getMinOddsReqM", "getMinOddsReqS", "getMinOutcomes", "getOtherRules", "getReturnPercentage", "getReturnType", "getSportId", "getState", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetDetails {
    private final RiskFreeBetRule<Long> availableTill;
    private final RiskFreeBetRule<List<String>> betType;
    private final List<Long> eventId;
    private final List<Long> leagueId;
    private final RiskFreeBetRule<Boolean> matchAll;
    private final RiskFreeBetRule<String> maxOddsReqM;
    private final RiskFreeBetRule<String> maxOddsReqS;
    private final RiskFreeBetRule<String> minOddsReqM;
    private final RiskFreeBetRule<String> minOddsReqS;
    private final RiskFreeBetRule<String> minOutcomes;
    private final List<RiskFreeBetRule<String>> otherRules;
    private final RiskFreeBetRule<String> returnPercentage;
    private final RiskFreeBetRule<RiskFreeBetReturnType> returnType;
    private final List<Long> sportId;
    private final RiskFreeBetRule<HashMap<String, Boolean>> state;

    public final List<Long> component1() {
        return this.sportId;
    }

    public final RiskFreeBetRule<String> component10() {
        return this.maxOddsReqM;
    }

    public final RiskFreeBetRule<String> component11() {
        return this.minOutcomes;
    }

    public final RiskFreeBetRule<RiskFreeBetReturnType> component12() {
        return this.returnType;
    }

    public final RiskFreeBetRule<String> component13() {
        return this.returnPercentage;
    }

    public final RiskFreeBetRule<Long> component14() {
        return this.availableTill;
    }

    public final List<RiskFreeBetRule<String>> component15() {
        return this.otherRules;
    }

    public final List<Long> component2() {
        return this.leagueId;
    }

    public final List<Long> component3() {
        return this.eventId;
    }

    public final RiskFreeBetRule<Boolean> component4() {
        return this.matchAll;
    }

    public final RiskFreeBetRule<HashMap<String, Boolean>> component5() {
        return this.state;
    }

    public final RiskFreeBetRule<List<String>> component6() {
        return this.betType;
    }

    public final RiskFreeBetRule<String> component7() {
        return this.minOddsReqS;
    }

    public final RiskFreeBetRule<String> component8() {
        return this.maxOddsReqS;
    }

    public final RiskFreeBetRule<String> component9() {
        return this.minOddsReqM;
    }

    public final RiskFreeBetDetails copy(List<Long> list, List<Long> list2, List<Long> list3, RiskFreeBetRule<Boolean> riskFreeBetRule, RiskFreeBetRule<HashMap<String, Boolean>> riskFreeBetRule2, RiskFreeBetRule<List<String>> riskFreeBetRule3, RiskFreeBetRule<String> riskFreeBetRule4, RiskFreeBetRule<String> riskFreeBetRule5, RiskFreeBetRule<String> riskFreeBetRule6, RiskFreeBetRule<String> riskFreeBetRule7, RiskFreeBetRule<String> riskFreeBetRule8, RiskFreeBetRule<RiskFreeBetReturnType> riskFreeBetRule9, RiskFreeBetRule<String> riskFreeBetRule10, RiskFreeBetRule<Long> riskFreeBetRule11, List<RiskFreeBetRule<String>> otherRules) {
        Intrinsics.checkNotNullParameter(otherRules, "otherRules");
        return new RiskFreeBetDetails(list, list2, list3, riskFreeBetRule, riskFreeBetRule2, riskFreeBetRule3, riskFreeBetRule4, riskFreeBetRule5, riskFreeBetRule6, riskFreeBetRule7, riskFreeBetRule8, riskFreeBetRule9, riskFreeBetRule10, riskFreeBetRule11, otherRules);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetDetails) {
            RiskFreeBetDetails riskFreeBetDetails = (RiskFreeBetDetails) obj;
            return Intrinsics.areEqual(this.sportId, riskFreeBetDetails.sportId) && Intrinsics.areEqual(this.leagueId, riskFreeBetDetails.leagueId) && Intrinsics.areEqual(this.eventId, riskFreeBetDetails.eventId) && Intrinsics.areEqual(this.matchAll, riskFreeBetDetails.matchAll) && Intrinsics.areEqual(this.state, riskFreeBetDetails.state) && Intrinsics.areEqual(this.betType, riskFreeBetDetails.betType) && Intrinsics.areEqual(this.minOddsReqS, riskFreeBetDetails.minOddsReqS) && Intrinsics.areEqual(this.maxOddsReqS, riskFreeBetDetails.maxOddsReqS) && Intrinsics.areEqual(this.minOddsReqM, riskFreeBetDetails.minOddsReqM) && Intrinsics.areEqual(this.maxOddsReqM, riskFreeBetDetails.maxOddsReqM) && Intrinsics.areEqual(this.minOutcomes, riskFreeBetDetails.minOutcomes) && Intrinsics.areEqual(this.returnType, riskFreeBetDetails.returnType) && Intrinsics.areEqual(this.returnPercentage, riskFreeBetDetails.returnPercentage) && Intrinsics.areEqual(this.availableTill, riskFreeBetDetails.availableTill) && Intrinsics.areEqual(this.otherRules, riskFreeBetDetails.otherRules);
        }
        return false;
    }

    public int hashCode() {
        List<Long> list = this.sportId;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.leagueId;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Long> list3 = this.eventId;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        RiskFreeBetRule<Boolean> riskFreeBetRule = this.matchAll;
        int hashCode4 = (hashCode3 + (riskFreeBetRule == null ? 0 : riskFreeBetRule.hashCode())) * 31;
        RiskFreeBetRule<HashMap<String, Boolean>> riskFreeBetRule2 = this.state;
        int hashCode5 = (hashCode4 + (riskFreeBetRule2 == null ? 0 : riskFreeBetRule2.hashCode())) * 31;
        RiskFreeBetRule<List<String>> riskFreeBetRule3 = this.betType;
        int hashCode6 = (hashCode5 + (riskFreeBetRule3 == null ? 0 : riskFreeBetRule3.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule4 = this.minOddsReqS;
        int hashCode7 = (hashCode6 + (riskFreeBetRule4 == null ? 0 : riskFreeBetRule4.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule5 = this.maxOddsReqS;
        int hashCode8 = (hashCode7 + (riskFreeBetRule5 == null ? 0 : riskFreeBetRule5.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule6 = this.minOddsReqM;
        int hashCode9 = (hashCode8 + (riskFreeBetRule6 == null ? 0 : riskFreeBetRule6.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule7 = this.maxOddsReqM;
        int hashCode10 = (hashCode9 + (riskFreeBetRule7 == null ? 0 : riskFreeBetRule7.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule8 = this.minOutcomes;
        int hashCode11 = (hashCode10 + (riskFreeBetRule8 == null ? 0 : riskFreeBetRule8.hashCode())) * 31;
        RiskFreeBetRule<RiskFreeBetReturnType> riskFreeBetRule9 = this.returnType;
        int hashCode12 = (hashCode11 + (riskFreeBetRule9 == null ? 0 : riskFreeBetRule9.hashCode())) * 31;
        RiskFreeBetRule<String> riskFreeBetRule10 = this.returnPercentage;
        int hashCode13 = (hashCode12 + (riskFreeBetRule10 == null ? 0 : riskFreeBetRule10.hashCode())) * 31;
        RiskFreeBetRule<Long> riskFreeBetRule11 = this.availableTill;
        return ((hashCode13 + (riskFreeBetRule11 != null ? riskFreeBetRule11.hashCode() : 0)) * 31) + this.otherRules.hashCode();
    }

    public String toString() {
        List<Long> list = this.sportId;
        List<Long> list2 = this.leagueId;
        List<Long> list3 = this.eventId;
        RiskFreeBetRule<Boolean> riskFreeBetRule = this.matchAll;
        RiskFreeBetRule<HashMap<String, Boolean>> riskFreeBetRule2 = this.state;
        RiskFreeBetRule<List<String>> riskFreeBetRule3 = this.betType;
        RiskFreeBetRule<String> riskFreeBetRule4 = this.minOddsReqS;
        RiskFreeBetRule<String> riskFreeBetRule5 = this.maxOddsReqS;
        RiskFreeBetRule<String> riskFreeBetRule6 = this.minOddsReqM;
        RiskFreeBetRule<String> riskFreeBetRule7 = this.maxOddsReqM;
        RiskFreeBetRule<String> riskFreeBetRule8 = this.minOutcomes;
        RiskFreeBetRule<RiskFreeBetReturnType> riskFreeBetRule9 = this.returnType;
        RiskFreeBetRule<String> riskFreeBetRule10 = this.returnPercentage;
        RiskFreeBetRule<Long> riskFreeBetRule11 = this.availableTill;
        List<RiskFreeBetRule<String>> list4 = this.otherRules;
        return "RiskFreeBetDetails(sportId=" + list + ", leagueId=" + list2 + ", eventId=" + list3 + ", matchAll=" + riskFreeBetRule + ", state=" + riskFreeBetRule2 + ", betType=" + riskFreeBetRule3 + ", minOddsReqS=" + riskFreeBetRule4 + ", maxOddsReqS=" + riskFreeBetRule5 + ", minOddsReqM=" + riskFreeBetRule6 + ", maxOddsReqM=" + riskFreeBetRule7 + ", minOutcomes=" + riskFreeBetRule8 + ", returnType=" + riskFreeBetRule9 + ", returnPercentage=" + riskFreeBetRule10 + ", availableTill=" + riskFreeBetRule11 + ", otherRules=" + list4 + ")";
    }

    public RiskFreeBetDetails(List<Long> list, List<Long> list2, List<Long> list3, RiskFreeBetRule<Boolean> riskFreeBetRule, RiskFreeBetRule<HashMap<String, Boolean>> riskFreeBetRule2, RiskFreeBetRule<List<String>> riskFreeBetRule3, RiskFreeBetRule<String> riskFreeBetRule4, RiskFreeBetRule<String> riskFreeBetRule5, RiskFreeBetRule<String> riskFreeBetRule6, RiskFreeBetRule<String> riskFreeBetRule7, RiskFreeBetRule<String> riskFreeBetRule8, RiskFreeBetRule<RiskFreeBetReturnType> riskFreeBetRule9, RiskFreeBetRule<String> riskFreeBetRule10, RiskFreeBetRule<Long> riskFreeBetRule11, List<RiskFreeBetRule<String>> otherRules) {
        Intrinsics.checkNotNullParameter(otherRules, "otherRules");
        this.sportId = list;
        this.leagueId = list2;
        this.eventId = list3;
        this.matchAll = riskFreeBetRule;
        this.state = riskFreeBetRule2;
        this.betType = riskFreeBetRule3;
        this.minOddsReqS = riskFreeBetRule4;
        this.maxOddsReqS = riskFreeBetRule5;
        this.minOddsReqM = riskFreeBetRule6;
        this.maxOddsReqM = riskFreeBetRule7;
        this.minOutcomes = riskFreeBetRule8;
        this.returnType = riskFreeBetRule9;
        this.returnPercentage = riskFreeBetRule10;
        this.availableTill = riskFreeBetRule11;
        this.otherRules = otherRules;
    }

    public final List<Long> getSportId() {
        return this.sportId;
    }

    public final List<Long> getLeagueId() {
        return this.leagueId;
    }

    public final List<Long> getEventId() {
        return this.eventId;
    }

    public final RiskFreeBetRule<Boolean> getMatchAll() {
        return this.matchAll;
    }

    public final RiskFreeBetRule<HashMap<String, Boolean>> getState() {
        return this.state;
    }

    public final RiskFreeBetRule<List<String>> getBetType() {
        return this.betType;
    }

    public final RiskFreeBetRule<String> getMinOddsReqS() {
        return this.minOddsReqS;
    }

    public final RiskFreeBetRule<String> getMaxOddsReqS() {
        return this.maxOddsReqS;
    }

    public final RiskFreeBetRule<String> getMinOddsReqM() {
        return this.minOddsReqM;
    }

    public final RiskFreeBetRule<String> getMaxOddsReqM() {
        return this.maxOddsReqM;
    }

    public final RiskFreeBetRule<String> getMinOutcomes() {
        return this.minOutcomes;
    }

    public final RiskFreeBetRule<RiskFreeBetReturnType> getReturnType() {
        return this.returnType;
    }

    public final RiskFreeBetRule<String> getReturnPercentage() {
        return this.returnPercentage;
    }

    public final RiskFreeBetRule<Long> getAvailableTill() {
        return this.availableTill;
    }

    public final List<RiskFreeBetRule<String>> getOtherRules() {
        return this.otherRules;
    }
}
