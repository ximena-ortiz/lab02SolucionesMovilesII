package com.softlabs.bet20.architecture.features.my_bets.domain.model;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores;
import com.softlabs.bet20.model.events.Relations;
import com.softlabs.network.model.response.events.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDomainModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b.\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\nHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¬\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0007HÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 ¨\u0006D"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsMultibetDomain;", "", "eventStatusIcon", "", "eventStatusText", "", "statusTextBackground", "", "statusText", "betStatus", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetStatus;", "sportIcon", "teamsText", "marketText", "textCoefficient", NotificationCompat.CATEGORY_EVENT, "Lcom/softlabs/network/model/response/events/Event;", "relations", "Lcom/softlabs/bet20/model/events/Relations;", "teamsScores", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", FullLeagueFragmentKt.OUTRIGHT_ID, "", "vendorEventId", "(ZLjava/lang/String;IILcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/events/Event;Lcom/softlabs/bet20/model/events/Relations;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;Ljava/lang/Long;Ljava/lang/String;)V", "getBetStatus", "()Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetStatus;", "getEvent", "()Lcom/softlabs/network/model/response/events/Event;", "getEventStatusIcon", "()Z", "getEventStatusText", "()Ljava/lang/String;", "getMarketText", "getOutrightId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRelations", "()Lcom/softlabs/bet20/model/events/Relations;", "getSportIcon", "getStatusText", "()I", "getStatusTextBackground", "getTeamsScores", "()Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "getTeamsText", "getTextCoefficient", "getVendorEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/String;IILcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/events/Event;Lcom/softlabs/bet20/model/events/Relations;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;Ljava/lang/Long;Ljava/lang/String;)Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsMultibetDomain;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsMultibetDomain {
    public static final int $stable = 8;
    private final MyBetStatus betStatus;
    private final Event event;
    private final boolean eventStatusIcon;
    private final String eventStatusText;
    private final String marketText;
    private final Long outrightId;
    private final Relations relations;
    private final String sportIcon;
    private final int statusText;
    private final int statusTextBackground;
    private final TeamsScores teamsScores;
    private final String teamsText;
    private final String textCoefficient;
    private final String vendorEventId;

    public final boolean component1() {
        return this.eventStatusIcon;
    }

    public final Event component10() {
        return this.event;
    }

    public final Relations component11() {
        return this.relations;
    }

    public final TeamsScores component12() {
        return this.teamsScores;
    }

    public final Long component13() {
        return this.outrightId;
    }

    public final String component14() {
        return this.vendorEventId;
    }

    public final String component2() {
        return this.eventStatusText;
    }

    public final int component3() {
        return this.statusTextBackground;
    }

    public final int component4() {
        return this.statusText;
    }

    public final MyBetStatus component5() {
        return this.betStatus;
    }

    public final String component6() {
        return this.sportIcon;
    }

    public final String component7() {
        return this.teamsText;
    }

    public final String component8() {
        return this.marketText;
    }

    public final String component9() {
        return this.textCoefficient;
    }

    public final MyBetsMultibetDomain copy(boolean z, String eventStatusText, int i, int i2, MyBetStatus betStatus, String str, String str2, String str3, String str4, Event event, Relations relations, TeamsScores teamsScores, Long l, String str5) {
        Intrinsics.checkNotNullParameter(eventStatusText, "eventStatusText");
        Intrinsics.checkNotNullParameter(betStatus, "betStatus");
        return new MyBetsMultibetDomain(z, eventStatusText, i, i2, betStatus, str, str2, str3, str4, event, relations, teamsScores, l, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsMultibetDomain) {
            MyBetsMultibetDomain myBetsMultibetDomain = (MyBetsMultibetDomain) obj;
            return this.eventStatusIcon == myBetsMultibetDomain.eventStatusIcon && Intrinsics.areEqual(this.eventStatusText, myBetsMultibetDomain.eventStatusText) && this.statusTextBackground == myBetsMultibetDomain.statusTextBackground && this.statusText == myBetsMultibetDomain.statusText && this.betStatus == myBetsMultibetDomain.betStatus && Intrinsics.areEqual(this.sportIcon, myBetsMultibetDomain.sportIcon) && Intrinsics.areEqual(this.teamsText, myBetsMultibetDomain.teamsText) && Intrinsics.areEqual(this.marketText, myBetsMultibetDomain.marketText) && Intrinsics.areEqual(this.textCoefficient, myBetsMultibetDomain.textCoefficient) && Intrinsics.areEqual(this.event, myBetsMultibetDomain.event) && Intrinsics.areEqual(this.relations, myBetsMultibetDomain.relations) && Intrinsics.areEqual(this.teamsScores, myBetsMultibetDomain.teamsScores) && Intrinsics.areEqual(this.outrightId, myBetsMultibetDomain.outrightId) && Intrinsics.areEqual(this.vendorEventId, myBetsMultibetDomain.vendorEventId);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    public int hashCode() {
        boolean z = this.eventStatusIcon;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int hashCode = ((((((((r0 * 31) + this.eventStatusText.hashCode()) * 31) + this.statusTextBackground) * 31) + this.statusText) * 31) + this.betStatus.hashCode()) * 31;
        String str = this.sportIcon;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.teamsText;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.marketText;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textCoefficient;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Event event = this.event;
        int hashCode6 = (hashCode5 + (event == null ? 0 : event.hashCode())) * 31;
        Relations relations = this.relations;
        int hashCode7 = (hashCode6 + (relations == null ? 0 : relations.hashCode())) * 31;
        TeamsScores teamsScores = this.teamsScores;
        int hashCode8 = (hashCode7 + (teamsScores == null ? 0 : teamsScores.hashCode())) * 31;
        Long l = this.outrightId;
        int hashCode9 = (hashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.vendorEventId;
        return hashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.eventStatusIcon;
        String str = this.eventStatusText;
        int i = this.statusTextBackground;
        int i2 = this.statusText;
        MyBetStatus myBetStatus = this.betStatus;
        String str2 = this.sportIcon;
        String str3 = this.teamsText;
        String str4 = this.marketText;
        String str5 = this.textCoefficient;
        Event event = this.event;
        Relations relations = this.relations;
        TeamsScores teamsScores = this.teamsScores;
        Long l = this.outrightId;
        String str6 = this.vendorEventId;
        return "MyBetsMultibetDomain(eventStatusIcon=" + z + ", eventStatusText=" + str + ", statusTextBackground=" + i + ", statusText=" + i2 + ", betStatus=" + myBetStatus + ", sportIcon=" + str2 + ", teamsText=" + str3 + ", marketText=" + str4 + ", textCoefficient=" + str5 + ", event=" + event + ", relations=" + relations + ", teamsScores=" + teamsScores + ", outrightId=" + l + ", vendorEventId=" + str6 + ")";
    }

    public MyBetsMultibetDomain(boolean z, String eventStatusText, int i, int i2, MyBetStatus betStatus, String str, String str2, String str3, String str4, Event event, Relations relations, TeamsScores teamsScores, Long l, String str5) {
        Intrinsics.checkNotNullParameter(eventStatusText, "eventStatusText");
        Intrinsics.checkNotNullParameter(betStatus, "betStatus");
        this.eventStatusIcon = z;
        this.eventStatusText = eventStatusText;
        this.statusTextBackground = i;
        this.statusText = i2;
        this.betStatus = betStatus;
        this.sportIcon = str;
        this.teamsText = str2;
        this.marketText = str3;
        this.textCoefficient = str4;
        this.event = event;
        this.relations = relations;
        this.teamsScores = teamsScores;
        this.outrightId = l;
        this.vendorEventId = str5;
    }

    public final boolean getEventStatusIcon() {
        return this.eventStatusIcon;
    }

    public final String getEventStatusText() {
        return this.eventStatusText;
    }

    public final int getStatusTextBackground() {
        return this.statusTextBackground;
    }

    public final int getStatusText() {
        return this.statusText;
    }

    public final MyBetStatus getBetStatus() {
        return this.betStatus;
    }

    public final String getSportIcon() {
        return this.sportIcon;
    }

    public final String getTeamsText() {
        return this.teamsText;
    }

    public final String getMarketText() {
        return this.marketText;
    }

    public final String getTextCoefficient() {
        return this.textCoefficient;
    }

    public final Event getEvent() {
        return this.event;
    }

    public final Relations getRelations() {
        return this.relations;
    }

    public final TeamsScores getTeamsScores() {
        return this.teamsScores;
    }

    public final Long getOutrightId() {
        return this.outrightId;
    }

    public final String getVendorEventId() {
        return this.vendorEventId;
    }
}
