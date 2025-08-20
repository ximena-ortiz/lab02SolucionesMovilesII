package com.softlabs.bet20.architecture.features.fullLeague.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDomainModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/LeagueStaticDataDomainModel;", "", "leagueName", "", "sportImage", "backgroundImage", FullLeagueFragmentKt.OUTRIGHT_ID, "", "dateDiapason", "eventType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;I)V", "getBackgroundImage", "()Ljava/lang/String;", "getDateDiapason", "getEventType", "()I", "getLeagueName", "getOutrightId", "()J", "getSportImage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeagueStaticDataDomainModel {
    public static final int $stable = 0;
    private final String backgroundImage;
    private final String dateDiapason;
    private final int eventType;
    private final String leagueName;
    private final long outrightId;
    private final String sportImage;

    public static /* synthetic */ LeagueStaticDataDomainModel copy$default(LeagueStaticDataDomainModel leagueStaticDataDomainModel, String str, String str2, String str3, long j, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = leagueStaticDataDomainModel.leagueName;
        }
        if ((i2 & 2) != 0) {
            str2 = leagueStaticDataDomainModel.sportImage;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = leagueStaticDataDomainModel.backgroundImage;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            j = leagueStaticDataDomainModel.outrightId;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            str4 = leagueStaticDataDomainModel.dateDiapason;
        }
        String str7 = str4;
        if ((i2 & 32) != 0) {
            i = leagueStaticDataDomainModel.eventType;
        }
        return leagueStaticDataDomainModel.copy(str, str5, str6, j2, str7, i);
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

    public final long component4() {
        return this.outrightId;
    }

    public final String component5() {
        return this.dateDiapason;
    }

    public final int component6() {
        return this.eventType;
    }

    public final LeagueStaticDataDomainModel copy(String leagueName, String sportImage, String backgroundImage, long j, String dateDiapason, int i) {
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(sportImage, "sportImage");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(dateDiapason, "dateDiapason");
        return new LeagueStaticDataDomainModel(leagueName, sportImage, backgroundImage, j, dateDiapason, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LeagueStaticDataDomainModel) {
            LeagueStaticDataDomainModel leagueStaticDataDomainModel = (LeagueStaticDataDomainModel) obj;
            return Intrinsics.areEqual(this.leagueName, leagueStaticDataDomainModel.leagueName) && Intrinsics.areEqual(this.sportImage, leagueStaticDataDomainModel.sportImage) && Intrinsics.areEqual(this.backgroundImage, leagueStaticDataDomainModel.backgroundImage) && this.outrightId == leagueStaticDataDomainModel.outrightId && Intrinsics.areEqual(this.dateDiapason, leagueStaticDataDomainModel.dateDiapason) && this.eventType == leagueStaticDataDomainModel.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.leagueName.hashCode() * 31) + this.sportImage.hashCode()) * 31) + this.backgroundImage.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outrightId)) * 31) + this.dateDiapason.hashCode()) * 31) + this.eventType;
    }

    public String toString() {
        String str = this.leagueName;
        String str2 = this.sportImage;
        String str3 = this.backgroundImage;
        long j = this.outrightId;
        String str4 = this.dateDiapason;
        int i = this.eventType;
        return "LeagueStaticDataDomainModel(leagueName=" + str + ", sportImage=" + str2 + ", backgroundImage=" + str3 + ", outrightId=" + j + ", dateDiapason=" + str4 + ", eventType=" + i + ")";
    }

    public LeagueStaticDataDomainModel(String leagueName, String sportImage, String backgroundImage, long j, String dateDiapason, int i) {
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(sportImage, "sportImage");
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(dateDiapason, "dateDiapason");
        this.leagueName = leagueName;
        this.sportImage = sportImage;
        this.backgroundImage = backgroundImage;
        this.outrightId = j;
        this.dateDiapason = dateDiapason;
        this.eventType = i;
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

    public final long getOutrightId() {
        return this.outrightId;
    }

    public final String getDateDiapason() {
        return this.dateDiapason;
    }

    public final int getEventType() {
        return this.eventType;
    }
}
