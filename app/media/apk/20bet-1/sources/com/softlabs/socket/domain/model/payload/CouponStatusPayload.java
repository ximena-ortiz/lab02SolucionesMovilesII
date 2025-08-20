package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.network.model.response.coupon.CouponBet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponStatusPayload.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\fJ@\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "", "bets", "", "Lcom/softlabs/network/model/response/coupon/CouponBet;", "couponId", "", "rejectCode", "alternativeStake", "", "(Ljava/util/List;ILjava/lang/Integer;Ljava/lang/Float;)V", "getAlternativeStake", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBets", "()Ljava/util/List;", "getCouponId", "()I", "getRejectCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;ILjava/lang/Integer;Ljava/lang/Float;)Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponStatusPayload {
    @SerializedName("alternativeStake")
    private final Float alternativeStake;
    @SerializedName("bets")
    private final List<CouponBet> bets;
    @SerializedName("couponId")
    private final int couponId;
    @SerializedName("rejectCode")
    private final Integer rejectCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CouponStatusPayload copy$default(CouponStatusPayload couponStatusPayload, List list, int i, Integer num, Float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = couponStatusPayload.bets;
        }
        if ((i2 & 2) != 0) {
            i = couponStatusPayload.couponId;
        }
        if ((i2 & 4) != 0) {
            num = couponStatusPayload.rejectCode;
        }
        if ((i2 & 8) != 0) {
            f = couponStatusPayload.alternativeStake;
        }
        return couponStatusPayload.copy(list, i, num, f);
    }

    public final List<CouponBet> component1() {
        return this.bets;
    }

    public final int component2() {
        return this.couponId;
    }

    public final Integer component3() {
        return this.rejectCode;
    }

    public final Float component4() {
        return this.alternativeStake;
    }

    public final CouponStatusPayload copy(List<CouponBet> bets, int i, Integer num, Float f) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        return new CouponStatusPayload(bets, i, num, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponStatusPayload) {
            CouponStatusPayload couponStatusPayload = (CouponStatusPayload) obj;
            return Intrinsics.areEqual(this.bets, couponStatusPayload.bets) && this.couponId == couponStatusPayload.couponId && Intrinsics.areEqual(this.rejectCode, couponStatusPayload.rejectCode) && Intrinsics.areEqual((Object) this.alternativeStake, (Object) couponStatusPayload.alternativeStake);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.bets.hashCode() * 31) + this.couponId) * 31;
        Integer num = this.rejectCode;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.alternativeStake;
        return hashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        List<CouponBet> list = this.bets;
        int i = this.couponId;
        Integer num = this.rejectCode;
        Float f = this.alternativeStake;
        return "CouponStatusPayload(bets=" + list + ", couponId=" + i + ", rejectCode=" + num + ", alternativeStake=" + f + ")";
    }

    public CouponStatusPayload(List<CouponBet> bets, int i, Integer num, Float f) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        this.bets = bets;
        this.couponId = i;
        this.rejectCode = num;
        this.alternativeStake = f;
    }

    public final List<CouponBet> getBets() {
        return this.bets;
    }

    public final int getCouponId() {
        return this.couponId;
    }

    public final Integer getRejectCode() {
        return this.rejectCode;
    }

    public final Float getAlternativeStake() {
        return this.alternativeStake;
    }
}
