package com.softlabs.network.model.response.bet_limits;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitPeriods.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/softlabs/network/model/response/bet_limits/BetLimitItem;", "", TypedValues.CycleType.S_WAVE_PERIOD, "", "periodType", "text", "", "(IILjava/lang/String;)V", "getPeriod", "()I", "getPeriodType", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitItem {
    private final int period;
    private final int periodType;
    private final String text;

    public static /* synthetic */ BetLimitItem copy$default(BetLimitItem betLimitItem, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = betLimitItem.period;
        }
        if ((i3 & 2) != 0) {
            i2 = betLimitItem.periodType;
        }
        if ((i3 & 4) != 0) {
            str = betLimitItem.text;
        }
        return betLimitItem.copy(i, i2, str);
    }

    public final int component1() {
        return this.period;
    }

    public final int component2() {
        return this.periodType;
    }

    public final String component3() {
        return this.text;
    }

    public final BetLimitItem copy(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BetLimitItem(i, i2, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetLimitItem) {
            BetLimitItem betLimitItem = (BetLimitItem) obj;
            return this.period == betLimitItem.period && this.periodType == betLimitItem.periodType && Intrinsics.areEqual(this.text, betLimitItem.text);
        }
        return false;
    }

    public int hashCode() {
        return (((this.period * 31) + this.periodType) * 31) + this.text.hashCode();
    }

    public String toString() {
        int i = this.period;
        int i2 = this.periodType;
        String str = this.text;
        return "BetLimitItem(period=" + i + ", periodType=" + i2 + ", text=" + str + ")";
    }

    public BetLimitItem(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.period = i;
        this.periodType = i2;
        this.text = text;
    }

    public final int getPeriod() {
        return this.period;
    }

    public final int getPeriodType() {
        return this.periodType;
    }

    public final String getText() {
        return this.text;
    }
}
