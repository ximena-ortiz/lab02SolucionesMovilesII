package com.softlabs.network.model.response.bet_limits;

import io.sentry.cache.EnvelopeCache;
import kotlin.Metadata;
/* compiled from: BetLimitConfigurations.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/response/bet_limits/BetLimits;", "", "deposit", "", "loss", EnvelopeCache.PREFIX_CURRENT_SESSION_FILE, "balance", "singleBet", "wagerPerPeriod", "(ZZZZZZ)V", "getBalance", "()Z", "getDeposit", "getLoss", "getSession", "getSingleBet", "getWagerPerPeriod", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimits {
    private final boolean balance;
    private final boolean deposit;
    private final boolean loss;
    private final boolean session;
    private final boolean singleBet;
    private final boolean wagerPerPeriod;

    public static /* synthetic */ BetLimits copy$default(BetLimits betLimits, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = betLimits.deposit;
        }
        if ((i & 2) != 0) {
            z2 = betLimits.loss;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = betLimits.session;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = betLimits.balance;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = betLimits.singleBet;
        }
        boolean z10 = z5;
        if ((i & 32) != 0) {
            z6 = betLimits.wagerPerPeriod;
        }
        return betLimits.copy(z, z7, z8, z9, z10, z6);
    }

    public final boolean component1() {
        return this.deposit;
    }

    public final boolean component2() {
        return this.loss;
    }

    public final boolean component3() {
        return this.session;
    }

    public final boolean component4() {
        return this.balance;
    }

    public final boolean component5() {
        return this.singleBet;
    }

    public final boolean component6() {
        return this.wagerPerPeriod;
    }

    public final BetLimits copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new BetLimits(z, z2, z3, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetLimits) {
            BetLimits betLimits = (BetLimits) obj;
            return this.deposit == betLimits.deposit && this.loss == betLimits.loss && this.session == betLimits.session && this.balance == betLimits.balance && this.singleBet == betLimits.singleBet && this.wagerPerPeriod == betLimits.wagerPerPeriod;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public int hashCode() {
        boolean z = this.deposit;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.loss;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r22 = this.session;
        int i4 = r22;
        if (r22 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r23 = this.balance;
        int i6 = r23;
        if (r23 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        ?? r24 = this.singleBet;
        int i8 = r24;
        if (r24 != 0) {
            i8 = 1;
        }
        int i9 = (i7 + i8) * 31;
        boolean z2 = this.wagerPerPeriod;
        return i9 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        boolean z = this.deposit;
        boolean z2 = this.loss;
        boolean z3 = this.session;
        boolean z4 = this.balance;
        boolean z5 = this.singleBet;
        boolean z6 = this.wagerPerPeriod;
        return "BetLimits(deposit=" + z + ", loss=" + z2 + ", session=" + z3 + ", balance=" + z4 + ", singleBet=" + z5 + ", wagerPerPeriod=" + z6 + ")";
    }

    public BetLimits(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.deposit = z;
        this.loss = z2;
        this.session = z3;
        this.balance = z4;
        this.singleBet = z5;
        this.wagerPerPeriod = z6;
    }

    public final boolean getDeposit() {
        return this.deposit;
    }

    public final boolean getLoss() {
        return this.loss;
    }

    public final boolean getSession() {
        return this.session;
    }

    public final boolean getBalance() {
        return this.balance;
    }

    public final boolean getSingleBet() {
        return this.singleBet;
    }

    public final boolean getWagerPerPeriod() {
        return this.wagerPerPeriod;
    }
}
