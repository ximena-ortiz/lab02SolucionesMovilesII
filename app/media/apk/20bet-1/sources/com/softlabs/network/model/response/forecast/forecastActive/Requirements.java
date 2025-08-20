package com.softlabs.network.model.response.forecast.forecastActive;

import kotlin.Metadata;
/* compiled from: Requirements.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/Requirements;", "", "days", "", "deposit", "", "(IF)V", "getDays", "()I", "getDeposit", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Requirements {
    private final int days;
    private final float deposit;

    public static /* synthetic */ Requirements copy$default(Requirements requirements, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = requirements.days;
        }
        if ((i2 & 2) != 0) {
            f = requirements.deposit;
        }
        return requirements.copy(i, f);
    }

    public final int component1() {
        return this.days;
    }

    public final float component2() {
        return this.deposit;
    }

    public final Requirements copy(int i, float f) {
        return new Requirements(i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Requirements) {
            Requirements requirements = (Requirements) obj;
            return this.days == requirements.days && Float.compare(this.deposit, requirements.deposit) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (this.days * 31) + Float.floatToIntBits(this.deposit);
    }

    public String toString() {
        int i = this.days;
        float f = this.deposit;
        return "Requirements(days=" + i + ", deposit=" + f + ")";
    }

    public Requirements(int i, float f) {
        this.days = i;
        this.deposit = f;
    }

    public final int getDays() {
        return this.days;
    }

    public final float getDeposit() {
        return this.deposit;
    }
}
