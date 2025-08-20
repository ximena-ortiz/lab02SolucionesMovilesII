package com.softlabs.network.model.response;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.core.domain.enums.BonusType;
import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import com.softlabs.network.model.response.common.Detail;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bC\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\"J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003J\t\u0010L\u001a\u00020\u0006HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010GJ\t\u0010O\u001a\u00020\u0018HÆ\u0003J\t\u0010P\u001a\u00020\u001aHÆ\u0003J\t\u0010Q\u001a\u00020\u001cHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010;J\t\u0010V\u001a\u00020\u0006HÆ\u0003J\t\u0010W\u001a\u00020\u0006HÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\t\u0010Y\u001a\u00020\tHÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00107J\t\u0010\\\u001a\u00020\u000eHÆ\u0003Jæ\u0001\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\u001c2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020\u0006HÖ\u0001J\t\u0010b\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0015\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010(R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010/R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bE\u0010(R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010H\u001a\u0004\bF\u0010G¨\u0006c"}, d2 = {"Lcom/softlabs/network/model/response/MyBetDataModel;", "", "couponId", "", "ts", "status", "", "type", "amount", "", "bonusAmount", "freeBetAmount", "freebetType", "currency", "", "details", "", "Lcom/softlabs/network/model/response/common/Detail;", MyBetsFragment.ARG_BET_ID, "betType", "page", "win", "", "cashout", "Lcom/softlabs/network/model/response/Cashout;", "taxesData", "Lcom/softlabs/network/model/response/TaxesData;", "shareable", "", "returnType", "Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", RegistrationConstantsKt.ID_BONUSES_FIELD, "Lcom/softlabs/core/domain/enums/BonusType;", "returnAmount", "(JJIIDDDLjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IILjava/lang/Float;Lcom/softlabs/network/model/response/Cashout;Lcom/softlabs/network/model/response/TaxesData;ZLcom/softlabs/core/domain/enums/RiskFreeBetReturnType;Lcom/softlabs/core/domain/enums/BonusType;Ljava/lang/Double;)V", "getAmount", "()D", "getBetId", "()Ljava/lang/String;", "getBetType", "()I", "getBonusAmount", "getBonusType", "()Lcom/softlabs/core/domain/enums/BonusType;", "getCashout", "()Lcom/softlabs/network/model/response/Cashout;", "getCouponId", "()J", "getCurrency", "getDetails", "()Ljava/util/List;", "setDetails", "(Ljava/util/List;)V", "getFreeBetAmount", "getFreebetType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPage", "getReturnAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReturnType", "()Lcom/softlabs/core/domain/enums/RiskFreeBetReturnType;", "getShareable", "()Z", "getStatus", "getTaxesData", "()Lcom/softlabs/network/model/response/TaxesData;", "getTs", "getType", "getWin", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJIIDDDLjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IILjava/lang/Float;Lcom/softlabs/network/model/response/Cashout;Lcom/softlabs/network/model/response/TaxesData;ZLcom/softlabs/core/domain/enums/RiskFreeBetReturnType;Lcom/softlabs/core/domain/enums/BonusType;Ljava/lang/Double;)Lcom/softlabs/network/model/response/MyBetDataModel;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetDataModel {
    private final double amount;
    @SerializedName("bet_id")
    private final String betId;
    private final int betType;
    private final double bonusAmount;
    private final BonusType bonusType;
    private final Cashout cashout;
    private final long couponId;
    private final String currency;
    private List<Detail> details;
    @SerializedName("freebetAmount")
    private final double freeBetAmount;
    private final Integer freebetType;
    private final int page;
    private final Double returnAmount;
    private final RiskFreeBetReturnType returnType;
    private final boolean shareable;
    private final int status;
    private final TaxesData taxesData;
    private final long ts;
    private final int type;
    private final Float win;

    public final long component1() {
        return this.couponId;
    }

    public final List<Detail> component10() {
        return this.details;
    }

    public final String component11() {
        return this.betId;
    }

    public final int component12() {
        return this.betType;
    }

    public final int component13() {
        return this.page;
    }

    public final Float component14() {
        return this.win;
    }

    public final Cashout component15() {
        return this.cashout;
    }

    public final TaxesData component16() {
        return this.taxesData;
    }

    public final boolean component17() {
        return this.shareable;
    }

    public final RiskFreeBetReturnType component18() {
        return this.returnType;
    }

    public final BonusType component19() {
        return this.bonusType;
    }

    public final long component2() {
        return this.ts;
    }

    public final Double component20() {
        return this.returnAmount;
    }

    public final int component3() {
        return this.status;
    }

    public final int component4() {
        return this.type;
    }

    public final double component5() {
        return this.amount;
    }

    public final double component6() {
        return this.bonusAmount;
    }

    public final double component7() {
        return this.freeBetAmount;
    }

    public final Integer component8() {
        return this.freebetType;
    }

    public final String component9() {
        return this.currency;
    }

    public final MyBetDataModel copy(long j, long j2, int i, int i2, double d, double d2, double d3, Integer num, String currency, List<Detail> details, String betId, int i3, int i4, Float f, Cashout cashout, TaxesData taxesData, boolean z, RiskFreeBetReturnType riskFreeBetReturnType, BonusType bonusType, Double d4) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(betId, "betId");
        Intrinsics.checkNotNullParameter(cashout, "cashout");
        Intrinsics.checkNotNullParameter(taxesData, "taxesData");
        return new MyBetDataModel(j, j2, i, i2, d, d2, d3, num, currency, details, betId, i3, i4, f, cashout, taxesData, z, riskFreeBetReturnType, bonusType, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetDataModel) {
            MyBetDataModel myBetDataModel = (MyBetDataModel) obj;
            return this.couponId == myBetDataModel.couponId && this.ts == myBetDataModel.ts && this.status == myBetDataModel.status && this.type == myBetDataModel.type && Double.compare(this.amount, myBetDataModel.amount) == 0 && Double.compare(this.bonusAmount, myBetDataModel.bonusAmount) == 0 && Double.compare(this.freeBetAmount, myBetDataModel.freeBetAmount) == 0 && Intrinsics.areEqual(this.freebetType, myBetDataModel.freebetType) && Intrinsics.areEqual(this.currency, myBetDataModel.currency) && Intrinsics.areEqual(this.details, myBetDataModel.details) && Intrinsics.areEqual(this.betId, myBetDataModel.betId) && this.betType == myBetDataModel.betType && this.page == myBetDataModel.page && Intrinsics.areEqual((Object) this.win, (Object) myBetDataModel.win) && Intrinsics.areEqual(this.cashout, myBetDataModel.cashout) && Intrinsics.areEqual(this.taxesData, myBetDataModel.taxesData) && this.shareable == myBetDataModel.shareable && this.returnType == myBetDataModel.returnType && this.bonusType == myBetDataModel.bonusType && Intrinsics.areEqual((Object) this.returnAmount, (Object) myBetDataModel.returnAmount);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.couponId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.ts)) * 31) + this.status) * 31) + this.type) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.amount)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.bonusAmount)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.freeBetAmount)) * 31;
        Integer num = this.freebetType;
        int hashCode = (((((((((((m + (num == null ? 0 : num.hashCode())) * 31) + this.currency.hashCode()) * 31) + this.details.hashCode()) * 31) + this.betId.hashCode()) * 31) + this.betType) * 31) + this.page) * 31;
        Float f = this.win;
        int hashCode2 = (((((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.cashout.hashCode()) * 31) + this.taxesData.hashCode()) * 31;
        boolean z = this.shareable;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        int hashCode3 = (i2 + (riskFreeBetReturnType == null ? 0 : riskFreeBetReturnType.hashCode())) * 31;
        BonusType bonusType = this.bonusType;
        int hashCode4 = (hashCode3 + (bonusType == null ? 0 : bonusType.hashCode())) * 31;
        Double d = this.returnAmount;
        return hashCode4 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        long j = this.couponId;
        long j2 = this.ts;
        int i = this.status;
        int i2 = this.type;
        double d = this.amount;
        double d2 = this.bonusAmount;
        double d3 = this.freeBetAmount;
        Integer num = this.freebetType;
        String str = this.currency;
        List<Detail> list = this.details;
        String str2 = this.betId;
        int i3 = this.betType;
        int i4 = this.page;
        Float f = this.win;
        Cashout cashout = this.cashout;
        TaxesData taxesData = this.taxesData;
        boolean z = this.shareable;
        RiskFreeBetReturnType riskFreeBetReturnType = this.returnType;
        BonusType bonusType = this.bonusType;
        Double d4 = this.returnAmount;
        return "MyBetDataModel(couponId=" + j + ", ts=" + j2 + ", status=" + i + ", type=" + i2 + ", amount=" + d + ", bonusAmount=" + d2 + ", freeBetAmount=" + d3 + ", freebetType=" + num + ", currency=" + str + ", details=" + list + ", betId=" + str2 + ", betType=" + i3 + ", page=" + i4 + ", win=" + f + ", cashout=" + cashout + ", taxesData=" + taxesData + ", shareable=" + z + ", returnType=" + riskFreeBetReturnType + ", bonusType=" + bonusType + ", returnAmount=" + d4 + ")";
    }

    public MyBetDataModel(long j, long j2, int i, int i2, double d, double d2, double d3, Integer num, String currency, List<Detail> details, String betId, int i3, int i4, Float f, Cashout cashout, TaxesData taxesData, boolean z, RiskFreeBetReturnType riskFreeBetReturnType, BonusType bonusType, Double d4) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(betId, "betId");
        Intrinsics.checkNotNullParameter(cashout, "cashout");
        Intrinsics.checkNotNullParameter(taxesData, "taxesData");
        this.couponId = j;
        this.ts = j2;
        this.status = i;
        this.type = i2;
        this.amount = d;
        this.bonusAmount = d2;
        this.freeBetAmount = d3;
        this.freebetType = num;
        this.currency = currency;
        this.details = details;
        this.betId = betId;
        this.betType = i3;
        this.page = i4;
        this.win = f;
        this.cashout = cashout;
        this.taxesData = taxesData;
        this.shareable = z;
        this.returnType = riskFreeBetReturnType;
        this.bonusType = bonusType;
        this.returnAmount = d4;
    }

    public /* synthetic */ MyBetDataModel(long j, long j2, int i, int i2, double d, double d2, double d3, Integer num, String str, List list, String str2, int i3, int i4, Float f, Cashout cashout, TaxesData taxesData, boolean z, RiskFreeBetReturnType riskFreeBetReturnType, BonusType bonusType, Double d4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, i2, d, d2, d3, num, str, list, str2, i3, (i5 & 4096) != 0 ? 0 : i4, f, cashout, taxesData, z, riskFreeBetReturnType, bonusType, d4);
    }

    public final long getCouponId() {
        return this.couponId;
    }

    public final long getTs() {
        return this.ts;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final double getBonusAmount() {
        return this.bonusAmount;
    }

    public final double getFreeBetAmount() {
        return this.freeBetAmount;
    }

    public final Integer getFreebetType() {
        return this.freebetType;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final List<Detail> getDetails() {
        return this.details;
    }

    public final void setDetails(List<Detail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.details = list;
    }

    public final String getBetId() {
        return this.betId;
    }

    public final int getBetType() {
        return this.betType;
    }

    public final int getPage() {
        return this.page;
    }

    public final Float getWin() {
        return this.win;
    }

    public final Cashout getCashout() {
        return this.cashout;
    }

    public final TaxesData getTaxesData() {
        return this.taxesData;
    }

    public final boolean getShareable() {
        return this.shareable;
    }

    public final RiskFreeBetReturnType getReturnType() {
        return this.returnType;
    }

    public final BonusType getBonusType() {
        return this.bonusType;
    }

    public final Double getReturnAmount() {
        return this.returnAmount;
    }
}
