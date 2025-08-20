package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDomainModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponDomainModel;", "", "bets", "", "Lcom/softlabs/bet20/architecture/features/coupon/domain/BetInCouponDomainModule;", "betsCount", "", "outcomesStatus", "sumOddsCoupon", "", "comboBoost", "Lcom/softlabs/bet20/architecture/features/coupon/domain/ComboBoostDomainModel;", "(Ljava/util/List;IIDLcom/softlabs/bet20/architecture/features/coupon/domain/ComboBoostDomainModel;)V", "getBets", "()Ljava/util/List;", "getBetsCount", "()I", "getComboBoost", "()Lcom/softlabs/bet20/architecture/features/coupon/domain/ComboBoostDomainModel;", "getOutcomesStatus", "getSumOddsCoupon", "()D", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponDomainModel {
    public static final int $stable = 8;
    private final List<BetInCouponDomainModule> bets;
    private final int betsCount;
    private final ComboBoostDomainModel comboBoost;
    private final int outcomesStatus;
    private final double sumOddsCoupon;

    public static /* synthetic */ CouponDomainModel copy$default(CouponDomainModel couponDomainModel, List list, int i, int i2, double d, ComboBoostDomainModel comboBoostDomainModel, int i3, Object obj) {
        List<BetInCouponDomainModule> list2 = list;
        if ((i3 & 1) != 0) {
            list2 = couponDomainModel.bets;
        }
        if ((i3 & 2) != 0) {
            i = couponDomainModel.betsCount;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = couponDomainModel.outcomesStatus;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            d = couponDomainModel.sumOddsCoupon;
        }
        double d2 = d;
        if ((i3 & 16) != 0) {
            comboBoostDomainModel = couponDomainModel.comboBoost;
        }
        return couponDomainModel.copy(list2, i4, i5, d2, comboBoostDomainModel);
    }

    public final List<BetInCouponDomainModule> component1() {
        return this.bets;
    }

    public final int component2() {
        return this.betsCount;
    }

    public final int component3() {
        return this.outcomesStatus;
    }

    public final double component4() {
        return this.sumOddsCoupon;
    }

    public final ComboBoostDomainModel component5() {
        return this.comboBoost;
    }

    public final CouponDomainModel copy(List<BetInCouponDomainModule> list, int i, int i2, double d, ComboBoostDomainModel comboBoostDomainModel) {
        return new CouponDomainModel(list, i, i2, d, comboBoostDomainModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponDomainModel) {
            CouponDomainModel couponDomainModel = (CouponDomainModel) obj;
            return Intrinsics.areEqual(this.bets, couponDomainModel.bets) && this.betsCount == couponDomainModel.betsCount && this.outcomesStatus == couponDomainModel.outcomesStatus && Double.compare(this.sumOddsCoupon, couponDomainModel.sumOddsCoupon) == 0 && Intrinsics.areEqual(this.comboBoost, couponDomainModel.comboBoost);
        }
        return false;
    }

    public int hashCode() {
        List<BetInCouponDomainModule> list = this.bets;
        int hashCode = (((((((list == null ? 0 : list.hashCode()) * 31) + this.betsCount) * 31) + this.outcomesStatus) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sumOddsCoupon)) * 31;
        ComboBoostDomainModel comboBoostDomainModel = this.comboBoost;
        return hashCode + (comboBoostDomainModel != null ? comboBoostDomainModel.hashCode() : 0);
    }

    public String toString() {
        List<BetInCouponDomainModule> list = this.bets;
        int i = this.betsCount;
        int i2 = this.outcomesStatus;
        double d = this.sumOddsCoupon;
        ComboBoostDomainModel comboBoostDomainModel = this.comboBoost;
        return "CouponDomainModel(bets=" + list + ", betsCount=" + i + ", outcomesStatus=" + i2 + ", sumOddsCoupon=" + d + ", comboBoost=" + comboBoostDomainModel + ")";
    }

    public CouponDomainModel(List<BetInCouponDomainModule> list, int i, int i2, double d, ComboBoostDomainModel comboBoostDomainModel) {
        this.bets = list;
        this.betsCount = i;
        this.outcomesStatus = i2;
        this.sumOddsCoupon = d;
        this.comboBoost = comboBoostDomainModel;
    }

    public final List<BetInCouponDomainModule> getBets() {
        return this.bets;
    }

    public final int getBetsCount() {
        return this.betsCount;
    }

    public final int getOutcomesStatus() {
        return this.outcomesStatus;
    }

    public final double getSumOddsCoupon() {
        return this.sumOddsCoupon;
    }

    public final ComboBoostDomainModel getComboBoost() {
        return this.comboBoost;
    }
}
