package com.softlabs.network.model.response.coupon;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponBet.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010*\u001a\u00020\rHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010!Jv\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0007HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001fR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CouponBet;", "", "id", "", "amount", "", "status", "", "betItems", "", "Lcom/softlabs/network/model/response/coupon/CouponBetItem;", "alternativeStake", "isSingle", "", "freebetId", "freebetType", "rejectCode", "(JFILjava/util/List;Ljava/lang/Float;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "getAlternativeStake", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getAmount", "()F", "getBetItems", "()Ljava/util/List;", "getFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFreebetType", "getId", "()J", "()Z", "getRejectCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JFILjava/util/List;Ljava/lang/Float;ZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/coupon/CouponBet;", "equals", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponBet {
    @SerializedName("alternativeStake")
    private final Float alternativeStake;
    @SerializedName("amount")
    private final float amount;
    @SerializedName("betItems")
    private final List<CouponBetItem> betItems;
    @SerializedName("freebetId")
    private final Long freebetId;
    @SerializedName("freebetType")
    private final Long freebetType;
    @SerializedName("id")
    private final long id;
    @SerializedName("isSingle")
    private final boolean isSingle;
    @SerializedName("rejectCode")
    private final Integer rejectCode;
    @SerializedName("status")
    private final int status;

    public final long component1() {
        return this.id;
    }

    public final float component2() {
        return this.amount;
    }

    public final int component3() {
        return this.status;
    }

    public final List<CouponBetItem> component4() {
        return this.betItems;
    }

    public final Float component5() {
        return this.alternativeStake;
    }

    public final boolean component6() {
        return this.isSingle;
    }

    public final Long component7() {
        return this.freebetId;
    }

    public final Long component8() {
        return this.freebetType;
    }

    public final Integer component9() {
        return this.rejectCode;
    }

    public final CouponBet copy(long j, float f, int i, List<CouponBetItem> betItems, Float f2, boolean z, Long l, Long l2, Integer num) {
        Intrinsics.checkNotNullParameter(betItems, "betItems");
        return new CouponBet(j, f, i, betItems, f2, z, l, l2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponBet) {
            CouponBet couponBet = (CouponBet) obj;
            return this.id == couponBet.id && Float.compare(this.amount, couponBet.amount) == 0 && this.status == couponBet.status && Intrinsics.areEqual(this.betItems, couponBet.betItems) && Intrinsics.areEqual((Object) this.alternativeStake, (Object) couponBet.alternativeStake) && this.isSingle == couponBet.isSingle && Intrinsics.areEqual(this.freebetId, couponBet.freebetId) && Intrinsics.areEqual(this.freebetType, couponBet.freebetType) && Intrinsics.areEqual(this.rejectCode, couponBet.rejectCode);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + Float.floatToIntBits(this.amount)) * 31) + this.status) * 31) + this.betItems.hashCode()) * 31;
        Float f = this.alternativeStake;
        int hashCode = (m + (f == null ? 0 : f.hashCode())) * 31;
        boolean z = this.isSingle;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        Long l = this.freebetId;
        int hashCode2 = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.freebetType;
        int hashCode3 = (hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.rejectCode;
        return hashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        float f = this.amount;
        int i = this.status;
        List<CouponBetItem> list = this.betItems;
        Float f2 = this.alternativeStake;
        boolean z = this.isSingle;
        Long l = this.freebetId;
        Long l2 = this.freebetType;
        Integer num = this.rejectCode;
        return "CouponBet(id=" + j + ", amount=" + f + ", status=" + i + ", betItems=" + list + ", alternativeStake=" + f2 + ", isSingle=" + z + ", freebetId=" + l + ", freebetType=" + l2 + ", rejectCode=" + num + ")";
    }

    public CouponBet(long j, float f, int i, List<CouponBetItem> betItems, Float f2, boolean z, Long l, Long l2, Integer num) {
        Intrinsics.checkNotNullParameter(betItems, "betItems");
        this.id = j;
        this.amount = f;
        this.status = i;
        this.betItems = betItems;
        this.alternativeStake = f2;
        this.isSingle = z;
        this.freebetId = l;
        this.freebetType = l2;
        this.rejectCode = num;
    }

    public final long getId() {
        return this.id;
    }

    public final float getAmount() {
        return this.amount;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<CouponBetItem> getBetItems() {
        return this.betItems;
    }

    public final Float getAlternativeStake() {
        return this.alternativeStake;
    }

    public final boolean isSingle() {
        return this.isSingle;
    }

    public final Long getFreebetId() {
        return this.freebetId;
    }

    public final Long getFreebetType() {
        return this.freebetType;
    }

    public final Integer getRejectCode() {
        return this.rejectCode;
    }
}
