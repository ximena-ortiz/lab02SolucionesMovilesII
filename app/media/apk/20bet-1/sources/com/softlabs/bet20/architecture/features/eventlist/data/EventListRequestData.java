package com.softlabs.bet20.architecture.features.eventlist.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import io.sentry.protocol.SentryThread;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListRequestData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bG\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B»\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010J\u001a\u00020\u000eHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010 J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010R\u001a\u0004\u0018\u00010\u000eHÆ\u0003JÄ\u0002\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020\u0003HÖ\u0001J\t\u0010Y\u001a\u00020\u000eHÖ\u0001R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u000b\u0010$R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u0002\u0010$R\u0011\u0010\u001c\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b(\u0010 R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b*\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b+\u0010$R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b,\u0010$R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b-\u0010$R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b.\u0010$R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010!\u001a\u0004\b1\u0010 R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'¨\u0006Z"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;", "", "isTopLiveEq", "", GlobalKt.ARG_SPORT_ID, "", "limit", "oddsExists", "leagueId", "leagueIdList", "", "isTopEq", SentryThread.JsonKeys.MAIN, "team1eq", "", "team1neq", "team2eq", "team2neq", GlobalKt.ARG_EVENT_ID, "eventIdList", "statusIn", "timeGreatThan", "timeGreatThanEq", "timeLessThan", "timeLessThanEq", "relations", TypedValues.CycleType.S_WAVE_PERIOD, "page", "lang", FirebaseAnalytics.Event.SEARCH, "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getEventId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEventIdList", "()Ljava/util/List;", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLang", "()Ljava/lang/String;", "getLeagueId", "getLeagueIdList", "getLimit", "getMain", "getOddsExists", "getPage", "getPeriod", "getRelations", "getSearch", "getSportId", "getStatusIn", "getTeam1eq", "getTeam1neq", "getTeam2eq", "getTeam2neq", "getTimeGreatThan", "getTimeGreatThanEq", "getTimeLessThan", "getTimeLessThanEq", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListRequestData {
    public static final int $stable = 8;
    private final Long eventId;
    private final List<Long> eventIdList;
    private final Integer isTopEq;
    private final Integer isTopLiveEq;
    private final String lang;
    private final Long leagueId;
    private final List<Long> leagueIdList;
    private final Integer limit;
    private final Integer main;
    private final Integer oddsExists;
    private final Integer page;
    private final Integer period;
    private final List<String> relations;
    private final String search;
    private final Long sportId;
    private final List<Integer> statusIn;
    private final String team1eq;
    private final String team1neq;
    private final String team2eq;
    private final String team2neq;
    private final String timeGreatThan;
    private final String timeGreatThanEq;
    private final String timeLessThan;
    private final String timeLessThanEq;

    public EventListRequestData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ViewCompat.MEASURED_SIZE_MASK, null);
    }

    public final Integer component1() {
        return this.isTopLiveEq;
    }

    public final String component10() {
        return this.team1neq;
    }

    public final String component11() {
        return this.team2eq;
    }

    public final String component12() {
        return this.team2neq;
    }

    public final Long component13() {
        return this.eventId;
    }

    public final List<Long> component14() {
        return this.eventIdList;
    }

    public final List<Integer> component15() {
        return this.statusIn;
    }

    public final String component16() {
        return this.timeGreatThan;
    }

    public final String component17() {
        return this.timeGreatThanEq;
    }

    public final String component18() {
        return this.timeLessThan;
    }

    public final String component19() {
        return this.timeLessThanEq;
    }

    public final Long component2() {
        return this.sportId;
    }

    public final List<String> component20() {
        return this.relations;
    }

    public final Integer component21() {
        return this.period;
    }

    public final Integer component22() {
        return this.page;
    }

    public final String component23() {
        return this.lang;
    }

    public final String component24() {
        return this.search;
    }

    public final Integer component3() {
        return this.limit;
    }

    public final Integer component4() {
        return this.oddsExists;
    }

    public final Long component5() {
        return this.leagueId;
    }

    public final List<Long> component6() {
        return this.leagueIdList;
    }

    public final Integer component7() {
        return this.isTopEq;
    }

    public final Integer component8() {
        return this.main;
    }

    public final String component9() {
        return this.team1eq;
    }

    public final EventListRequestData copy(Integer num, Long l, Integer num2, Integer num3, Long l2, List<Long> list, Integer num4, Integer num5, String str, String str2, String str3, String str4, Long l3, List<Long> list2, List<Integer> list3, String str5, String str6, String str7, String str8, List<String> list4, Integer num6, Integer num7, String lang, String str9) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        return new EventListRequestData(num, l, num2, num3, l2, list, num4, num5, str, str2, str3, str4, l3, list2, list3, str5, str6, str7, str8, list4, num6, num7, lang, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventListRequestData) {
            EventListRequestData eventListRequestData = (EventListRequestData) obj;
            return Intrinsics.areEqual(this.isTopLiveEq, eventListRequestData.isTopLiveEq) && Intrinsics.areEqual(this.sportId, eventListRequestData.sportId) && Intrinsics.areEqual(this.limit, eventListRequestData.limit) && Intrinsics.areEqual(this.oddsExists, eventListRequestData.oddsExists) && Intrinsics.areEqual(this.leagueId, eventListRequestData.leagueId) && Intrinsics.areEqual(this.leagueIdList, eventListRequestData.leagueIdList) && Intrinsics.areEqual(this.isTopEq, eventListRequestData.isTopEq) && Intrinsics.areEqual(this.main, eventListRequestData.main) && Intrinsics.areEqual(this.team1eq, eventListRequestData.team1eq) && Intrinsics.areEqual(this.team1neq, eventListRequestData.team1neq) && Intrinsics.areEqual(this.team2eq, eventListRequestData.team2eq) && Intrinsics.areEqual(this.team2neq, eventListRequestData.team2neq) && Intrinsics.areEqual(this.eventId, eventListRequestData.eventId) && Intrinsics.areEqual(this.eventIdList, eventListRequestData.eventIdList) && Intrinsics.areEqual(this.statusIn, eventListRequestData.statusIn) && Intrinsics.areEqual(this.timeGreatThan, eventListRequestData.timeGreatThan) && Intrinsics.areEqual(this.timeGreatThanEq, eventListRequestData.timeGreatThanEq) && Intrinsics.areEqual(this.timeLessThan, eventListRequestData.timeLessThan) && Intrinsics.areEqual(this.timeLessThanEq, eventListRequestData.timeLessThanEq) && Intrinsics.areEqual(this.relations, eventListRequestData.relations) && Intrinsics.areEqual(this.period, eventListRequestData.period) && Intrinsics.areEqual(this.page, eventListRequestData.page) && Intrinsics.areEqual(this.lang, eventListRequestData.lang) && Intrinsics.areEqual(this.search, eventListRequestData.search);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.isTopLiveEq;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.sportId;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.limit;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.oddsExists;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l2 = this.leagueId;
        int hashCode5 = (hashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<Long> list = this.leagueIdList;
        int hashCode6 = (hashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num4 = this.isTopEq;
        int hashCode7 = (hashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.main;
        int hashCode8 = (hashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.team1eq;
        int hashCode9 = (hashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.team1neq;
        int hashCode10 = (hashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.team2eq;
        int hashCode11 = (hashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.team2neq;
        int hashCode12 = (hashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.eventId;
        int hashCode13 = (hashCode12 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Long> list2 = this.eventIdList;
        int hashCode14 = (hashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.statusIn;
        int hashCode15 = (hashCode14 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.timeGreatThan;
        int hashCode16 = (hashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.timeGreatThanEq;
        int hashCode17 = (hashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timeLessThan;
        int hashCode18 = (hashCode17 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.timeLessThanEq;
        int hashCode19 = (hashCode18 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<String> list4 = this.relations;
        int hashCode20 = (hashCode19 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num6 = this.period;
        int hashCode21 = (hashCode20 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.page;
        int hashCode22 = (((hashCode21 + (num7 == null ? 0 : num7.hashCode())) * 31) + this.lang.hashCode()) * 31;
        String str9 = this.search;
        return hashCode22 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.isTopLiveEq;
        Long l = this.sportId;
        Integer num2 = this.limit;
        Integer num3 = this.oddsExists;
        Long l2 = this.leagueId;
        List<Long> list = this.leagueIdList;
        Integer num4 = this.isTopEq;
        Integer num5 = this.main;
        String str = this.team1eq;
        String str2 = this.team1neq;
        String str3 = this.team2eq;
        String str4 = this.team2neq;
        Long l3 = this.eventId;
        List<Long> list2 = this.eventIdList;
        List<Integer> list3 = this.statusIn;
        String str5 = this.timeGreatThan;
        String str6 = this.timeGreatThanEq;
        String str7 = this.timeLessThan;
        String str8 = this.timeLessThanEq;
        List<String> list4 = this.relations;
        Integer num6 = this.period;
        Integer num7 = this.page;
        String str9 = this.lang;
        String str10 = this.search;
        return "EventListRequestData(isTopLiveEq=" + num + ", sportId=" + l + ", limit=" + num2 + ", oddsExists=" + num3 + ", leagueId=" + l2 + ", leagueIdList=" + list + ", isTopEq=" + num4 + ", main=" + num5 + ", team1eq=" + str + ", team1neq=" + str2 + ", team2eq=" + str3 + ", team2neq=" + str4 + ", eventId=" + l3 + ", eventIdList=" + list2 + ", statusIn=" + list3 + ", timeGreatThan=" + str5 + ", timeGreatThanEq=" + str6 + ", timeLessThan=" + str7 + ", timeLessThanEq=" + str8 + ", relations=" + list4 + ", period=" + num6 + ", page=" + num7 + ", lang=" + str9 + ", search=" + str10 + ")";
    }

    public EventListRequestData(Integer num, Long l, Integer num2, Integer num3, Long l2, List<Long> list, Integer num4, Integer num5, String str, String str2, String str3, String str4, Long l3, List<Long> list2, List<Integer> list3, String str5, String str6, String str7, String str8, List<String> list4, Integer num6, Integer num7, String lang, String str9) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        this.isTopLiveEq = num;
        this.sportId = l;
        this.limit = num2;
        this.oddsExists = num3;
        this.leagueId = l2;
        this.leagueIdList = list;
        this.isTopEq = num4;
        this.main = num5;
        this.team1eq = str;
        this.team1neq = str2;
        this.team2eq = str3;
        this.team2neq = str4;
        this.eventId = l3;
        this.eventIdList = list2;
        this.statusIn = list3;
        this.timeGreatThan = str5;
        this.timeGreatThanEq = str6;
        this.timeLessThan = str7;
        this.timeLessThanEq = str8;
        this.relations = list4;
        this.period = num6;
        this.page = num7;
        this.lang = lang;
        this.search = str9;
    }

    public final Integer isTopLiveEq() {
        return this.isTopLiveEq;
    }

    public final Long getSportId() {
        return this.sportId;
    }

    public /* synthetic */ EventListRequestData(Integer num, Long l, Integer num2, Integer num3, Long l2, List list, Integer num4, Integer num5, String str, String str2, String str3, String str4, Long l3, List list2, List list3, String str5, String str6, String str7, String str8, List list4, Integer num6, Integer num7, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : l, (i & 4) != 0 ? 100 : num2, (i & 8) != 0 ? 1 : num3, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? 1 : num5, (i & 256) != 0 ? null : str, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : l3, (i & 8192) != 0 ? null : list2, (i & 16384) != 0 ? null : list3, (i & 32768) != 0 ? null : str5, (i & 65536) != 0 ? null : str6, (i & 131072) != 0 ? null : str7, (i & 262144) != 0 ? null : str8, (i & 524288) != 0 ? null : list4, (i & 1048576) != 0 ? null : num6, (i & 2097152) != 0 ? null : num7, (i & 4194304) != 0 ? AppLanguageManagerKt.DEFAULT_SHORT_STRING_LOCALE : str9, (i & 8388608) != 0 ? null : str10);
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final Integer getOddsExists() {
        return this.oddsExists;
    }

    public final Long getLeagueId() {
        return this.leagueId;
    }

    public final List<Long> getLeagueIdList() {
        return this.leagueIdList;
    }

    public final Integer isTopEq() {
        return this.isTopEq;
    }

    public final Integer getMain() {
        return this.main;
    }

    public final String getTeam1eq() {
        return this.team1eq;
    }

    public final String getTeam1neq() {
        return this.team1neq;
    }

    public final String getTeam2eq() {
        return this.team2eq;
    }

    public final String getTeam2neq() {
        return this.team2neq;
    }

    public final Long getEventId() {
        return this.eventId;
    }

    public final List<Long> getEventIdList() {
        return this.eventIdList;
    }

    public final List<Integer> getStatusIn() {
        return this.statusIn;
    }

    public final String getTimeGreatThan() {
        return this.timeGreatThan;
    }

    public final String getTimeGreatThanEq() {
        return this.timeGreatThanEq;
    }

    public final String getTimeLessThan() {
        return this.timeLessThan;
    }

    public final String getTimeLessThanEq() {
        return this.timeLessThanEq;
    }

    public final List<String> getRelations() {
        return this.relations;
    }

    public final Integer getPeriod() {
        return this.period;
    }

    public final Integer getPage() {
        return this.page;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getSearch() {
        return this.search;
    }
}
