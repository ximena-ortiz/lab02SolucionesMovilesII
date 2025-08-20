package com.softlabs.network.model.response.bet;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.request.bet.BetDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MakeBetResponseDataModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J^\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\nHÖ\u0001R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/softlabs/network/model/response/bet/MakeBetResponseDataModel;", "", "couponId", "", "wrongBets", "", "Lcom/softlabs/network/model/request/bet/BetDataModel;", "errorCode", "", "availableToBet", "", "apiErrorCode", "minTotalStake", "", "countRequirements", "(JLjava/util/List;ILjava/lang/String;IFLjava/lang/Integer;)V", "getApiErrorCode", "()I", "getAvailableToBet", "()Ljava/lang/String;", "getCountRequirements", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCouponId", "()J", "getErrorCode", "getMinTotalStake", "()F", "getWrongBets", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/util/List;ILjava/lang/String;IFLjava/lang/Integer;)Lcom/softlabs/network/model/response/bet/MakeBetResponseDataModel;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MakeBetResponseDataModel {
    private final int apiErrorCode;
    @SerializedName("available_to_bet")
    private final String availableToBet;
    @SerializedName("count_requirements")
    private final Integer countRequirements;
    private final long couponId;
    private final int errorCode;
    @SerializedName("min_total_stake")
    private final float minTotalStake;
    private final List<BetDataModel> wrongBets;

    public final long component1() {
        return this.couponId;
    }

    public final List<BetDataModel> component2() {
        return this.wrongBets;
    }

    public final int component3() {
        return this.errorCode;
    }

    public final String component4() {
        return this.availableToBet;
    }

    public final int component5() {
        return this.apiErrorCode;
    }

    public final float component6() {
        return this.minTotalStake;
    }

    public final Integer component7() {
        return this.countRequirements;
    }

    public final MakeBetResponseDataModel copy(long j, List<BetDataModel> wrongBets, int i, String str, int i2, float f, Integer num) {
        Intrinsics.checkNotNullParameter(wrongBets, "wrongBets");
        return new MakeBetResponseDataModel(j, wrongBets, i, str, i2, f, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MakeBetResponseDataModel) {
            MakeBetResponseDataModel makeBetResponseDataModel = (MakeBetResponseDataModel) obj;
            return this.couponId == makeBetResponseDataModel.couponId && Intrinsics.areEqual(this.wrongBets, makeBetResponseDataModel.wrongBets) && this.errorCode == makeBetResponseDataModel.errorCode && Intrinsics.areEqual(this.availableToBet, makeBetResponseDataModel.availableToBet) && this.apiErrorCode == makeBetResponseDataModel.apiErrorCode && Float.compare(this.minTotalStake, makeBetResponseDataModel.minTotalStake) == 0 && Intrinsics.areEqual(this.countRequirements, makeBetResponseDataModel.countRequirements);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.couponId) * 31) + this.wrongBets.hashCode()) * 31) + this.errorCode) * 31;
        String str = this.availableToBet;
        int hashCode = (((((m + (str == null ? 0 : str.hashCode())) * 31) + this.apiErrorCode) * 31) + Float.floatToIntBits(this.minTotalStake)) * 31;
        Integer num = this.countRequirements;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        long j = this.couponId;
        List<BetDataModel> list = this.wrongBets;
        int i = this.errorCode;
        String str = this.availableToBet;
        int i2 = this.apiErrorCode;
        float f = this.minTotalStake;
        Integer num = this.countRequirements;
        return "MakeBetResponseDataModel(couponId=" + j + ", wrongBets=" + list + ", errorCode=" + i + ", availableToBet=" + str + ", apiErrorCode=" + i2 + ", minTotalStake=" + f + ", countRequirements=" + num + ")";
    }

    public MakeBetResponseDataModel(long j, List<BetDataModel> wrongBets, int i, String str, int i2, float f, Integer num) {
        Intrinsics.checkNotNullParameter(wrongBets, "wrongBets");
        this.couponId = j;
        this.wrongBets = wrongBets;
        this.errorCode = i;
        this.availableToBet = str;
        this.apiErrorCode = i2;
        this.minTotalStake = f;
        this.countRequirements = num;
    }

    public /* synthetic */ MakeBetResponseDataModel(long j, List list, int i, String str, int i2, float f, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, list, i, (i3 & 8) != 0 ? null : str, i2, f, (i3 & 64) != 0 ? null : num);
    }

    public final long getCouponId() {
        return this.couponId;
    }

    public final List<BetDataModel> getWrongBets() {
        return this.wrongBets;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getAvailableToBet() {
        return this.availableToBet;
    }

    public final int getApiErrorCode() {
        return this.apiErrorCode;
    }

    public final float getMinTotalStake() {
        return this.minTotalStake;
    }

    public final Integer getCountRequirements() {
        return this.countRequirements;
    }
}
