package com.softlabs.network.model.response.coupon;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/response/coupon/PeriodItem;", "", "type", "number", "", "team1Score", "team2Score", "matchStatusCode", "(Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getMatchStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumber", "getTeam1Score", "getTeam2Score", "getType", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/coupon/PeriodItem;", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PeriodItem {
    private final Integer matchStatusCode;
    private final Integer number;
    private final Integer team1Score;
    private final Integer team2Score;
    private final Object type;

    public static /* synthetic */ PeriodItem copy$default(PeriodItem periodItem, Object obj, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = periodItem.type;
        }
        if ((i & 2) != 0) {
            num = periodItem.number;
        }
        Integer num5 = num;
        if ((i & 4) != 0) {
            num2 = periodItem.team1Score;
        }
        Integer num6 = num2;
        if ((i & 8) != 0) {
            num3 = periodItem.team2Score;
        }
        Integer num7 = num3;
        if ((i & 16) != 0) {
            num4 = periodItem.matchStatusCode;
        }
        return periodItem.copy(obj, num5, num6, num7, num4);
    }

    public final Object component1() {
        return this.type;
    }

    public final Integer component2() {
        return this.number;
    }

    public final Integer component3() {
        return this.team1Score;
    }

    public final Integer component4() {
        return this.team2Score;
    }

    public final Integer component5() {
        return this.matchStatusCode;
    }

    public final PeriodItem copy(Object obj, Integer num, Integer num2, Integer num3, Integer num4) {
        return new PeriodItem(obj, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PeriodItem) {
            PeriodItem periodItem = (PeriodItem) obj;
            return Intrinsics.areEqual(this.type, periodItem.type) && Intrinsics.areEqual(this.number, periodItem.number) && Intrinsics.areEqual(this.team1Score, periodItem.team1Score) && Intrinsics.areEqual(this.team2Score, periodItem.team2Score) && Intrinsics.areEqual(this.matchStatusCode, periodItem.matchStatusCode);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.type;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Integer num = this.number;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.team1Score;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.team2Score;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.matchStatusCode;
        return hashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        Object obj = this.type;
        Integer num = this.number;
        Integer num2 = this.team1Score;
        Integer num3 = this.team2Score;
        Integer num4 = this.matchStatusCode;
        return "PeriodItem(type=" + obj + ", number=" + num + ", team1Score=" + num2 + ", team2Score=" + num3 + ", matchStatusCode=" + num4 + ")";
    }

    public PeriodItem(Object obj, Integer num, Integer num2, Integer num3, Integer num4) {
        this.type = obj;
        this.number = num;
        this.team1Score = num2;
        this.team2Score = num3;
        this.matchStatusCode = num4;
    }

    public final Object getType() {
        return this.type;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final Integer getTeam1Score() {
        return this.team1Score;
    }

    public final Integer getTeam2Score() {
        return this.team2Score;
    }

    public final Integer getMatchStatusCode() {
        return this.matchStatusCode;
    }
}
