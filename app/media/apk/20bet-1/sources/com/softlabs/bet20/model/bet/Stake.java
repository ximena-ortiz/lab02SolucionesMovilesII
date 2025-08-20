package com.softlabs.bet20.model.bet;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Stake.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/softlabs/bet20/model/bet/Stake;", "", "amount", "", "stakeType", "", "id", "", "selected", "", "(FILjava/lang/Long;Z)V", "getAmount", "()F", "setAmount", "(F)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSelected", "()Z", "setSelected", "(Z)V", "getStakeType", "()I", "component1", "component2", "component3", "component4", "copy", "(FILjava/lang/Long;Z)Lcom/softlabs/bet20/model/bet/Stake;", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Stake {
    public static final int $stable = 8;
    private float amount;
    private final Long id;
    private boolean selected;
    private final int stakeType;

    public static /* synthetic */ Stake copy$default(Stake stake, float f, int i, Long l, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = stake.amount;
        }
        if ((i2 & 2) != 0) {
            i = stake.stakeType;
        }
        if ((i2 & 4) != 0) {
            l = stake.id;
        }
        if ((i2 & 8) != 0) {
            z = stake.selected;
        }
        return stake.copy(f, i, l, z);
    }

    public final float component1() {
        return this.amount;
    }

    public final int component2() {
        return this.stakeType;
    }

    public final Long component3() {
        return this.id;
    }

    public final boolean component4() {
        return this.selected;
    }

    public final Stake copy(float f, int i, Long l, boolean z) {
        return new Stake(f, i, l, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Stake) {
            Stake stake = (Stake) obj;
            return Float.compare(this.amount, stake.amount) == 0 && this.stakeType == stake.stakeType && Intrinsics.areEqual(this.id, stake.id) && this.selected == stake.selected;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int floatToIntBits = ((Float.floatToIntBits(this.amount) * 31) + this.stakeType) * 31;
        Long l = this.id;
        int hashCode = (floatToIntBits + (l == null ? 0 : l.hashCode())) * 31;
        boolean z = this.selected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        float f = this.amount;
        int i = this.stakeType;
        Long l = this.id;
        boolean z = this.selected;
        return "Stake(amount=" + f + ", stakeType=" + i + ", id=" + l + ", selected=" + z + ")";
    }

    public Stake(float f, int i, Long l, boolean z) {
        this.amount = f;
        this.stakeType = i;
        this.id = l;
        this.selected = z;
    }

    public /* synthetic */ Stake(float f, int i, Long l, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : l, (i2 & 8) != 0 ? false : z);
    }

    public final float getAmount() {
        return this.amount;
    }

    public final void setAmount(float f) {
        this.amount = f;
    }

    public final int getStakeType() {
        return this.stakeType;
    }

    public final Long getId() {
        return this.id;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }
}
