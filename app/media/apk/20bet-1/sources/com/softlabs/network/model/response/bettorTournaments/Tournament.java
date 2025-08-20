package com.softlabs.network.model.response.bettorTournaments;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Tournament.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/response/bettorTournaments/Tournament;", "", "id", "", GlobalKt.ARG_TITLE, "", "prizeFund", "", "prizeFundCurrency", "startDateTime", "endDateTime", "participationConfirmationType", "finishedAt", "(ILjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getEndDateTime", "()Ljava/lang/String;", "getFinishedAt", "getId", "()I", "getParticipationConfirmationType", "getPrizeFund", "()F", "getPrizeFundCurrency", "getStartDateTime", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Tournament {
    private final String endDateTime;
    private final String finishedAt;
    private final int id;
    private final int participationConfirmationType;
    private final float prizeFund;
    private final String prizeFundCurrency;
    private final String startDateTime;
    private final String title;

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final float component3() {
        return this.prizeFund;
    }

    public final String component4() {
        return this.prizeFundCurrency;
    }

    public final String component5() {
        return this.startDateTime;
    }

    public final String component6() {
        return this.endDateTime;
    }

    public final int component7() {
        return this.participationConfirmationType;
    }

    public final String component8() {
        return this.finishedAt;
    }

    public final Tournament copy(int i, String title, float f, String prizeFundCurrency, String startDateTime, String endDateTime, int i2, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prizeFundCurrency, "prizeFundCurrency");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        return new Tournament(i, title, f, prizeFundCurrency, startDateTime, endDateTime, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tournament) {
            Tournament tournament = (Tournament) obj;
            return this.id == tournament.id && Intrinsics.areEqual(this.title, tournament.title) && Float.compare(this.prizeFund, tournament.prizeFund) == 0 && Intrinsics.areEqual(this.prizeFundCurrency, tournament.prizeFundCurrency) && Intrinsics.areEqual(this.startDateTime, tournament.startDateTime) && Intrinsics.areEqual(this.endDateTime, tournament.endDateTime) && this.participationConfirmationType == tournament.participationConfirmationType && Intrinsics.areEqual(this.finishedAt, tournament.finishedAt);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((this.id * 31) + this.title.hashCode()) * 31) + Float.floatToIntBits(this.prizeFund)) * 31) + this.prizeFundCurrency.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31) + this.participationConfirmationType) * 31;
        String str = this.finishedAt;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.id;
        String str = this.title;
        float f = this.prizeFund;
        String str2 = this.prizeFundCurrency;
        String str3 = this.startDateTime;
        String str4 = this.endDateTime;
        int i2 = this.participationConfirmationType;
        String str5 = this.finishedAt;
        return "Tournament(id=" + i + ", title=" + str + ", prizeFund=" + f + ", prizeFundCurrency=" + str2 + ", startDateTime=" + str3 + ", endDateTime=" + str4 + ", participationConfirmationType=" + i2 + ", finishedAt=" + str5 + ")";
    }

    public Tournament(int i, String title, float f, String prizeFundCurrency, String startDateTime, String endDateTime, int i2, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prizeFundCurrency, "prizeFundCurrency");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        this.id = i;
        this.title = title;
        this.prizeFund = f;
        this.prizeFundCurrency = prizeFundCurrency;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.participationConfirmationType = i2;
        this.finishedAt = str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final float getPrizeFund() {
        return this.prizeFund;
    }

    public final String getPrizeFundCurrency() {
        return this.prizeFundCurrency;
    }

    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public final String getEndDateTime() {
        return this.endDateTime;
    }

    public final int getParticipationConfirmationType() {
        return this.participationConfirmationType;
    }

    public final String getFinishedAt() {
        return this.finishedAt;
    }
}
