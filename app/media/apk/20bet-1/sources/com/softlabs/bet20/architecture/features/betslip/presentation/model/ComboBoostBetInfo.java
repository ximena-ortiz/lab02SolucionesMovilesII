package com.softlabs.bet20.architecture.features.betslip.presentation.model;

import kotlin.Metadata;
/* compiled from: ComboBoostBetInfo.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/ComboBoostBetInfo;", "", "comboBoostAmount", "", "positionBoostAmount", "maxComboBoostAmount", "comboBoostMinOdd", "", "minSelections", "maxSelections", "(IIIFII)V", "getComboBoostAmount", "()I", "getComboBoostMinOdd", "()F", "getMaxComboBoostAmount", "getMaxSelections", "getMinSelections", "getPositionBoostAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ComboBoostBetInfo {
    public static final int $stable = 0;
    private final int comboBoostAmount;
    private final float comboBoostMinOdd;
    private final int maxComboBoostAmount;
    private final int maxSelections;
    private final int minSelections;
    private final int positionBoostAmount;

    public static /* synthetic */ ComboBoostBetInfo copy$default(ComboBoostBetInfo comboBoostBetInfo, int i, int i2, int i3, float f, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = comboBoostBetInfo.comboBoostAmount;
        }
        if ((i6 & 2) != 0) {
            i2 = comboBoostBetInfo.positionBoostAmount;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = comboBoostBetInfo.maxComboBoostAmount;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            f = comboBoostBetInfo.comboBoostMinOdd;
        }
        float f2 = f;
        if ((i6 & 16) != 0) {
            i4 = comboBoostBetInfo.minSelections;
        }
        int i9 = i4;
        if ((i6 & 32) != 0) {
            i5 = comboBoostBetInfo.maxSelections;
        }
        return comboBoostBetInfo.copy(i, i7, i8, f2, i9, i5);
    }

    public final int component1() {
        return this.comboBoostAmount;
    }

    public final int component2() {
        return this.positionBoostAmount;
    }

    public final int component3() {
        return this.maxComboBoostAmount;
    }

    public final float component4() {
        return this.comboBoostMinOdd;
    }

    public final int component5() {
        return this.minSelections;
    }

    public final int component6() {
        return this.maxSelections;
    }

    public final ComboBoostBetInfo copy(int i, int i2, int i3, float f, int i4, int i5) {
        return new ComboBoostBetInfo(i, i2, i3, f, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComboBoostBetInfo) {
            ComboBoostBetInfo comboBoostBetInfo = (ComboBoostBetInfo) obj;
            return this.comboBoostAmount == comboBoostBetInfo.comboBoostAmount && this.positionBoostAmount == comboBoostBetInfo.positionBoostAmount && this.maxComboBoostAmount == comboBoostBetInfo.maxComboBoostAmount && Float.compare(this.comboBoostMinOdd, comboBoostBetInfo.comboBoostMinOdd) == 0 && this.minSelections == comboBoostBetInfo.minSelections && this.maxSelections == comboBoostBetInfo.maxSelections;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.comboBoostAmount * 31) + this.positionBoostAmount) * 31) + this.maxComboBoostAmount) * 31) + Float.floatToIntBits(this.comboBoostMinOdd)) * 31) + this.minSelections) * 31) + this.maxSelections;
    }

    public String toString() {
        int i = this.comboBoostAmount;
        int i2 = this.positionBoostAmount;
        int i3 = this.maxComboBoostAmount;
        float f = this.comboBoostMinOdd;
        int i4 = this.minSelections;
        int i5 = this.maxSelections;
        return "ComboBoostBetInfo(comboBoostAmount=" + i + ", positionBoostAmount=" + i2 + ", maxComboBoostAmount=" + i3 + ", comboBoostMinOdd=" + f + ", minSelections=" + i4 + ", maxSelections=" + i5 + ")";
    }

    public ComboBoostBetInfo(int i, int i2, int i3, float f, int i4, int i5) {
        this.comboBoostAmount = i;
        this.positionBoostAmount = i2;
        this.maxComboBoostAmount = i3;
        this.comboBoostMinOdd = f;
        this.minSelections = i4;
        this.maxSelections = i5;
    }

    public final int getComboBoostAmount() {
        return this.comboBoostAmount;
    }

    public final int getPositionBoostAmount() {
        return this.positionBoostAmount;
    }

    public final int getMaxComboBoostAmount() {
        return this.maxComboBoostAmount;
    }

    public final float getComboBoostMinOdd() {
        return this.comboBoostMinOdd;
    }

    public final int getMinSelections() {
        return this.minSelections;
    }

    public final int getMaxSelections() {
        return this.maxSelections;
    }
}
