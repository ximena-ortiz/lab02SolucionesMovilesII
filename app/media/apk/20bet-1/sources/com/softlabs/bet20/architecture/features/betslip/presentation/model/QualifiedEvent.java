package com.softlabs.bet20.architecture.features.betslip.presentation.model;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
/* compiled from: QualifiedEvent.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/QualifiedEvent;", "", "oddValue", "", GlobalKt.STORY_POSITION, "", "maxPosition", "minSelections", "(FIII)V", "getMaxPosition", "()I", "getMinSelections", "getOddValue", "()F", "getPosition", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class QualifiedEvent {
    public static final int $stable = 0;
    private final int maxPosition;
    private final int minSelections;
    private final float oddValue;
    private final int position;

    public static /* synthetic */ QualifiedEvent copy$default(QualifiedEvent qualifiedEvent, float f, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = qualifiedEvent.oddValue;
        }
        if ((i4 & 2) != 0) {
            i = qualifiedEvent.position;
        }
        if ((i4 & 4) != 0) {
            i2 = qualifiedEvent.maxPosition;
        }
        if ((i4 & 8) != 0) {
            i3 = qualifiedEvent.minSelections;
        }
        return qualifiedEvent.copy(f, i, i2, i3);
    }

    public final float component1() {
        return this.oddValue;
    }

    public final int component2() {
        return this.position;
    }

    public final int component3() {
        return this.maxPosition;
    }

    public final int component4() {
        return this.minSelections;
    }

    public final QualifiedEvent copy(float f, int i, int i2, int i3) {
        return new QualifiedEvent(f, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QualifiedEvent) {
            QualifiedEvent qualifiedEvent = (QualifiedEvent) obj;
            return Float.compare(this.oddValue, qualifiedEvent.oddValue) == 0 && this.position == qualifiedEvent.position && this.maxPosition == qualifiedEvent.maxPosition && this.minSelections == qualifiedEvent.minSelections;
        }
        return false;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.oddValue) * 31) + this.position) * 31) + this.maxPosition) * 31) + this.minSelections;
    }

    public String toString() {
        float f = this.oddValue;
        int i = this.position;
        int i2 = this.maxPosition;
        int i3 = this.minSelections;
        return "QualifiedEvent(oddValue=" + f + ", position=" + i + ", maxPosition=" + i2 + ", minSelections=" + i3 + ")";
    }

    public QualifiedEvent(float f, int i, int i2, int i3) {
        this.oddValue = f;
        this.position = i;
        this.maxPosition = i2;
        this.minSelections = i3;
    }

    public final float getOddValue() {
        return this.oddValue;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getMaxPosition() {
        return this.maxPosition;
    }

    public final int getMinSelections() {
        return this.minSelections;
    }
}
