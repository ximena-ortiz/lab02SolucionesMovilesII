package com.softlabs.bet20.architecture.features.my_bets.domain.map;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToDomain.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\""}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "Landroid/os/Parcelable;", "team1Score", "", "team2Score", "team1Color", "", "team2Color", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTeam1Color", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTeam1Score", "()Ljava/lang/String;", "getTeam2Color", "getTeam2Score", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TeamsScores implements Parcelable {
    private final Integer team1Color;
    private final String team1Score;
    private final Integer team2Color;
    private final String team2Score;
    public static final Parcelable.Creator<TeamsScores> CREATOR = new Creator();
    public static final int $stable = 8;

    /* compiled from: MapToDomain.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Creator implements Parcelable.Creator<TeamsScores> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TeamsScores createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TeamsScores(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TeamsScores[] newArray(int i) {
            return new TeamsScores[i];
        }
    }

    public TeamsScores() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TeamsScores copy$default(TeamsScores teamsScores, String str, String str2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = teamsScores.team1Score;
        }
        if ((i & 2) != 0) {
            str2 = teamsScores.team2Score;
        }
        if ((i & 4) != 0) {
            num = teamsScores.team1Color;
        }
        if ((i & 8) != 0) {
            num2 = teamsScores.team2Color;
        }
        return teamsScores.copy(str, str2, num, num2);
    }

    public final String component1() {
        return this.team1Score;
    }

    public final String component2() {
        return this.team2Score;
    }

    public final Integer component3() {
        return this.team1Color;
    }

    public final Integer component4() {
        return this.team2Color;
    }

    public final TeamsScores copy(String str, String str2, Integer num, Integer num2) {
        return new TeamsScores(str, str2, num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeamsScores) {
            TeamsScores teamsScores = (TeamsScores) obj;
            return Intrinsics.areEqual(this.team1Score, teamsScores.team1Score) && Intrinsics.areEqual(this.team2Score, teamsScores.team2Score) && Intrinsics.areEqual(this.team1Color, teamsScores.team1Color) && Intrinsics.areEqual(this.team2Color, teamsScores.team2Color);
        }
        return false;
    }

    public int hashCode() {
        String str = this.team1Score;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.team2Score;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.team1Color;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.team2Color;
        return hashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.team1Score;
        String str2 = this.team2Score;
        Integer num = this.team1Color;
        Integer num2 = this.team2Color;
        return "TeamsScores(team1Score=" + str + ", team2Score=" + str2 + ", team1Color=" + num + ", team2Color=" + num2 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.team1Score);
        out.writeString(this.team2Score);
        Integer num = this.team1Color;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.team2Color;
        if (num2 == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(num2.intValue());
    }

    public TeamsScores(String str, String str2, Integer num, Integer num2) {
        this.team1Score = str;
        this.team2Score = str2;
        this.team1Color = num;
        this.team2Color = num2;
    }

    public /* synthetic */ TeamsScores(String str, String str2, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }

    public final String getTeam1Score() {
        return this.team1Score;
    }

    public final String getTeam2Score() {
        return this.team2Score;
    }

    public final Integer getTeam1Color() {
        return this.team1Color;
    }

    public final Integer getTeam2Color() {
        return this.team2Color;
    }
}
