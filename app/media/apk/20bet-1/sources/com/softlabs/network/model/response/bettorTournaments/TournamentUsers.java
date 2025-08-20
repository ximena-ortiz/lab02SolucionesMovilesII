package com.softlabs.network.model.response.bettorTournaments;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TournamentUsers.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/response/bettorTournaments/TournamentUsers;", "", "tournamentId", "", "leaderboardId", "nickname", "", "place", "points", "", "possibleWinning", "currency", "alpha3", "(IILjava/lang/String;IFFLjava/lang/String;Ljava/lang/String;)V", "getAlpha3", "()Ljava/lang/String;", "getCurrency", "getLeaderboardId", "()I", "getNickname", "getPlace", "getPoints", "()F", "getPossibleWinning", "getTournamentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TournamentUsers {
    private final String alpha3;
    private final String currency;
    private final int leaderboardId;
    private final String nickname;
    private final int place;
    private final float points;
    private final float possibleWinning;
    private final int tournamentId;

    public final int component1() {
        return this.tournamentId;
    }

    public final int component2() {
        return this.leaderboardId;
    }

    public final String component3() {
        return this.nickname;
    }

    public final int component4() {
        return this.place;
    }

    public final float component5() {
        return this.points;
    }

    public final float component6() {
        return this.possibleWinning;
    }

    public final String component7() {
        return this.currency;
    }

    public final String component8() {
        return this.alpha3;
    }

    public final TournamentUsers copy(int i, int i2, String nickname, int i3, float f, float f2, String currency, String alpha3) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(alpha3, "alpha3");
        return new TournamentUsers(i, i2, nickname, i3, f, f2, currency, alpha3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TournamentUsers) {
            TournamentUsers tournamentUsers = (TournamentUsers) obj;
            return this.tournamentId == tournamentUsers.tournamentId && this.leaderboardId == tournamentUsers.leaderboardId && Intrinsics.areEqual(this.nickname, tournamentUsers.nickname) && this.place == tournamentUsers.place && Float.compare(this.points, tournamentUsers.points) == 0 && Float.compare(this.possibleWinning, tournamentUsers.possibleWinning) == 0 && Intrinsics.areEqual(this.currency, tournamentUsers.currency) && Intrinsics.areEqual(this.alpha3, tournamentUsers.alpha3);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((this.tournamentId * 31) + this.leaderboardId) * 31) + this.nickname.hashCode()) * 31) + this.place) * 31) + Float.floatToIntBits(this.points)) * 31) + Float.floatToIntBits(this.possibleWinning)) * 31) + this.currency.hashCode()) * 31) + this.alpha3.hashCode();
    }

    public String toString() {
        int i = this.tournamentId;
        int i2 = this.leaderboardId;
        String str = this.nickname;
        int i3 = this.place;
        float f = this.points;
        float f2 = this.possibleWinning;
        String str2 = this.currency;
        String str3 = this.alpha3;
        return "TournamentUsers(tournamentId=" + i + ", leaderboardId=" + i2 + ", nickname=" + str + ", place=" + i3 + ", points=" + f + ", possibleWinning=" + f2 + ", currency=" + str2 + ", alpha3=" + str3 + ")";
    }

    public TournamentUsers(int i, int i2, String nickname, int i3, float f, float f2, String currency, String alpha3) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(alpha3, "alpha3");
        this.tournamentId = i;
        this.leaderboardId = i2;
        this.nickname = nickname;
        this.place = i3;
        this.points = f;
        this.possibleWinning = f2;
        this.currency = currency;
        this.alpha3 = alpha3;
    }

    public final int getTournamentId() {
        return this.tournamentId;
    }

    public final int getLeaderboardId() {
        return this.leaderboardId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final int getPlace() {
        return this.place;
    }

    public final float getPoints() {
        return this.points;
    }

    public final float getPossibleWinning() {
        return this.possibleWinning;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getAlpha3() {
        return this.alpha3;
    }
}
