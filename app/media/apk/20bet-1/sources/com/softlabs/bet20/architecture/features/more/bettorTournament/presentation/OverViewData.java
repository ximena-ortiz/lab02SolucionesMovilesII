package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import com.softlabs.bet20.GlobalKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/OverViewData;", "Ljava/io/Serializable;", "status", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/StatusOfTournament;", "tournamentId", "", "daysLeft", "", GlobalKt.ARG_TITLE, "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/StatusOfTournament;ILjava/lang/String;Ljava/lang/String;)V", "getDaysLeft", "()Ljava/lang/String;", "getStatus", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/StatusOfTournament;", "getTitle", "getTournamentId", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OverViewData implements Serializable {
    public static final int $stable = 0;
    private final String daysLeft;
    private final StatusOfTournament status;
    private final String title;
    private final int tournamentId;

    public static /* synthetic */ OverViewData copy$default(OverViewData overViewData, StatusOfTournament statusOfTournament, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            statusOfTournament = overViewData.status;
        }
        if ((i2 & 2) != 0) {
            i = overViewData.tournamentId;
        }
        if ((i2 & 4) != 0) {
            str = overViewData.daysLeft;
        }
        if ((i2 & 8) != 0) {
            str2 = overViewData.title;
        }
        return overViewData.copy(statusOfTournament, i, str, str2);
    }

    public final StatusOfTournament component1() {
        return this.status;
    }

    public final int component2() {
        return this.tournamentId;
    }

    public final String component3() {
        return this.daysLeft;
    }

    public final String component4() {
        return this.title;
    }

    public final OverViewData copy(StatusOfTournament status, int i, String daysLeft, String title) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(daysLeft, "daysLeft");
        Intrinsics.checkNotNullParameter(title, "title");
        return new OverViewData(status, i, daysLeft, title);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OverViewData) {
            OverViewData overViewData = (OverViewData) obj;
            return this.status == overViewData.status && this.tournamentId == overViewData.tournamentId && Intrinsics.areEqual(this.daysLeft, overViewData.daysLeft) && Intrinsics.areEqual(this.title, overViewData.title);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.status.hashCode() * 31) + this.tournamentId) * 31) + this.daysLeft.hashCode()) * 31) + this.title.hashCode();
    }

    public String toString() {
        StatusOfTournament statusOfTournament = this.status;
        int i = this.tournamentId;
        String str = this.daysLeft;
        String str2 = this.title;
        return "OverViewData(status=" + statusOfTournament + ", tournamentId=" + i + ", daysLeft=" + str + ", title=" + str2 + ")";
    }

    public OverViewData(StatusOfTournament status, int i, String daysLeft, String title) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(daysLeft, "daysLeft");
        Intrinsics.checkNotNullParameter(title, "title");
        this.status = status;
        this.tournamentId = i;
        this.daysLeft = daysLeft;
        this.title = title;
    }

    public final StatusOfTournament getStatus() {
        return this.status;
    }

    public final int getTournamentId() {
        return this.tournamentId;
    }

    public final String getDaysLeft() {
        return this.daysLeft;
    }

    public final String getTitle() {
        return this.title;
    }
}
