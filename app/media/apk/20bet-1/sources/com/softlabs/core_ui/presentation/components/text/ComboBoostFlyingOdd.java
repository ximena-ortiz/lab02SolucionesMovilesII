package com.softlabs.core_ui.presentation.components.text;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
/* compiled from: FlyingText.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/core_ui/presentation/components/text/ComboBoostFlyingOdd;", "", GlobalKt.STORY_POSITION, "", "totalCount", "odd", "", "(IIF)V", "getOdd", "()F", "getPosition", "()I", "getTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComboBoostFlyingOdd {
    public static final int $stable = 0;
    private final float odd;
    private final int position;
    private final int totalCount;

    public static /* synthetic */ ComboBoostFlyingOdd copy$default(ComboBoostFlyingOdd comboBoostFlyingOdd, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = comboBoostFlyingOdd.position;
        }
        if ((i3 & 2) != 0) {
            i2 = comboBoostFlyingOdd.totalCount;
        }
        if ((i3 & 4) != 0) {
            f = comboBoostFlyingOdd.odd;
        }
        return comboBoostFlyingOdd.copy(i, i2, f);
    }

    public final int component1() {
        return this.position;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final float component3() {
        return this.odd;
    }

    public final ComboBoostFlyingOdd copy(int i, int i2, float f) {
        return new ComboBoostFlyingOdd(i, i2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComboBoostFlyingOdd) {
            ComboBoostFlyingOdd comboBoostFlyingOdd = (ComboBoostFlyingOdd) obj;
            return this.position == comboBoostFlyingOdd.position && this.totalCount == comboBoostFlyingOdd.totalCount && Float.compare(this.odd, comboBoostFlyingOdd.odd) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((this.position * 31) + this.totalCount) * 31) + Float.floatToIntBits(this.odd);
    }

    public String toString() {
        int i = this.position;
        int i2 = this.totalCount;
        float f = this.odd;
        return "ComboBoostFlyingOdd(position=" + i + ", totalCount=" + i2 + ", odd=" + f + ")";
    }

    public ComboBoostFlyingOdd(int i, int i2, float f) {
        this.position = i;
        this.totalCount = i2;
        this.odd = f;
    }

    public final float getOdd() {
        return this.odd;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }
}
