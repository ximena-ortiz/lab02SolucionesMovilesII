package com.softlabs.network.model.response.bettorTournaments;

import kotlin.Metadata;
/* compiled from: TournamentParticipationInfoResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "", "tournamentId", "", "value", "(II)V", "getTournamentId", "()I", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TournamentParticipationInfoResponse {
    private final int tournamentId;
    private final int value;

    public static /* synthetic */ TournamentParticipationInfoResponse copy$default(TournamentParticipationInfoResponse tournamentParticipationInfoResponse, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = tournamentParticipationInfoResponse.tournamentId;
        }
        if ((i3 & 2) != 0) {
            i2 = tournamentParticipationInfoResponse.value;
        }
        return tournamentParticipationInfoResponse.copy(i, i2);
    }

    public final int component1() {
        return this.tournamentId;
    }

    public final int component2() {
        return this.value;
    }

    public final TournamentParticipationInfoResponse copy(int i, int i2) {
        return new TournamentParticipationInfoResponse(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TournamentParticipationInfoResponse) {
            TournamentParticipationInfoResponse tournamentParticipationInfoResponse = (TournamentParticipationInfoResponse) obj;
            return this.tournamentId == tournamentParticipationInfoResponse.tournamentId && this.value == tournamentParticipationInfoResponse.value;
        }
        return false;
    }

    public int hashCode() {
        return (this.tournamentId * 31) + this.value;
    }

    public String toString() {
        int i = this.tournamentId;
        int i2 = this.value;
        return "TournamentParticipationInfoResponse(tournamentId=" + i + ", value=" + i2 + ")";
    }

    public TournamentParticipationInfoResponse(int i, int i2) {
        this.tournamentId = i;
        this.value = i2;
    }

    public final int getTournamentId() {
        return this.tournamentId;
    }

    public final int getValue() {
        return this.value;
    }
}
