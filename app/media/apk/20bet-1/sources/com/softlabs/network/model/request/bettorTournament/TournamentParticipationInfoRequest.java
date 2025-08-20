package com.softlabs.network.model.request.bettorTournament;

import kotlin.Metadata;
/* compiled from: TournamentParticipationInfoRequest.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;", "", "tournamentId", "", "value", "", "(IZ)V", "getTournamentId", "()I", "getValue", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TournamentParticipationInfoRequest {
    private final int tournamentId;
    private final boolean value;

    public static /* synthetic */ TournamentParticipationInfoRequest copy$default(TournamentParticipationInfoRequest tournamentParticipationInfoRequest, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tournamentParticipationInfoRequest.tournamentId;
        }
        if ((i2 & 2) != 0) {
            z = tournamentParticipationInfoRequest.value;
        }
        return tournamentParticipationInfoRequest.copy(i, z);
    }

    public final int component1() {
        return this.tournamentId;
    }

    public final boolean component2() {
        return this.value;
    }

    public final TournamentParticipationInfoRequest copy(int i, boolean z) {
        return new TournamentParticipationInfoRequest(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TournamentParticipationInfoRequest) {
            TournamentParticipationInfoRequest tournamentParticipationInfoRequest = (TournamentParticipationInfoRequest) obj;
            return this.tournamentId == tournamentParticipationInfoRequest.tournamentId && this.value == tournamentParticipationInfoRequest.value;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.tournamentId * 31;
        boolean z = this.value;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return i + i2;
    }

    public String toString() {
        int i = this.tournamentId;
        boolean z = this.value;
        return "TournamentParticipationInfoRequest(tournamentId=" + i + ", value=" + z + ")";
    }

    public TournamentParticipationInfoRequest(int i, boolean z) {
        this.tournamentId = i;
        this.value = z;
    }

    public final int getTournamentId() {
        return this.tournamentId;
    }

    public final boolean getValue() {
        return this.value;
    }
}
