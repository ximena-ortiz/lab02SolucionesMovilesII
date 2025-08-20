package com.softlabs.network.model.response.risk_free_bet;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.core.domain.enums.BonusType;
import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import com.softlabs.network.model.response.coupon.EventDto;
import com.softlabs.network.model.response.coupon.League;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetItem.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f` \u0012\"\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"` ¢\u0006\u0002\u0010#J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0011HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010K\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010+J\t\u0010L\u001a\u00020\u000fHÆ\u0003J\t\u0010M\u001a\u00020\u000fHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010Q\u001a\u00020\u001cHÆ\u0003J%\u0010R\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f` HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010FJ%\u0010T\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"` HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0007HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010>J\u0010\u0010X\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010>J\t\u0010Y\u001a\u00020\tHÆ\u0003J\t\u0010Z\u001a\u00020\rHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u000fHÆ\u0003J \u0002\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2$\b\u0002\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f` 2$\b\u0002\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"` HÆ\u0001¢\u0006\u0002\u0010]J\u0013\u0010^\u001a\u00020_2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020\tHÖ\u0001J\t\u0010b\u001a\u00020\u000fHÖ\u0001R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0015\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0016\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R2\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"` 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00102R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R2\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f` 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00107R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\b=\u0010>R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\b@\u0010>R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0016\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010F¨\u0006c"}, d2 = {"Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetItem;", "", "id", "", "userBonusId", "accountId", "returnType", "Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "returnPercentage", "", "returnFreeBetBonusId", "stage", "issuedAmount", "", "bonusId", "", RegistrationConstantsKt.ID_BONUSES_FIELD, "Lcom/softlabs/core/domain/enums/BonusType;", "bonusAmount", "bonusAmountInBaseCurrency", "currency", "baseCurrency", "createdAt", "Ljava/util/Calendar;", "expiresAt", "account", "Lcom/softlabs/network/model/response/risk_free_bet/Account;", "details", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;", "leagues", "Ljava/util/HashMap;", "Lcom/softlabs/network/model/response/coupon/League;", "Lkotlin/collections/HashMap;", "events", "Lcom/softlabs/network/model/response/coupon/EventDto;", "(JLjava/lang/Long;JLcom/softlabs/core/domain/enums/RiskFreeBetReturnType;Ljava/lang/Integer;Ljava/lang/Integer;IFLjava/lang/String;Lcom/softlabs/core/domain/enums/BonusType;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/util/Calendar;Lcom/softlabs/network/model/response/risk_free_bet/Account;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;Ljava/util/HashMap;Ljava/util/HashMap;)V", "getAccount", "()Lcom/softlabs/network/model/response/risk_free_bet/Account;", "getAccountId", "()J", "getBaseCurrency", "()Ljava/lang/String;", "getBonusAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBonusAmountInBaseCurrency", "getBonusId", "getBonusType", "()Lcom/softlabs/core/domain/enums/BonusType;", "getCreatedAt", "()Ljava/util/Calendar;", "getCurrency", "getDetails", "()Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;", "getEvents", "()Ljava/util/HashMap;", "getExpiresAt", "getId", "getIssuedAmount", "()F", "getLeagues", "getReturnFreeBetBonusId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReturnPercentage", "getReturnType", "()Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "getStage", "()I", "getUserBonusId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/Long;JLcom/softlabs/core/domain/enums/RiskFreeBetReturnType;Ljava/lang/Integer;Ljava/lang/Integer;IFLjava/lang/String;Lcom/softlabs/core/domain/enums/BonusType;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/util/Calendar;Lcom/softlabs/network/model/response/risk_free_bet/Account;Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;Ljava/util/HashMap;Ljava/util/HashMap;)Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetItem;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetItem {
    @SerializedName("account")
    private final Account account;
    @SerializedName("accountId")
    private final long accountId;
    @SerializedName("baseCurrency")
    private final String baseCurrency;
    @SerializedName("bonusAmount")
    private final Float bonusAmount;
    @SerializedName("bonusAmountInBaseCurrency")
    private final Float bonusAmountInBaseCurrency;
    @SerializedName("bonusId")
    private final String bonusId;
    @SerializedName(RegistrationConstantsKt.ID_BONUSES_FIELD)
    private final BonusType bonusType;
    @SerializedName("createdAt")
    private final Calendar createdAt;
    @SerializedName("currency")
    private final String currency;
    @SerializedName("details")
    private final RiskFreeBetDetails details;
    @SerializedName("events")
    private final HashMap<String, EventDto> events;
    @SerializedName("expiresAt")
    private final Calendar expiresAt;
    @SerializedName("id")
    private final long id;
    @SerializedName("issuedAmount")
    private final float issuedAmount;
    @SerializedName("leagues")
    private final HashMap<String, League> leagues;
    @SerializedName("returnFreeBetBonusId")
    private final Integer returnFreeBetBonusId;
    @SerializedName("returnPercentage")
    private final Integer returnPercentage;
    @SerializedName("returnType")
    private final RiskFreeBetReturnType returnType;
    @SerializedName("stage")
    private final int stage;
    @SerializedName("userBonusId")
    private final Long userBonusId;

    public final long component1() {
        return this.id;
    }

    public final BonusType component10() {
        return this.bonusType;
    }

    public final Float component11() {
        return this.bonusAmount;
    }

    public final Float component12() {
        return this.bonusAmountInBaseCurrency;
    }

    public final String component13() {
        return this.currency;
    }

    public final String component14() {
        return this.baseCurrency;
    }

    public final Calendar component15() {
        return this.createdAt;
    }

    public final Calendar component16() {
        return this.expiresAt;
    }

    public final Account component17() {
        return this.account;
    }

    public final RiskFreeBetDetails component18() {
        return this.details;
    }

    public final HashMap<String, League> component19() {
        return this.leagues;
    }

    public final Long component2() {
        return this.userBonusId;
    }

    public final HashMap<String, EventDto> component20() {
        return this.events;
    }

    public final long component3() {
        return this.accountId;
    }

    public final RiskFreeBetReturnType component4() {
        return this.returnType;
    }

    public final Integer component5() {
        return this.returnPercentage;
    }

    public final Integer component6() {
        return this.returnFreeBetBonusId;
    }

    public final int component7() {
        return this.stage;
    }

    public final float component8() {
        return this.issuedAmount;
    }

    public final String component9() {
        return this.bonusId;
    }

    public final RiskFreeBetItem copy(long j, Long l, long j2, RiskFreeBetReturnType returnType, Integer num, Integer num2, int i, float f, String str, BonusType bonusType, Float f2, Float f3, String currency, String baseCurrency, Calendar calendar, Calendar calendar2, Account account, RiskFreeBetDetails details, HashMap<String, League> leagues, HashMap<String, EventDto> events) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(bonusType, "bonusType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(baseCurrency, "baseCurrency");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(events, "events");
        return new RiskFreeBetItem(j, l, j2, returnType, num, num2, i, f, str, bonusType, f2, f3, currency, baseCurrency, calendar, calendar2, account, details, leagues, events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetItem) {
            RiskFreeBetItem riskFreeBetItem = (RiskFreeBetItem) obj;
            return this.id == riskFreeBetItem.id && Intrinsics.areEqual(this.userBonusId, riskFreeBetItem.userBonusId) && this.accountId == riskFreeBetItem.accountId && this.returnType == riskFreeBetItem.returnType && Intrinsics.areEqual(this.returnPercentage, riskFreeBetItem.returnPercentage) && Intrinsics.areEqual(this.returnFreeBetBonusId, riskFreeBetItem.returnFreeBetBonusId) && this.stage == riskFreeBetItem.stage && Float.compare(this.issuedAmount, riskFreeBetItem.issuedAmount) == 0 && Intrinsics.areEqual(this.bonusId, riskFreeBetItem.bonusId) && this.bonusType == riskFreeBetItem.bonusType && Intrinsics.areEqual((Object) this.bonusAmount, (Object) riskFreeBetItem.bonusAmount) && Intrinsics.areEqual((Object) this.bonusAmountInBaseCurrency, (Object) riskFreeBetItem.bonusAmountInBaseCurrency) && Intrinsics.areEqual(this.currency, riskFreeBetItem.currency) && Intrinsics.areEqual(this.baseCurrency, riskFreeBetItem.baseCurrency) && Intrinsics.areEqual(this.createdAt, riskFreeBetItem.createdAt) && Intrinsics.areEqual(this.expiresAt, riskFreeBetItem.expiresAt) && Intrinsics.areEqual(this.account, riskFreeBetItem.account) && Intrinsics.areEqual(this.details, riskFreeBetItem.details) && Intrinsics.areEqual(this.leagues, riskFreeBetItem.leagues) && Intrinsics.areEqual(this.events, riskFreeBetItem.events);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        Long l = this.userBonusId;
        int hashCode = (((((m + (l == null ? 0 : l.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.accountId)) * 31) + this.returnType.hashCode()) * 31;
        Integer num = this.returnPercentage;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.returnFreeBetBonusId;
        int hashCode3 = (((((hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.stage) * 31) + Float.floatToIntBits(this.issuedAmount)) * 31;
        String str = this.bonusId;
        int hashCode4 = (((hashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.bonusType.hashCode()) * 31;
        Float f = this.bonusAmount;
        int hashCode5 = (hashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.bonusAmountInBaseCurrency;
        int hashCode6 = (((((hashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31) + this.currency.hashCode()) * 31) + this.baseCurrency.hashCode()) * 31;
        Calendar calendar = this.createdAt;
        int hashCode7 = (hashCode6 + (calendar == null ? 0 : calendar.hashCode())) * 31;
        Calendar calendar2 = this.expiresAt;
        int hashCode8 = (hashCode7 + (calendar2 == null ? 0 : calendar2.hashCode())) * 31;
        Account account = this.account;
        return ((((((hashCode8 + (account != null ? account.hashCode() : 0)) * 31) + this.details.hashCode()) * 31) + this.leagues.hashCode()) * 31) + this.events.hashCode();
    }

    public String toString() {
        long j = this.id;
        Long l = this.userBonusId;
        long j2 = this.accountId;
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        Integer num = this.returnPercentage;
        Integer num2 = this.returnFreeBetBonusId;
        int i = this.stage;
        float f = this.issuedAmount;
        String str = this.bonusId;
        BonusType bonusType = this.bonusType;
        Float f2 = this.bonusAmount;
        Float f3 = this.bonusAmountInBaseCurrency;
        String str2 = this.currency;
        String str3 = this.baseCurrency;
        Calendar calendar = this.createdAt;
        Calendar calendar2 = this.expiresAt;
        Account account = this.account;
        RiskFreeBetDetails riskFreeBetDetails = this.details;
        HashMap<String, League> hashMap = this.leagues;
        HashMap<String, EventDto> hashMap2 = this.events;
        return "RiskFreeBetItem(id=" + j + ", userBonusId=" + l + ", accountId=" + j2 + ", returnType=" + riskFreeBetReturnType + ", returnPercentage=" + num + ", returnFreeBetBonusId=" + num2 + ", stage=" + i + ", issuedAmount=" + f + ", bonusId=" + str + ", bonusType=" + bonusType + ", bonusAmount=" + f2 + ", bonusAmountInBaseCurrency=" + f3 + ", currency=" + str2 + ", baseCurrency=" + str3 + ", createdAt=" + calendar + ", expiresAt=" + calendar2 + ", account=" + account + ", details=" + riskFreeBetDetails + ", leagues=" + hashMap + ", events=" + hashMap2 + ")";
    }

    public RiskFreeBetItem(long j, Long l, long j2, RiskFreeBetReturnType returnType, Integer num, Integer num2, int i, float f, String str, BonusType bonusType, Float f2, Float f3, String currency, String baseCurrency, Calendar calendar, Calendar calendar2, Account account, RiskFreeBetDetails details, HashMap<String, League> leagues, HashMap<String, EventDto> events) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(bonusType, "bonusType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(baseCurrency, "baseCurrency");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(events, "events");
        this.id = j;
        this.userBonusId = l;
        this.accountId = j2;
        this.returnType = returnType;
        this.returnPercentage = num;
        this.returnFreeBetBonusId = num2;
        this.stage = i;
        this.issuedAmount = f;
        this.bonusId = str;
        this.bonusType = bonusType;
        this.bonusAmount = f2;
        this.bonusAmountInBaseCurrency = f3;
        this.currency = currency;
        this.baseCurrency = baseCurrency;
        this.createdAt = calendar;
        this.expiresAt = calendar2;
        this.account = account;
        this.details = details;
        this.leagues = leagues;
        this.events = events;
    }

    public final long getId() {
        return this.id;
    }

    public final Long getUserBonusId() {
        return this.userBonusId;
    }

    public final long getAccountId() {
        return this.accountId;
    }

    public final RiskFreeBetReturnType getReturnType() {
        return this.returnType;
    }

    public final Integer getReturnPercentage() {
        return this.returnPercentage;
    }

    public final Integer getReturnFreeBetBonusId() {
        return this.returnFreeBetBonusId;
    }

    public final int getStage() {
        return this.stage;
    }

    public final float getIssuedAmount() {
        return this.issuedAmount;
    }

    public final String getBonusId() {
        return this.bonusId;
    }

    public final BonusType getBonusType() {
        return this.bonusType;
    }

    public final Float getBonusAmount() {
        return this.bonusAmount;
    }

    public final Float getBonusAmountInBaseCurrency() {
        return this.bonusAmountInBaseCurrency;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getBaseCurrency() {
        return this.baseCurrency;
    }

    public final Calendar getCreatedAt() {
        return this.createdAt;
    }

    public final Calendar getExpiresAt() {
        return this.expiresAt;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final RiskFreeBetDetails getDetails() {
        return this.details;
    }

    public final HashMap<String, League> getLeagues() {
        return this.leagues;
    }

    public final HashMap<String, EventDto> getEvents() {
        return this.events;
    }
}
