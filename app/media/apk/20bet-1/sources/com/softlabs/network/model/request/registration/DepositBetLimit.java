package com.softlabs.network.model.request.registration;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: RegistrationRequestBody.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/request/registration/DepositBetLimit;", "", "amount", "", "periodType", "", TypedValues.CycleType.S_WAVE_PERIOD, "(JII)V", "getAmount", "()J", "getPeriod", "()I", "getPeriodType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DepositBetLimit {
    private final long amount;
    private final int period;
    private final int periodType;

    public static /* synthetic */ DepositBetLimit copy$default(DepositBetLimit depositBetLimit, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = depositBetLimit.amount;
        }
        if ((i3 & 2) != 0) {
            i = depositBetLimit.periodType;
        }
        if ((i3 & 4) != 0) {
            i2 = depositBetLimit.period;
        }
        return depositBetLimit.copy(j, i, i2);
    }

    public final long component1() {
        return this.amount;
    }

    public final int component2() {
        return this.periodType;
    }

    public final int component3() {
        return this.period;
    }

    public final DepositBetLimit copy(long j, int i, int i2) {
        return new DepositBetLimit(j, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DepositBetLimit) {
            DepositBetLimit depositBetLimit = (DepositBetLimit) obj;
            return this.amount == depositBetLimit.amount && this.periodType == depositBetLimit.periodType && this.period == depositBetLimit.period;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.amount) * 31) + this.periodType) * 31) + this.period;
    }

    public String toString() {
        long j = this.amount;
        int i = this.periodType;
        int i2 = this.period;
        return "DepositBetLimit(amount=" + j + ", periodType=" + i + ", period=" + i2 + ")";
    }

    public DepositBetLimit(long j, int i, int i2) {
        this.amount = j;
        this.periodType = i;
        this.period = i2;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final int getPeriodType() {
        return this.periodType;
    }

    public final int getPeriod() {
        return this.period;
    }
}
