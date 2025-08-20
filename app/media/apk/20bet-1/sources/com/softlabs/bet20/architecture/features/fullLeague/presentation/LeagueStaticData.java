package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "", "leagueName", "", "sportImage", "backgroundImage", "dateDiapason", FullLeagueFragmentKt.OUTRIGHT_ID, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getBackgroundImage", "()Ljava/lang/String;", "getDateDiapason", "getLeagueName", "getOutrightId", "()J", "getSportImage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeagueStaticData {
    public static final int $stable = 0;
    private final String backgroundImage;
    private final String dateDiapason;
    private final String leagueName;
    private final long outrightId;
    private final String sportImage;

    public static /* synthetic */ LeagueStaticData copy$default(LeagueStaticData leagueStaticData, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = leagueStaticData.leagueName;
        }
        if ((i & 2) != 0) {
            str2 = leagueStaticData.sportImage;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = leagueStaticData.backgroundImage;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = leagueStaticData.dateDiapason;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            j = leagueStaticData.outrightId;
        }
        return leagueStaticData.copy(str, str5, str6, str7, j);
    }

    public final String component1() {
        return this.leagueName;
    }

    public final String component2() {
        return this.sportImage;
    }

    public final String component3() {
        return this.backgroundImage;
    }

    public final String component4() {
        return this.dateDiapason;
    }

    public final long component5() {
        return this.outrightId;
    }

    public final LeagueStaticData copy(String leagueName, String sportImage, String backgroundImage, String dateDiapason, long j) {
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(sportImage, "sportImage");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(dateDiapason, "dateDiapason");
        return new LeagueStaticData(leagueName, sportImage, backgroundImage, dateDiapason, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LeagueStaticData) {
            LeagueStaticData leagueStaticData = (LeagueStaticData) obj;
            return Intrinsics.areEqual(this.leagueName, leagueStaticData.leagueName) && Intrinsics.areEqual(this.sportImage, leagueStaticData.sportImage) && Intrinsics.areEqual(this.backgroundImage, leagueStaticData.backgroundImage) && Intrinsics.areEqual(this.dateDiapason, leagueStaticData.dateDiapason) && this.outrightId == leagueStaticData.outrightId;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.leagueName.hashCode() * 31) + this.sportImage.hashCode()) * 31) + this.backgroundImage.hashCode()) * 31) + this.dateDiapason.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outrightId);
    }

    public String toString() {
        String str = this.leagueName;
        String str2 = this.sportImage;
        String str3 = this.backgroundImage;
        String str4 = this.dateDiapason;
        long j = this.outrightId;
        return "LeagueStaticData(leagueName=" + str + ", sportImage=" + str2 + ", backgroundImage=" + str3 + ", dateDiapason=" + str4 + ", outrightId=" + j + ")";
    }

    public LeagueStaticData(String leagueName, String sportImage, String backgroundImage, String dateDiapason, long j) {
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(sportImage, "sportImage");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(dateDiapason, "dateDiapason");
        this.leagueName = leagueName;
        this.sportImage = sportImage;
        this.backgroundImage = backgroundImage;
        this.dateDiapason = dateDiapason;
        this.outrightId = j;
    }

    public final String getLeagueName() {
        return this.leagueName;
    }

    public final String getSportImage() {
        return this.sportImage;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getDateDiapason() {
        return this.dateDiapason;
    }

    public final long getOutrightId() {
        return this.outrightId;
    }
}
