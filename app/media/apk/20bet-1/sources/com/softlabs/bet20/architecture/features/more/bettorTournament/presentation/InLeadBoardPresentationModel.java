package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/InLeadBoardPresentationModel;", "Ljava/io/Serializable;", "()V", "webViewUrl", "", "points", "notInLeadBoardText", "place", "allUsers", "gift", "colorSchemeTournaments", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/ColorSchemeTournaments;", "isPersonInLeaderboard", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/ColorSchemeTournaments;Z)V", "getAllUsers", "()Ljava/lang/String;", "getColorSchemeTournaments", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/ColorSchemeTournaments;", "getGift", "()Z", "getNotInLeadBoardText", "getPlace", "getPoints", "getWebViewUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class InLeadBoardPresentationModel implements Serializable {
    public static final int $stable = 0;
    private final String allUsers;
    private final ColorSchemeTournaments colorSchemeTournaments;
    private final String gift;
    private final boolean isPersonInLeaderboard;
    private final String notInLeadBoardText;
    private final String place;
    private final String points;
    private final String webViewUrl;

    public final String component1() {
        return this.webViewUrl;
    }

    public final String component2() {
        return this.points;
    }

    public final String component3() {
        return this.notInLeadBoardText;
    }

    public final String component4() {
        return this.place;
    }

    public final String component5() {
        return this.allUsers;
    }

    public final String component6() {
        return this.gift;
    }

    public final ColorSchemeTournaments component7() {
        return this.colorSchemeTournaments;
    }

    public final boolean component8() {
        return this.isPersonInLeaderboard;
    }

    public final InLeadBoardPresentationModel copy(String webViewUrl, String points, String notInLeadBoardText, String place, String allUsers, String gift, ColorSchemeTournaments colorSchemeTournaments, boolean z) {
        Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(notInLeadBoardText, "notInLeadBoardText");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(allUsers, "allUsers");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(colorSchemeTournaments, "colorSchemeTournaments");
        return new InLeadBoardPresentationModel(webViewUrl, points, notInLeadBoardText, place, allUsers, gift, colorSchemeTournaments, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InLeadBoardPresentationModel) {
            InLeadBoardPresentationModel inLeadBoardPresentationModel = (InLeadBoardPresentationModel) obj;
            return Intrinsics.areEqual(this.webViewUrl, inLeadBoardPresentationModel.webViewUrl) && Intrinsics.areEqual(this.points, inLeadBoardPresentationModel.points) && Intrinsics.areEqual(this.notInLeadBoardText, inLeadBoardPresentationModel.notInLeadBoardText) && Intrinsics.areEqual(this.place, inLeadBoardPresentationModel.place) && Intrinsics.areEqual(this.allUsers, inLeadBoardPresentationModel.allUsers) && Intrinsics.areEqual(this.gift, inLeadBoardPresentationModel.gift) && this.colorSchemeTournaments == inLeadBoardPresentationModel.colorSchemeTournaments && this.isPersonInLeaderboard == inLeadBoardPresentationModel.isPersonInLeaderboard;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((this.webViewUrl.hashCode() * 31) + this.points.hashCode()) * 31) + this.notInLeadBoardText.hashCode()) * 31) + this.place.hashCode()) * 31) + this.allUsers.hashCode()) * 31) + this.gift.hashCode()) * 31) + this.colorSchemeTournaments.hashCode()) * 31;
        boolean z = this.isPersonInLeaderboard;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        String str = this.webViewUrl;
        String str2 = this.points;
        String str3 = this.notInLeadBoardText;
        String str4 = this.place;
        String str5 = this.allUsers;
        String str6 = this.gift;
        ColorSchemeTournaments colorSchemeTournaments = this.colorSchemeTournaments;
        boolean z = this.isPersonInLeaderboard;
        return "InLeadBoardPresentationModel(webViewUrl=" + str + ", points=" + str2 + ", notInLeadBoardText=" + str3 + ", place=" + str4 + ", allUsers=" + str5 + ", gift=" + str6 + ", colorSchemeTournaments=" + colorSchemeTournaments + ", isPersonInLeaderboard=" + z + ")";
    }

    public InLeadBoardPresentationModel(String webViewUrl, String points, String notInLeadBoardText, String place, String allUsers, String gift, ColorSchemeTournaments colorSchemeTournaments, boolean z) {
        Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(notInLeadBoardText, "notInLeadBoardText");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(allUsers, "allUsers");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(colorSchemeTournaments, "colorSchemeTournaments");
        this.webViewUrl = webViewUrl;
        this.points = points;
        this.notInLeadBoardText = notInLeadBoardText;
        this.place = place;
        this.allUsers = allUsers;
        this.gift = gift;
        this.colorSchemeTournaments = colorSchemeTournaments;
        this.isPersonInLeaderboard = z;
    }

    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    public final String getPoints() {
        return this.points;
    }

    public final String getNotInLeadBoardText() {
        return this.notInLeadBoardText;
    }

    public final String getPlace() {
        return this.place;
    }

    public final String getAllUsers() {
        return this.allUsers;
    }

    public final String getGift() {
        return this.gift;
    }

    public final ColorSchemeTournaments getColorSchemeTournaments() {
        return this.colorSchemeTournaments;
    }

    public final boolean isPersonInLeaderboard() {
        return this.isPersonInLeaderboard;
    }

    public InLeadBoardPresentationModel() {
        this("", "", "", "", "", "", ColorSchemeTournaments.LOADING, false);
    }
}
