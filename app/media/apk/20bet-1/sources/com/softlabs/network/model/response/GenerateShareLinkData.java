package com.softlabs.network.model.response;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import kotlin.Metadata;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/GenerateShareLinkData;", "", MyBetsFragment.ARG_BET_ID, "", "(J)V", "getBetId", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GenerateShareLinkData {
    private final long betId;

    public static /* synthetic */ GenerateShareLinkData copy$default(GenerateShareLinkData generateShareLinkData, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = generateShareLinkData.betId;
        }
        return generateShareLinkData.copy(j);
    }

    public final long component1() {
        return this.betId;
    }

    public final GenerateShareLinkData copy(long j) {
        return new GenerateShareLinkData(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GenerateShareLinkData) && this.betId == ((GenerateShareLinkData) obj).betId;
    }

    public int hashCode() {
        return EventListDomainData$$ExternalSyntheticBackport0.m(this.betId);
    }

    public String toString() {
        long j = this.betId;
        return "GenerateShareLinkData(betId=" + j + ")";
    }

    public GenerateShareLinkData(long j) {
        this.betId = j;
    }

    public final long getBetId() {
        return this.betId;
    }
}
