package com.softlabs.network.model.response.bettorTournaments;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActiveTournamentsResponse.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "", "tournaments", "", "Lcom/softlabs/network/model/response/bettorTournaments/Tournament;", "leaderboards", "Lcom/softlabs/network/model/response/bettorTournaments/Leaderboard;", "authorizedUsers", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentUsers;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAuthorizedUsers", "()Ljava/util/List;", "getLeaderboards", "getTournaments", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ActiveTournamentsResponse {
    private final List<TournamentUsers> authorizedUsers;
    private final List<Leaderboard> leaderboards;
    private final List<Tournament> tournaments;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActiveTournamentsResponse copy$default(ActiveTournamentsResponse activeTournamentsResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = activeTournamentsResponse.tournaments;
        }
        if ((i & 2) != 0) {
            list2 = activeTournamentsResponse.leaderboards;
        }
        if ((i & 4) != 0) {
            list3 = activeTournamentsResponse.authorizedUsers;
        }
        return activeTournamentsResponse.copy(list, list2, list3);
    }

    public final List<Tournament> component1() {
        return this.tournaments;
    }

    public final List<Leaderboard> component2() {
        return this.leaderboards;
    }

    public final List<TournamentUsers> component3() {
        return this.authorizedUsers;
    }

    public final ActiveTournamentsResponse copy(List<Tournament> tournaments, List<Leaderboard> leaderboards, List<TournamentUsers> authorizedUsers) {
        Intrinsics.checkNotNullParameter(tournaments, "tournaments");
        Intrinsics.checkNotNullParameter(leaderboards, "leaderboards");
        Intrinsics.checkNotNullParameter(authorizedUsers, "authorizedUsers");
        return new ActiveTournamentsResponse(tournaments, leaderboards, authorizedUsers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActiveTournamentsResponse) {
            ActiveTournamentsResponse activeTournamentsResponse = (ActiveTournamentsResponse) obj;
            return Intrinsics.areEqual(this.tournaments, activeTournamentsResponse.tournaments) && Intrinsics.areEqual(this.leaderboards, activeTournamentsResponse.leaderboards) && Intrinsics.areEqual(this.authorizedUsers, activeTournamentsResponse.authorizedUsers);
        }
        return false;
    }

    public int hashCode() {
        return (((this.tournaments.hashCode() * 31) + this.leaderboards.hashCode()) * 31) + this.authorizedUsers.hashCode();
    }

    public String toString() {
        List<Tournament> list = this.tournaments;
        List<Leaderboard> list2 = this.leaderboards;
        List<TournamentUsers> list3 = this.authorizedUsers;
        return "ActiveTournamentsResponse(tournaments=" + list + ", leaderboards=" + list2 + ", authorizedUsers=" + list3 + ")";
    }

    public ActiveTournamentsResponse(List<Tournament> tournaments, List<Leaderboard> leaderboards, List<TournamentUsers> authorizedUsers) {
        Intrinsics.checkNotNullParameter(tournaments, "tournaments");
        Intrinsics.checkNotNullParameter(leaderboards, "leaderboards");
        Intrinsics.checkNotNullParameter(authorizedUsers, "authorizedUsers");
        this.tournaments = tournaments;
        this.leaderboards = leaderboards;
        this.authorizedUsers = authorizedUsers;
    }

    public final List<Tournament> getTournaments() {
        return this.tournaments;
    }

    public final List<Leaderboard> getLeaderboards() {
        return this.leaderboards;
    }

    public final List<TournamentUsers> getAuthorizedUsers() {
        return this.authorizedUsers;
    }
}
