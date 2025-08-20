package com.softlabs.bet20.architecture.features.my_bets.domain.submitCashout;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.network.model.response.CurrentAmountData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SubmitCashoutUseCase.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/submitCashout/CashoutData;", "", MyBetsFragment.ARG_BET_ID, "", GlobalKt.ARG_EVENT_ID, "eventType", "", "currentAmountData", "Lcom/softlabs/network/model/response/CurrentAmountData;", "(JJILcom/softlabs/network/model/response/CurrentAmountData;)V", "getBetId", "()J", "getCurrentAmountData", "()Lcom/softlabs/network/model/response/CurrentAmountData;", "getEventId", "getEventType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CashoutData {
    public static final int $stable = 8;
    private final long betId;
    private final CurrentAmountData currentAmountData;
    private final long eventId;
    private final int eventType;

    public static /* synthetic */ CashoutData copy$default(CashoutData cashoutData, long j, long j2, int i, CurrentAmountData currentAmountData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = cashoutData.betId;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = cashoutData.eventId;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = cashoutData.eventType;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            currentAmountData = cashoutData.currentAmountData;
        }
        return cashoutData.copy(j3, j4, i3, currentAmountData);
    }

    public final long component1() {
        return this.betId;
    }

    public final long component2() {
        return this.eventId;
    }

    public final int component3() {
        return this.eventType;
    }

    public final CurrentAmountData component4() {
        return this.currentAmountData;
    }

    public final CashoutData copy(long j, long j2, int i, CurrentAmountData currentAmountData) {
        Intrinsics.checkNotNullParameter(currentAmountData, "currentAmountData");
        return new CashoutData(j, j2, i, currentAmountData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CashoutData) {
            CashoutData cashoutData = (CashoutData) obj;
            return this.betId == cashoutData.betId && this.eventId == cashoutData.eventId && this.eventType == cashoutData.eventType && Intrinsics.areEqual(this.currentAmountData, cashoutData.currentAmountData);
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.betId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId)) * 31) + this.eventType) * 31) + this.currentAmountData.hashCode();
    }

    public String toString() {
        long j = this.betId;
        long j2 = this.eventId;
        int i = this.eventType;
        CurrentAmountData currentAmountData = this.currentAmountData;
        return "CashoutData(betId=" + j + ", eventId=" + j2 + ", eventType=" + i + ", currentAmountData=" + currentAmountData + ")";
    }

    public CashoutData(long j, long j2, int i, CurrentAmountData currentAmountData) {
        Intrinsics.checkNotNullParameter(currentAmountData, "currentAmountData");
        this.betId = j;
        this.eventId = j2;
        this.eventType = i;
        this.currentAmountData = currentAmountData;
    }

    public final long getBetId() {
        return this.betId;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final CurrentAmountData getCurrentAmountData() {
        return this.currentAmountData;
    }
}
