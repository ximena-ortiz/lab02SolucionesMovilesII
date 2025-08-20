package com.softlabs.socket.domain.model.payload;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: AccountBalanceChangedPayload.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "", "accountId", "", "amount", "", "casinoBonusAmount", "sportsBonusSum", "availableForWithdrawal", "(JFJJF)V", "getAccountId", "()J", "getAmount", "()F", "getAvailableForWithdrawal", "getCasinoBonusAmount", "getSportsBonusSum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AccountBalanceChangedPayload {
    private final long accountId;
    private final float amount;
    private final float availableForWithdrawal;
    private final long casinoBonusAmount;
    private final long sportsBonusSum;

    public final long component1() {
        return this.accountId;
    }

    public final float component2() {
        return this.amount;
    }

    public final long component3() {
        return this.casinoBonusAmount;
    }

    public final long component4() {
        return this.sportsBonusSum;
    }

    public final float component5() {
        return this.availableForWithdrawal;
    }

    public final AccountBalanceChangedPayload copy(long j, float f, long j2, long j3, float f2) {
        return new AccountBalanceChangedPayload(j, f, j2, j3, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccountBalanceChangedPayload) {
            AccountBalanceChangedPayload accountBalanceChangedPayload = (AccountBalanceChangedPayload) obj;
            return this.accountId == accountBalanceChangedPayload.accountId && Float.compare(this.amount, accountBalanceChangedPayload.amount) == 0 && this.casinoBonusAmount == accountBalanceChangedPayload.casinoBonusAmount && this.sportsBonusSum == accountBalanceChangedPayload.sportsBonusSum && Float.compare(this.availableForWithdrawal, accountBalanceChangedPayload.availableForWithdrawal) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.accountId) * 31) + Float.floatToIntBits(this.amount)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.casinoBonusAmount)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportsBonusSum)) * 31) + Float.floatToIntBits(this.availableForWithdrawal);
    }

    public String toString() {
        long j = this.accountId;
        float f = this.amount;
        long j2 = this.casinoBonusAmount;
        long j3 = this.sportsBonusSum;
        float f2 = this.availableForWithdrawal;
        return "AccountBalanceChangedPayload(accountId=" + j + ", amount=" + f + ", casinoBonusAmount=" + j2 + ", sportsBonusSum=" + j3 + ", availableForWithdrawal=" + f2 + ")";
    }

    public AccountBalanceChangedPayload(long j, float f, long j2, long j3, float f2) {
        this.accountId = j;
        this.amount = f;
        this.casinoBonusAmount = j2;
        this.sportsBonusSum = j3;
        this.availableForWithdrawal = f2;
    }

    public final long getAccountId() {
        return this.accountId;
    }

    public final float getAmount() {
        return this.amount;
    }

    public final long getCasinoBonusAmount() {
        return this.casinoBonusAmount;
    }

    public final long getSportsBonusSum() {
        return this.sportsBonusSum;
    }

    public final float getAvailableForWithdrawal() {
        return this.availableForWithdrawal;
    }
}
