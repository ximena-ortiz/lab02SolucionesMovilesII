package com.softlabs.network.model.response.coupon;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/softlabs/network/model/response/coupon/ClockItem;", "", "matchTime", "", "stoppageTime", "stoppageTimeAnnounced", "remainingTime", "remainingTimeInPeriod", "stopped", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "getMatchTime", "()Ljava/lang/String;", "getRemainingTime", "()Ljava/lang/Object;", "getRemainingTimeInPeriod", "getStoppageTime", "getStoppageTimeAnnounced", "getStopped", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ClockItem {
    private final String matchTime;
    private final Object remainingTime;
    private final Object remainingTimeInPeriod;
    private final String stoppageTime;
    private final Object stoppageTimeAnnounced;
    private final Object stopped;

    public static /* synthetic */ ClockItem copy$default(ClockItem clockItem, String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5) {
        if ((i & 1) != 0) {
            str = clockItem.matchTime;
        }
        if ((i & 2) != 0) {
            str2 = clockItem.stoppageTime;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            obj = clockItem.stoppageTimeAnnounced;
        }
        Object obj6 = obj;
        if ((i & 8) != 0) {
            obj2 = clockItem.remainingTime;
        }
        Object obj7 = obj2;
        if ((i & 16) != 0) {
            obj3 = clockItem.remainingTimeInPeriod;
        }
        Object obj8 = obj3;
        if ((i & 32) != 0) {
            obj4 = clockItem.stopped;
        }
        return clockItem.copy(str, str3, obj6, obj7, obj8, obj4);
    }

    public final String component1() {
        return this.matchTime;
    }

    public final String component2() {
        return this.stoppageTime;
    }

    public final Object component3() {
        return this.stoppageTimeAnnounced;
    }

    public final Object component4() {
        return this.remainingTime;
    }

    public final Object component5() {
        return this.remainingTimeInPeriod;
    }

    public final Object component6() {
        return this.stopped;
    }

    public final ClockItem copy(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        return new ClockItem(str, str2, obj, obj2, obj3, obj4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClockItem) {
            ClockItem clockItem = (ClockItem) obj;
            return Intrinsics.areEqual(this.matchTime, clockItem.matchTime) && Intrinsics.areEqual(this.stoppageTime, clockItem.stoppageTime) && Intrinsics.areEqual(this.stoppageTimeAnnounced, clockItem.stoppageTimeAnnounced) && Intrinsics.areEqual(this.remainingTime, clockItem.remainingTime) && Intrinsics.areEqual(this.remainingTimeInPeriod, clockItem.remainingTimeInPeriod) && Intrinsics.areEqual(this.stopped, clockItem.stopped);
        }
        return false;
    }

    public int hashCode() {
        String str = this.matchTime;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stoppageTime;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.stoppageTimeAnnounced;
        int hashCode3 = (hashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.remainingTime;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.remainingTimeInPeriod;
        int hashCode5 = (hashCode4 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.stopped;
        return hashCode5 + (obj4 != null ? obj4.hashCode() : 0);
    }

    public String toString() {
        String str = this.matchTime;
        String str2 = this.stoppageTime;
        Object obj = this.stoppageTimeAnnounced;
        Object obj2 = this.remainingTime;
        Object obj3 = this.remainingTimeInPeriod;
        Object obj4 = this.stopped;
        return "ClockItem(matchTime=" + str + ", stoppageTime=" + str2 + ", stoppageTimeAnnounced=" + obj + ", remainingTime=" + obj2 + ", remainingTimeInPeriod=" + obj3 + ", stopped=" + obj4 + ")";
    }

    public ClockItem(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.matchTime = str;
        this.stoppageTime = str2;
        this.stoppageTimeAnnounced = obj;
        this.remainingTime = obj2;
        this.remainingTimeInPeriod = obj3;
        this.stopped = obj4;
    }

    public final String getMatchTime() {
        return this.matchTime;
    }

    public final String getStoppageTime() {
        return this.stoppageTime;
    }

    public final Object getStoppageTimeAnnounced() {
        return this.stoppageTimeAnnounced;
    }

    public final Object getRemainingTime() {
        return this.remainingTime;
    }

    public final Object getRemainingTimeInPeriod() {
        return this.remainingTimeInPeriod;
    }

    public final Object getStopped() {
        return this.stopped;
    }
}
