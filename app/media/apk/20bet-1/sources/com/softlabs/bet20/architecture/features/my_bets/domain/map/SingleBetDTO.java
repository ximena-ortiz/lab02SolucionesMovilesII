package com.softlabs.bet20.architecture.features.my_bets.domain.map;

import com.softlabs.bet20.model.events.Relations;
import com.softlabs.network.model.response.events.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToDomain.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006*"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/SingleBetDTO;", "", "teamsText", "", "marketText", "relations", "Lcom/softlabs/bet20/model/events/Relations;", "eventToSend", "Lcom/softlabs/network/model/response/events/Event;", "sportIcon", "textCoefficient", "eventStatusText", "teamsScores", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "(Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/model/events/Relations;Lcom/softlabs/network/model/response/events/Event;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;)V", "getEventStatusText", "()Ljava/lang/String;", "getEventToSend", "()Lcom/softlabs/network/model/response/events/Event;", "getMarketText", "getRelations", "()Lcom/softlabs/bet20/model/events/Relations;", "getSportIcon", "getTeamsScores", "()Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "getTeamsText", "getTextCoefficient", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SingleBetDTO {
    public static final int $stable = 8;
    private final String eventStatusText;
    private final Event eventToSend;
    private final String marketText;
    private final Relations relations;
    private final String sportIcon;
    private final TeamsScores teamsScores;
    private final String teamsText;
    private final String textCoefficient;

    public final String component1() {
        return this.teamsText;
    }

    public final String component2() {
        return this.marketText;
    }

    public final Relations component3() {
        return this.relations;
    }

    public final Event component4() {
        return this.eventToSend;
    }

    public final String component5() {
        return this.sportIcon;
    }

    public final String component6() {
        return this.textCoefficient;
    }

    public final String component7() {
        return this.eventStatusText;
    }

    public final TeamsScores component8() {
        return this.teamsScores;
    }

    public final SingleBetDTO copy(String str, String str2, Relations relations, Event event, String str3, String str4, String str5, TeamsScores teamsScores) {
        return new SingleBetDTO(str, str2, relations, event, str3, str4, str5, teamsScores);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SingleBetDTO) {
            SingleBetDTO singleBetDTO = (SingleBetDTO) obj;
            return Intrinsics.areEqual(this.teamsText, singleBetDTO.teamsText) && Intrinsics.areEqual(this.marketText, singleBetDTO.marketText) && Intrinsics.areEqual(this.relations, singleBetDTO.relations) && Intrinsics.areEqual(this.eventToSend, singleBetDTO.eventToSend) && Intrinsics.areEqual(this.sportIcon, singleBetDTO.sportIcon) && Intrinsics.areEqual(this.textCoefficient, singleBetDTO.textCoefficient) && Intrinsics.areEqual(this.eventStatusText, singleBetDTO.eventStatusText) && Intrinsics.areEqual(this.teamsScores, singleBetDTO.teamsScores);
        }
        return false;
    }

    public int hashCode() {
        String str = this.teamsText;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.marketText;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Relations relations = this.relations;
        int hashCode3 = (hashCode2 + (relations == null ? 0 : relations.hashCode())) * 31;
        Event event = this.eventToSend;
        int hashCode4 = (hashCode3 + (event == null ? 0 : event.hashCode())) * 31;
        String str3 = this.sportIcon;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textCoefficient;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.eventStatusText;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TeamsScores teamsScores = this.teamsScores;
        return hashCode7 + (teamsScores != null ? teamsScores.hashCode() : 0);
    }

    public String toString() {
        String str = this.teamsText;
        String str2 = this.marketText;
        Relations relations = this.relations;
        Event event = this.eventToSend;
        String str3 = this.sportIcon;
        String str4 = this.textCoefficient;
        String str5 = this.eventStatusText;
        TeamsScores teamsScores = this.teamsScores;
        return "SingleBetDTO(teamsText=" + str + ", marketText=" + str2 + ", relations=" + relations + ", eventToSend=" + event + ", sportIcon=" + str3 + ", textCoefficient=" + str4 + ", eventStatusText=" + str5 + ", teamsScores=" + teamsScores + ")";
    }

    public SingleBetDTO(String str, String str2, Relations relations, Event event, String str3, String str4, String str5, TeamsScores teamsScores) {
        this.teamsText = str;
        this.marketText = str2;
        this.relations = relations;
        this.eventToSend = event;
        this.sportIcon = str3;
        this.textCoefficient = str4;
        this.eventStatusText = str5;
        this.teamsScores = teamsScores;
    }

    public final String getTeamsText() {
        return this.teamsText;
    }

    public final String getMarketText() {
        return this.marketText;
    }

    public final Relations getRelations() {
        return this.relations;
    }

    public final Event getEventToSend() {
        return this.eventToSend;
    }

    public final String getSportIcon() {
        return this.sportIcon;
    }

    public final String getTextCoefficient() {
        return this.textCoefficient;
    }

    public final String getEventStatusText() {
        return this.eventStatusText;
    }

    public final TeamsScores getTeamsScores() {
        return this.teamsScores;
    }
}
