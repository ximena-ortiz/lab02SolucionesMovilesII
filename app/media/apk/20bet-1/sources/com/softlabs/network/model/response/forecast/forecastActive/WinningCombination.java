package com.softlabs.network.model.response.forecast.forecastActive;

import kotlin.Metadata;
/* compiled from: WinningCombination.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/WinningCombination;", "", "count", "", "prize", "(II)V", "getCount", "()I", "getPrize", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WinningCombination {
    private final int count;
    private final int prize;

    public static /* synthetic */ WinningCombination copy$default(WinningCombination winningCombination, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = winningCombination.count;
        }
        if ((i3 & 2) != 0) {
            i2 = winningCombination.prize;
        }
        return winningCombination.copy(i, i2);
    }

    public final int component1() {
        return this.count;
    }

    public final int component2() {
        return this.prize;
    }

    public final WinningCombination copy(int i, int i2) {
        return new WinningCombination(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WinningCombination) {
            WinningCombination winningCombination = (WinningCombination) obj;
            return this.count == winningCombination.count && this.prize == winningCombination.prize;
        }
        return false;
    }

    public int hashCode() {
        return (this.count * 31) + this.prize;
    }

    public String toString() {
        int i = this.count;
        int i2 = this.prize;
        return "WinningCombination(count=" + i + ", prize=" + i2 + ")";
    }

    public WinningCombination(int i, int i2) {
        this.count = i;
        this.prize = i2;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getPrize() {
        return this.prize;
    }
}
