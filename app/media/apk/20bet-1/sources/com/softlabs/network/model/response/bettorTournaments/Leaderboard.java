package com.softlabs.network.model.response.bettorTournaments;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Leaderboard.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J~\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012¨\u00063"}, d2 = {"Lcom/softlabs/network/model/response/bettorTournaments/Leaderboard;", "", "id", "", "tournamentId", GlobalKt.ARG_TITLE, "", "colorScheme", "minimumBetCoefficient", "", "minimumBetAmount", "maximumBetAmount", "prizeFund", "currency", "userCount", "totalUserCount", "(IILjava/lang/String;IFFLjava/lang/Float;ILjava/lang/String;II)V", "getColorScheme", "()I", "getCurrency", "()Ljava/lang/String;", "getId", "getMaximumBetAmount", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMinimumBetAmount", "()F", "getMinimumBetCoefficient", "getPrizeFund", "getTitle", "getTotalUserCount", "getTournamentId", "getUserCount", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/String;IFFLjava/lang/Float;ILjava/lang/String;II)Lcom/softlabs/network/model/response/bettorTournaments/Leaderboard;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Leaderboard {
    private final int colorScheme;
    private final String currency;
    private final int id;
    private final Float maximumBetAmount;
    private final float minimumBetAmount;
    private final float minimumBetCoefficient;
    private final int prizeFund;
    private final String title;
    private final int totalUserCount;
    private final int tournamentId;
    private final int userCount;

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.userCount;
    }

    public final int component11() {
        return this.totalUserCount;
    }

    public final int component2() {
        return this.tournamentId;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.colorScheme;
    }

    public final float component5() {
        return this.minimumBetCoefficient;
    }

    public final float component6() {
        return this.minimumBetAmount;
    }

    public final Float component7() {
        return this.maximumBetAmount;
    }

    public final int component8() {
        return this.prizeFund;
    }

    public final String component9() {
        return this.currency;
    }

    public final Leaderboard copy(int i, int i2, String title, int i3, float f, float f2, Float f3, int i4, String currency, int i5, int i6) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Leaderboard(i, i2, title, i3, f, f2, f3, i4, currency, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Leaderboard) {
            Leaderboard leaderboard = (Leaderboard) obj;
            return this.id == leaderboard.id && this.tournamentId == leaderboard.tournamentId && Intrinsics.areEqual(this.title, leaderboard.title) && this.colorScheme == leaderboard.colorScheme && Float.compare(this.minimumBetCoefficient, leaderboard.minimumBetCoefficient) == 0 && Float.compare(this.minimumBetAmount, leaderboard.minimumBetAmount) == 0 && Intrinsics.areEqual((Object) this.maximumBetAmount, (Object) leaderboard.maximumBetAmount) && this.prizeFund == leaderboard.prizeFund && Intrinsics.areEqual(this.currency, leaderboard.currency) && this.userCount == leaderboard.userCount && this.totalUserCount == leaderboard.totalUserCount;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.id * 31) + this.tournamentId) * 31) + this.title.hashCode()) * 31) + this.colorScheme) * 31) + Float.floatToIntBits(this.minimumBetCoefficient)) * 31) + Float.floatToIntBits(this.minimumBetAmount)) * 31;
        Float f = this.maximumBetAmount;
        return ((((((((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.prizeFund) * 31) + this.currency.hashCode()) * 31) + this.userCount) * 31) + this.totalUserCount;
    }

    public String toString() {
        int i = this.id;
        int i2 = this.tournamentId;
        String str = this.title;
        int i3 = this.colorScheme;
        float f = this.minimumBetCoefficient;
        float f2 = this.minimumBetAmount;
        Float f3 = this.maximumBetAmount;
        int i4 = this.prizeFund;
        String str2 = this.currency;
        int i5 = this.userCount;
        int i6 = this.totalUserCount;
        return "Leaderboard(id=" + i + ", tournamentId=" + i2 + ", title=" + str + ", colorScheme=" + i3 + ", minimumBetCoefficient=" + f + ", minimumBetAmount=" + f2 + ", maximumBetAmount=" + f3 + ", prizeFund=" + i4 + ", currency=" + str2 + ", userCount=" + i5 + ", totalUserCount=" + i6 + ")";
    }

    public Leaderboard(int i, int i2, String title, int i3, float f, float f2, Float f3, int i4, String currency, int i5, int i6) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.id = i;
        this.tournamentId = i2;
        this.title = title;
        this.colorScheme = i3;
        this.minimumBetCoefficient = f;
        this.minimumBetAmount = f2;
        this.maximumBetAmount = f3;
        this.prizeFund = i4;
        this.currency = currency;
        this.userCount = i5;
        this.totalUserCount = i6;
    }

    public final int getId() {
        return this.id;
    }

    public final int getTournamentId() {
        return this.tournamentId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getColorScheme() {
        return this.colorScheme;
    }

    public final float getMinimumBetCoefficient() {
        return this.minimumBetCoefficient;
    }

    public final float getMinimumBetAmount() {
        return this.minimumBetAmount;
    }

    public final Float getMaximumBetAmount() {
        return this.maximumBetAmount;
    }

    public final int getPrizeFund() {
        return this.prizeFund;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final int getUserCount() {
        return this.userCount;
    }

    public final int getTotalUserCount() {
        return this.totalUserCount;
    }
}
