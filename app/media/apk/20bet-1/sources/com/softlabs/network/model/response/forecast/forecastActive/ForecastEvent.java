package com.softlabs.network.model.response.forecast.forecastActive;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastEvent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\u0010\u0017J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÒ\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u000bHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b(\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019¨\u0006E"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastEvent;", "", "eventName", "", "eventTranslationSlug", "id", "", "leagueId", "leagueName", "leagueTranslationSlug", "result", "", GlobalKt.ARG_SPORT_ID, GlobalKt.ARG_SPORT_NAME, "status", "team1", "team1Score", "team2", "team2Score", "time", "outcomes", "", "Lcom/softlabs/network/model/response/forecast/forecastActive/Outcome;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getEventName", "()Ljava/lang/String;", "getEventTranslationSlug", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLeagueId", "getLeagueName", "getLeagueTranslationSlug", "getOutcomes", "()Ljava/util/List;", "getResult", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSportId", "getSportName", "getStatus", "getTeam1", "getTeam1Score", "getTeam2", "getTeam2Score", "getTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastEvent;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastEvent {
    @SerializedName("event_name")
    private final String eventName;
    private final String eventTranslationSlug;
    private final Long id;
    @SerializedName("league_id")
    private final String leagueId;
    @SerializedName("league_name")
    private final String leagueName;
    private final String leagueTranslationSlug;
    private final List<Outcome> outcomes;
    private final Integer result;
    @SerializedName("sport_id")
    private final String sportId;
    @SerializedName("sport_name")
    private final String sportName;
    private final Integer status;
    private final String team1;
    private final String team1Score;
    private final String team2;
    private final String team2Score;
    private final String time;

    public final String component1() {
        return this.eventName;
    }

    public final Integer component10() {
        return this.status;
    }

    public final String component11() {
        return this.team1;
    }

    public final String component12() {
        return this.team1Score;
    }

    public final String component13() {
        return this.team2;
    }

    public final String component14() {
        return this.team2Score;
    }

    public final String component15() {
        return this.time;
    }

    public final List<Outcome> component16() {
        return this.outcomes;
    }

    public final String component2() {
        return this.eventTranslationSlug;
    }

    public final Long component3() {
        return this.id;
    }

    public final String component4() {
        return this.leagueId;
    }

    public final String component5() {
        return this.leagueName;
    }

    public final String component6() {
        return this.leagueTranslationSlug;
    }

    public final Integer component7() {
        return this.result;
    }

    public final String component8() {
        return this.sportId;
    }

    public final String component9() {
        return this.sportName;
    }

    public final ForecastEvent copy(String str, String str2, Long l, String str3, String str4, String str5, Integer num, String str6, String str7, Integer num2, String str8, String str9, String str10, String str11, String str12, List<Outcome> outcomes) {
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        return new ForecastEvent(str, str2, l, str3, str4, str5, num, str6, str7, num2, str8, str9, str10, str11, str12, outcomes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastEvent) {
            ForecastEvent forecastEvent = (ForecastEvent) obj;
            return Intrinsics.areEqual(this.eventName, forecastEvent.eventName) && Intrinsics.areEqual(this.eventTranslationSlug, forecastEvent.eventTranslationSlug) && Intrinsics.areEqual(this.id, forecastEvent.id) && Intrinsics.areEqual(this.leagueId, forecastEvent.leagueId) && Intrinsics.areEqual(this.leagueName, forecastEvent.leagueName) && Intrinsics.areEqual(this.leagueTranslationSlug, forecastEvent.leagueTranslationSlug) && Intrinsics.areEqual(this.result, forecastEvent.result) && Intrinsics.areEqual(this.sportId, forecastEvent.sportId) && Intrinsics.areEqual(this.sportName, forecastEvent.sportName) && Intrinsics.areEqual(this.status, forecastEvent.status) && Intrinsics.areEqual(this.team1, forecastEvent.team1) && Intrinsics.areEqual(this.team1Score, forecastEvent.team1Score) && Intrinsics.areEqual(this.team2, forecastEvent.team2) && Intrinsics.areEqual(this.team2Score, forecastEvent.team2Score) && Intrinsics.areEqual(this.time, forecastEvent.time) && Intrinsics.areEqual(this.outcomes, forecastEvent.outcomes);
        }
        return false;
    }

    public int hashCode() {
        String str = this.eventName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventTranslationSlug;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.id;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.leagueId;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.leagueName;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.leagueTranslationSlug;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.result;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.sportId;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sportName;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.status;
        int hashCode10 = (hashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str8 = this.team1;
        int hashCode11 = (hashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.team1Score;
        int hashCode12 = (hashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.team2;
        int hashCode13 = (hashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.team2Score;
        int hashCode14 = (hashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.time;
        return ((hashCode14 + (str12 != null ? str12.hashCode() : 0)) * 31) + this.outcomes.hashCode();
    }

    public String toString() {
        String str = this.eventName;
        String str2 = this.eventTranslationSlug;
        Long l = this.id;
        String str3 = this.leagueId;
        String str4 = this.leagueName;
        String str5 = this.leagueTranslationSlug;
        Integer num = this.result;
        String str6 = this.sportId;
        String str7 = this.sportName;
        Integer num2 = this.status;
        String str8 = this.team1;
        String str9 = this.team1Score;
        String str10 = this.team2;
        String str11 = this.team2Score;
        String str12 = this.time;
        List<Outcome> list = this.outcomes;
        return "ForecastEvent(eventName=" + str + ", eventTranslationSlug=" + str2 + ", id=" + l + ", leagueId=" + str3 + ", leagueName=" + str4 + ", leagueTranslationSlug=" + str5 + ", result=" + num + ", sportId=" + str6 + ", sportName=" + str7 + ", status=" + num2 + ", team1=" + str8 + ", team1Score=" + str9 + ", team2=" + str10 + ", team2Score=" + str11 + ", time=" + str12 + ", outcomes=" + list + ")";
    }

    public ForecastEvent(String str, String str2, Long l, String str3, String str4, String str5, Integer num, String str6, String str7, Integer num2, String str8, String str9, String str10, String str11, String str12, List<Outcome> outcomes) {
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        this.eventName = str;
        this.eventTranslationSlug = str2;
        this.id = l;
        this.leagueId = str3;
        this.leagueName = str4;
        this.leagueTranslationSlug = str5;
        this.result = num;
        this.sportId = str6;
        this.sportName = str7;
        this.status = num2;
        this.team1 = str8;
        this.team1Score = str9;
        this.team2 = str10;
        this.team2Score = str11;
        this.time = str12;
        this.outcomes = outcomes;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getEventTranslationSlug() {
        return this.eventTranslationSlug;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getLeagueId() {
        return this.leagueId;
    }

    public final String getLeagueName() {
        return this.leagueName;
    }

    public final String getLeagueTranslationSlug() {
        return this.leagueTranslationSlug;
    }

    public final Integer getResult() {
        return this.result;
    }

    public final String getSportId() {
        return this.sportId;
    }

    public final String getSportName() {
        return this.sportName;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTeam1() {
        return this.team1;
    }

    public final String getTeam1Score() {
        return this.team1Score;
    }

    public final String getTeam2() {
        return this.team2;
    }

    public final String getTeam2Score() {
        return this.team2Score;
    }

    public final String getTime() {
        return this.time;
    }

    public final List<Outcome> getOutcomes() {
        return this.outcomes;
    }
}
