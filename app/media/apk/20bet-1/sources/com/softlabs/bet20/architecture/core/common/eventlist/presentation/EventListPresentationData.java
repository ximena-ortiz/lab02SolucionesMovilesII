package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode;
import com.softlabs.network.model.response.events.MatchStatisticData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListPresentationData.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006ABCDEFB{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0016HÆ\u0003J\t\u00101\u001a\u00020\u0016HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u0095\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0013\u0010<\u001a\u00020\u00162\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\fHÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006G"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "", "id", "", "staticData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$StaticData;", "leagueStaticData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$LeagueStaticData;", GlobalKt.ARG_SPORT_ID, "scoreFields", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$ScoreFields;", "timeTextView", "", "eventStatus", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$EventStatusPresentation;", "outcomeGroups", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$OutcomeGroup;", "onClick", "Lkotlin/Function0;", "", "isTop", "", "isLiveTop", "redCards", "Lcom/softlabs/network/model/response/events/MatchStatisticData;", "(JLcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$StaticData;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$LeagueStaticData;JLcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$ScoreFields;Ljava/lang/String;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$EventStatusPresentation;Ljava/util/List;Lkotlin/jvm/functions/Function0;ZZLcom/softlabs/network/model/response/events/MatchStatisticData;)V", "getEventStatus", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$EventStatusPresentation;", "getId", "()J", "()Z", "getLeagueStaticData", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$LeagueStaticData;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getOutcomeGroups", "()Ljava/util/List;", "getRedCards", "()Lcom/softlabs/network/model/response/events/MatchStatisticData;", "getScoreFields", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$ScoreFields;", "getSportId", "getStaticData", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$StaticData;", "getTimeTextView", "()Ljava/lang/String;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "EventStatusPresentation", "LeagueStaticData", "Outcome", "OutcomeGroup", "ScoreFields", "StaticData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListPresentationData {
    public static final int $stable = 8;
    private final EventStatusPresentation eventStatus;
    private final long id;
    private final boolean isLiveTop;
    private final boolean isTop;
    private final LeagueStaticData leagueStaticData;
    private final Function0<Unit> onClick;
    private final List<OutcomeGroup> outcomeGroups;
    private final MatchStatisticData redCards;
    private final ScoreFields scoreFields;
    private final long sportId;
    private final StaticData staticData;
    private final String timeTextView;

    public final long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isTop;
    }

    public final boolean component11() {
        return this.isLiveTop;
    }

    public final MatchStatisticData component12() {
        return this.redCards;
    }

    public final StaticData component2() {
        return this.staticData;
    }

    public final LeagueStaticData component3() {
        return this.leagueStaticData;
    }

    public final long component4() {
        return this.sportId;
    }

    public final ScoreFields component5() {
        return this.scoreFields;
    }

    public final String component6() {
        return this.timeTextView;
    }

    public final EventStatusPresentation component7() {
        return this.eventStatus;
    }

    public final List<OutcomeGroup> component8() {
        return this.outcomeGroups;
    }

    public final Function0<Unit> component9() {
        return this.onClick;
    }

    public final EventListPresentationData copy(long j, StaticData staticData, LeagueStaticData leagueStaticData, long j2, ScoreFields scoreFields, String timeTextView, EventStatusPresentation eventStatus, List<OutcomeGroup> outcomeGroups, Function0<Unit> function0, boolean z, boolean z2, MatchStatisticData matchStatisticData) {
        Intrinsics.checkNotNullParameter(staticData, "staticData");
        Intrinsics.checkNotNullParameter(timeTextView, "timeTextView");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(outcomeGroups, "outcomeGroups");
        return new EventListPresentationData(j, staticData, leagueStaticData, j2, scoreFields, timeTextView, eventStatus, outcomeGroups, function0, z, z2, matchStatisticData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventListPresentationData) {
            EventListPresentationData eventListPresentationData = (EventListPresentationData) obj;
            return this.id == eventListPresentationData.id && Intrinsics.areEqual(this.staticData, eventListPresentationData.staticData) && Intrinsics.areEqual(this.leagueStaticData, eventListPresentationData.leagueStaticData) && this.sportId == eventListPresentationData.sportId && Intrinsics.areEqual(this.scoreFields, eventListPresentationData.scoreFields) && Intrinsics.areEqual(this.timeTextView, eventListPresentationData.timeTextView) && this.eventStatus == eventListPresentationData.eventStatus && Intrinsics.areEqual(this.outcomeGroups, eventListPresentationData.outcomeGroups) && Intrinsics.areEqual(this.onClick, eventListPresentationData.onClick) && this.isTop == eventListPresentationData.isTop && this.isLiveTop == eventListPresentationData.isLiveTop && Intrinsics.areEqual(this.redCards, eventListPresentationData.redCards);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.staticData.hashCode()) * 31;
        LeagueStaticData leagueStaticData = this.leagueStaticData;
        int hashCode = (((m + (leagueStaticData == null ? 0 : leagueStaticData.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31;
        ScoreFields scoreFields = this.scoreFields;
        int hashCode2 = (((((((hashCode + (scoreFields == null ? 0 : scoreFields.hashCode())) * 31) + this.timeTextView.hashCode()) * 31) + this.eventStatus.hashCode()) * 31) + this.outcomeGroups.hashCode()) * 31;
        Function0<Unit> function0 = this.onClick;
        int hashCode3 = (hashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        boolean z = this.isTop;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode3 + i) * 31;
        boolean z2 = this.isLiveTop;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        MatchStatisticData matchStatisticData = this.redCards;
        return i3 + (matchStatisticData != null ? matchStatisticData.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        StaticData staticData = this.staticData;
        LeagueStaticData leagueStaticData = this.leagueStaticData;
        long j2 = this.sportId;
        ScoreFields scoreFields = this.scoreFields;
        String str = this.timeTextView;
        EventStatusPresentation eventStatusPresentation = this.eventStatus;
        List<OutcomeGroup> list = this.outcomeGroups;
        Function0<Unit> function0 = this.onClick;
        boolean z = this.isTop;
        boolean z2 = this.isLiveTop;
        MatchStatisticData matchStatisticData = this.redCards;
        return "EventListPresentationData(id=" + j + ", staticData=" + staticData + ", leagueStaticData=" + leagueStaticData + ", sportId=" + j2 + ", scoreFields=" + scoreFields + ", timeTextView=" + str + ", eventStatus=" + eventStatusPresentation + ", outcomeGroups=" + list + ", onClick=" + function0 + ", isTop=" + z + ", isLiveTop=" + z2 + ", redCards=" + matchStatisticData + ")";
    }

    public EventListPresentationData(long j, StaticData staticData, LeagueStaticData leagueStaticData, long j2, ScoreFields scoreFields, String timeTextView, EventStatusPresentation eventStatus, List<OutcomeGroup> outcomeGroups, Function0<Unit> function0, boolean z, boolean z2, MatchStatisticData matchStatisticData) {
        Intrinsics.checkNotNullParameter(staticData, "staticData");
        Intrinsics.checkNotNullParameter(timeTextView, "timeTextView");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(outcomeGroups, "outcomeGroups");
        this.id = j;
        this.staticData = staticData;
        this.leagueStaticData = leagueStaticData;
        this.sportId = j2;
        this.scoreFields = scoreFields;
        this.timeTextView = timeTextView;
        this.eventStatus = eventStatus;
        this.outcomeGroups = outcomeGroups;
        this.onClick = function0;
        this.isTop = z;
        this.isLiveTop = z2;
        this.redCards = matchStatisticData;
    }

    public /* synthetic */ EventListPresentationData(long j, StaticData staticData, LeagueStaticData leagueStaticData, long j2, ScoreFields scoreFields, String str, EventStatusPresentation eventStatusPresentation, List list, Function0 function0, boolean z, boolean z2, MatchStatisticData matchStatisticData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, staticData, leagueStaticData, j2, scoreFields, str, eventStatusPresentation, list, (i & 256) != 0 ? null : function0, z, z2, matchStatisticData);
    }

    public final long getId() {
        return this.id;
    }

    public final StaticData getStaticData() {
        return this.staticData;
    }

    public final LeagueStaticData getLeagueStaticData() {
        return this.leagueStaticData;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final ScoreFields getScoreFields() {
        return this.scoreFields;
    }

    public final String getTimeTextView() {
        return this.timeTextView;
    }

    public final EventStatusPresentation getEventStatus() {
        return this.eventStatus;
    }

    public final List<OutcomeGroup> getOutcomeGroups() {
        return this.outcomeGroups;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final boolean isTop() {
        return this.isTop;
    }

    public final boolean isLiveTop() {
        return this.isLiveTop;
    }

    public final MatchStatisticData getRedCards() {
        return this.redCards;
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\bHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$OutcomeGroup;", "", "outcomes", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome;", "groupName", "", "status", "", "(Ljava/util/List;Ljava/lang/String;I)V", "getGroupName", "()Ljava/lang/String;", "getOutcomes", "()Ljava/util/List;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class OutcomeGroup {
        public static final int $stable = 8;
        private final String groupName;
        private final List<Outcome> outcomes;
        private final int status;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OutcomeGroup copy$default(OutcomeGroup outcomeGroup, List list, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = outcomeGroup.outcomes;
            }
            if ((i2 & 2) != 0) {
                str = outcomeGroup.groupName;
            }
            if ((i2 & 4) != 0) {
                i = outcomeGroup.status;
            }
            return outcomeGroup.copy(list, str, i);
        }

        public final List<Outcome> component1() {
            return this.outcomes;
        }

        public final String component2() {
            return this.groupName;
        }

        public final int component3() {
            return this.status;
        }

        public final OutcomeGroup copy(List<Outcome> outcomes, String groupName, int i) {
            Intrinsics.checkNotNullParameter(outcomes, "outcomes");
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            return new OutcomeGroup(outcomes, groupName, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OutcomeGroup) {
                OutcomeGroup outcomeGroup = (OutcomeGroup) obj;
                return Intrinsics.areEqual(this.outcomes, outcomeGroup.outcomes) && Intrinsics.areEqual(this.groupName, outcomeGroup.groupName) && this.status == outcomeGroup.status;
            }
            return false;
        }

        public int hashCode() {
            return (((this.outcomes.hashCode() * 31) + this.groupName.hashCode()) * 31) + this.status;
        }

        public String toString() {
            List<Outcome> list = this.outcomes;
            String str = this.groupName;
            int i = this.status;
            return "OutcomeGroup(outcomes=" + list + ", groupName=" + str + ", status=" + i + ")";
        }

        public OutcomeGroup(List<Outcome> outcomes, String groupName, int i) {
            Intrinsics.checkNotNullParameter(outcomes, "outcomes");
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.outcomes = outcomes;
            this.groupName = groupName;
            this.status = i;
        }

        public final List<Outcome> getOutcomes() {
            return this.outcomes;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003#$%B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome;", "", "outcomeStatus", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;", "name", "", "newOdd", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$Odds;", "clickData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeClick;", GlobalKt.ARG_DISPLAY_MODE, "Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;", "(Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;Ljava/lang/String;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$Odds;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeClick;Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;)V", "getClickData", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeClick;", "getMode", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;", "getName", "()Ljava/lang/String;", "getNewOdd", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$Odds;", "getOutcomeStatus", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Odds", "OutcomeClick", "OutcomeStatus", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Outcome {
        public static final int $stable = 0;
        private final OutcomeClick clickData;
        private final OutcomeMode mode;
        private final String name;
        private final Odds newOdd;
        private final OutcomeStatus outcomeStatus;

        public static /* synthetic */ Outcome copy$default(Outcome outcome, OutcomeStatus outcomeStatus, String str, Odds odds, OutcomeClick outcomeClick, OutcomeMode outcomeMode, int i, Object obj) {
            if ((i & 1) != 0) {
                outcomeStatus = outcome.outcomeStatus;
            }
            if ((i & 2) != 0) {
                str = outcome.name;
            }
            String str2 = str;
            if ((i & 4) != 0) {
                odds = outcome.newOdd;
            }
            Odds odds2 = odds;
            if ((i & 8) != 0) {
                outcomeClick = outcome.clickData;
            }
            OutcomeClick outcomeClick2 = outcomeClick;
            if ((i & 16) != 0) {
                outcomeMode = outcome.mode;
            }
            return outcome.copy(outcomeStatus, str2, odds2, outcomeClick2, outcomeMode);
        }

        public final OutcomeStatus component1() {
            return this.outcomeStatus;
        }

        public final String component2() {
            return this.name;
        }

        public final Odds component3() {
            return this.newOdd;
        }

        public final OutcomeClick component4() {
            return this.clickData;
        }

        public final OutcomeMode component5() {
            return this.mode;
        }

        public final Outcome copy(OutcomeStatus outcomeStatus, String name, Odds newOdd, OutcomeClick outcomeClick, OutcomeMode mode) {
            Intrinsics.checkNotNullParameter(outcomeStatus, "outcomeStatus");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(newOdd, "newOdd");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Outcome(outcomeStatus, name, newOdd, outcomeClick, mode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Outcome) {
                Outcome outcome = (Outcome) obj;
                return Intrinsics.areEqual(this.outcomeStatus, outcome.outcomeStatus) && Intrinsics.areEqual(this.name, outcome.name) && Intrinsics.areEqual(this.newOdd, outcome.newOdd) && Intrinsics.areEqual(this.clickData, outcome.clickData) && this.mode == outcome.mode;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((((this.outcomeStatus.hashCode() * 31) + this.name.hashCode()) * 31) + this.newOdd.hashCode()) * 31;
            OutcomeClick outcomeClick = this.clickData;
            return ((hashCode + (outcomeClick == null ? 0 : outcomeClick.hashCode())) * 31) + this.mode.hashCode();
        }

        public String toString() {
            OutcomeStatus outcomeStatus = this.outcomeStatus;
            String str = this.name;
            Odds odds = this.newOdd;
            OutcomeClick outcomeClick = this.clickData;
            OutcomeMode outcomeMode = this.mode;
            return "Outcome(outcomeStatus=" + outcomeStatus + ", name=" + str + ", newOdd=" + odds + ", clickData=" + outcomeClick + ", mode=" + outcomeMode + ")";
        }

        public Outcome(OutcomeStatus outcomeStatus, String name, Odds newOdd, OutcomeClick outcomeClick, OutcomeMode mode) {
            Intrinsics.checkNotNullParameter(outcomeStatus, "outcomeStatus");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(newOdd, "newOdd");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.outcomeStatus = outcomeStatus;
            this.name = name;
            this.newOdd = newOdd;
            this.clickData = outcomeClick;
            this.mode = mode;
        }

        public final OutcomeStatus getOutcomeStatus() {
            return this.outcomeStatus;
        }

        public final String getName() {
            return this.name;
        }

        public final Odds getNewOdd() {
            return this.newOdd;
        }

        public final OutcomeClick getClickData() {
            return this.clickData;
        }

        public final OutcomeMode getMode() {
            return this.mode;
        }

        /* compiled from: EventListPresentationData.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0007J$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$Odds;", "", "newOdd", "", "isUp", "", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNewOdd", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$Odds;", "equals", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class Odds {
            public static final int $stable = 0;
            private final Boolean isUp;
            private final String newOdd;

            public static /* synthetic */ Odds copy$default(Odds odds, String str, Boolean bool, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = odds.newOdd;
                }
                if ((i & 2) != 0) {
                    bool = odds.isUp;
                }
                return odds.copy(str, bool);
            }

            public final String component1() {
                return this.newOdd;
            }

            public final Boolean component2() {
                return this.isUp;
            }

            public final Odds copy(String newOdd, Boolean bool) {
                Intrinsics.checkNotNullParameter(newOdd, "newOdd");
                return new Odds(newOdd, bool);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Odds) {
                    Odds odds = (Odds) obj;
                    return Intrinsics.areEqual(this.newOdd, odds.newOdd) && Intrinsics.areEqual(this.isUp, odds.isUp);
                }
                return false;
            }

            public int hashCode() {
                int hashCode = this.newOdd.hashCode() * 31;
                Boolean bool = this.isUp;
                return hashCode + (bool == null ? 0 : bool.hashCode());
            }

            public String toString() {
                String str = this.newOdd;
                Boolean bool = this.isUp;
                return "Odds(newOdd=" + str + ", isUp=" + bool + ")";
            }

            public Odds(String newOdd, Boolean bool) {
                Intrinsics.checkNotNullParameter(newOdd, "newOdd");
                this.newOdd = newOdd;
                this.isUp = bool;
            }

            public final String getNewOdd() {
                return this.newOdd;
            }

            public final Boolean isUp() {
                return this.isUp;
            }
        }

        /* compiled from: EventListPresentationData.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeClick;", "", "isSelected", "", "onClick", "Lkotlin/Function0;", "", "(ZLkotlin/jvm/functions/Function0;)V", "()Z", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class OutcomeClick {
            public static final int $stable = 0;
            private final boolean isSelected;
            private final Function0<Unit> onClick;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OutcomeClick copy$default(OutcomeClick outcomeClick, boolean z, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = outcomeClick.isSelected;
                }
                if ((i & 2) != 0) {
                    function0 = outcomeClick.onClick;
                }
                return outcomeClick.copy(z, function0);
            }

            public final boolean component1() {
                return this.isSelected;
            }

            public final Function0<Unit> component2() {
                return this.onClick;
            }

            public final OutcomeClick copy(boolean z, Function0<Unit> function0) {
                return new OutcomeClick(z, function0);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof OutcomeClick) {
                    OutcomeClick outcomeClick = (OutcomeClick) obj;
                    return this.isSelected == outcomeClick.isSelected && Intrinsics.areEqual(this.onClick, outcomeClick.onClick);
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            public int hashCode() {
                boolean z = this.isSelected;
                ?? r0 = z;
                if (z) {
                    r0 = 1;
                }
                int i = r0 * 31;
                Function0<Unit> function0 = this.onClick;
                return i + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                boolean z = this.isSelected;
                Function0<Unit> function0 = this.onClick;
                return "OutcomeClick(isSelected=" + z + ", onClick=" + function0 + ")";
            }

            public OutcomeClick(boolean z, Function0<Unit> function0) {
                this.isSelected = z;
                this.onClick = function0;
            }

            public /* synthetic */ OutcomeClick(boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? null : function0);
            }

            public final boolean isSelected() {
                return this.isSelected;
            }

            public final Function0<Unit> getOnClick() {
                return this.onClick;
            }
        }

        /* compiled from: EventListPresentationData.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;", "", "status", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus$OutcomeStatus;", "isSelected", "", "(Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus$OutcomeStatus;Z)V", "()Z", "getStatus", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus$OutcomeStatus;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "OutcomeStatus", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class OutcomeStatus {
            public static final int $stable = 0;
            private final boolean isSelected;
            private final EnumC0107OutcomeStatus status;

            public static /* synthetic */ OutcomeStatus copy$default(OutcomeStatus outcomeStatus, EnumC0107OutcomeStatus enumC0107OutcomeStatus, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    enumC0107OutcomeStatus = outcomeStatus.status;
                }
                if ((i & 2) != 0) {
                    z = outcomeStatus.isSelected;
                }
                return outcomeStatus.copy(enumC0107OutcomeStatus, z);
            }

            public final EnumC0107OutcomeStatus component1() {
                return this.status;
            }

            public final boolean component2() {
                return this.isSelected;
            }

            public final OutcomeStatus copy(EnumC0107OutcomeStatus status, boolean z) {
                Intrinsics.checkNotNullParameter(status, "status");
                return new OutcomeStatus(status, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof OutcomeStatus) {
                    OutcomeStatus outcomeStatus = (OutcomeStatus) obj;
                    return this.status == outcomeStatus.status && this.isSelected == outcomeStatus.isSelected;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public int hashCode() {
                int hashCode = this.status.hashCode() * 31;
                boolean z = this.isSelected;
                int i = z;
                if (z != 0) {
                    i = 1;
                }
                return hashCode + i;
            }

            public String toString() {
                EnumC0107OutcomeStatus enumC0107OutcomeStatus = this.status;
                boolean z = this.isSelected;
                return "OutcomeStatus(status=" + enumC0107OutcomeStatus + ", isSelected=" + z + ")";
            }

            public OutcomeStatus(EnumC0107OutcomeStatus status, boolean z) {
                Intrinsics.checkNotNullParameter(status, "status");
                this.status = status;
                this.isSelected = z;
            }

            public final EnumC0107OutcomeStatus getStatus() {
                return this.status;
            }

            public final boolean isSelected() {
                return this.isSelected;
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: EventListPresentationData.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus$OutcomeStatus;", "", "(Ljava/lang/String;I)V", "OutcomeSimple", "OutcomeSuspended", "OutcomeBetAnimated", "OutcomeOddAnimation", "OutcomeNull", "Forecast", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData$Outcome$OutcomeStatus$OutcomeStatus  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class EnumC0107OutcomeStatus {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ EnumC0107OutcomeStatus[] $VALUES;
                public static final EnumC0107OutcomeStatus OutcomeSimple = new EnumC0107OutcomeStatus("OutcomeSimple", 0);
                public static final EnumC0107OutcomeStatus OutcomeSuspended = new EnumC0107OutcomeStatus("OutcomeSuspended", 1);
                public static final EnumC0107OutcomeStatus OutcomeBetAnimated = new EnumC0107OutcomeStatus("OutcomeBetAnimated", 2);
                public static final EnumC0107OutcomeStatus OutcomeOddAnimation = new EnumC0107OutcomeStatus("OutcomeOddAnimation", 3);
                public static final EnumC0107OutcomeStatus OutcomeNull = new EnumC0107OutcomeStatus("OutcomeNull", 4);
                public static final EnumC0107OutcomeStatus Forecast = new EnumC0107OutcomeStatus("Forecast", 5);

                private static final /* synthetic */ EnumC0107OutcomeStatus[] $values() {
                    return new EnumC0107OutcomeStatus[]{OutcomeSimple, OutcomeSuspended, OutcomeBetAnimated, OutcomeOddAnimation, OutcomeNull, Forecast};
                }

                public static EnumEntries<EnumC0107OutcomeStatus> getEntries() {
                    return $ENTRIES;
                }

                public static EnumC0107OutcomeStatus valueOf(String str) {
                    return (EnumC0107OutcomeStatus) Enum.valueOf(EnumC0107OutcomeStatus.class, str);
                }

                public static EnumC0107OutcomeStatus[] values() {
                    return (EnumC0107OutcomeStatus[]) $VALUES.clone();
                }

                private EnumC0107OutcomeStatus(String str, int i) {
                }

                static {
                    EnumC0107OutcomeStatus[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }
            }
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$LeagueStaticData;", "", "leagueId", "", "leagueImageUrl", "", "leagueText", "(JLjava/lang/String;Ljava/lang/String;)V", "getLeagueId", "()J", "getLeagueImageUrl", "()Ljava/lang/String;", "getLeagueText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class LeagueStaticData {
        public static final int $stable = 0;
        private final long leagueId;
        private final String leagueImageUrl;
        private final String leagueText;

        public static /* synthetic */ LeagueStaticData copy$default(LeagueStaticData leagueStaticData, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = leagueStaticData.leagueId;
            }
            if ((i & 2) != 0) {
                str = leagueStaticData.leagueImageUrl;
            }
            if ((i & 4) != 0) {
                str2 = leagueStaticData.leagueText;
            }
            return leagueStaticData.copy(j, str, str2);
        }

        public final long component1() {
            return this.leagueId;
        }

        public final String component2() {
            return this.leagueImageUrl;
        }

        public final String component3() {
            return this.leagueText;
        }

        public final LeagueStaticData copy(long j, String str, String leagueText) {
            Intrinsics.checkNotNullParameter(leagueText, "leagueText");
            return new LeagueStaticData(j, str, leagueText);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LeagueStaticData) {
                LeagueStaticData leagueStaticData = (LeagueStaticData) obj;
                return this.leagueId == leagueStaticData.leagueId && Intrinsics.areEqual(this.leagueImageUrl, leagueStaticData.leagueImageUrl) && Intrinsics.areEqual(this.leagueText, leagueStaticData.leagueText);
            }
            return false;
        }

        public int hashCode() {
            int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId) * 31;
            String str = this.leagueImageUrl;
            return ((m + (str == null ? 0 : str.hashCode())) * 31) + this.leagueText.hashCode();
        }

        public String toString() {
            long j = this.leagueId;
            String str = this.leagueImageUrl;
            String str2 = this.leagueText;
            return "LeagueStaticData(leagueId=" + j + ", leagueImageUrl=" + str + ", leagueText=" + str2 + ")";
        }

        public LeagueStaticData(long j, String str, String leagueText) {
            Intrinsics.checkNotNullParameter(leagueText, "leagueText");
            this.leagueId = j;
            this.leagueImageUrl = str;
            this.leagueText = leagueText;
        }

        public final long getLeagueId() {
            return this.leagueId;
        }

        public final String getLeagueImageUrl() {
            return this.leagueImageUrl;
        }

        public final String getLeagueText() {
            return this.leagueText;
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003Jw\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$StaticData;", "", "marketDescriptionIsVisible", "", "getAllOutcomesIsVisible", "hotIsVisible", "analyticIsVisible", "broadcastIsVisible", "eventStatusIconIsVisible", "marketAnalyticsIsVisible", "sportIconId", "", "team1TextCompetitor", "team2TextCompetitor", "marketsCount", "(ZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnalyticIsVisible", "()Z", "getBroadcastIsVisible", "getEventStatusIconIsVisible", "getGetAllOutcomesIsVisible", "getHotIsVisible", "getMarketAnalyticsIsVisible", "getMarketDescriptionIsVisible", "getMarketsCount", "()Ljava/lang/String;", "getSportIconId", "getTeam1TextCompetitor", "getTeam2TextCompetitor", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class StaticData {
        public static final int $stable = 0;
        private final boolean analyticIsVisible;
        private final boolean broadcastIsVisible;
        private final boolean eventStatusIconIsVisible;
        private final boolean getAllOutcomesIsVisible;
        private final boolean hotIsVisible;
        private final boolean marketAnalyticsIsVisible;
        private final boolean marketDescriptionIsVisible;
        private final String marketsCount;
        private final String sportIconId;
        private final String team1TextCompetitor;
        private final String team2TextCompetitor;

        public final boolean component1() {
            return this.marketDescriptionIsVisible;
        }

        public final String component10() {
            return this.team2TextCompetitor;
        }

        public final String component11() {
            return this.marketsCount;
        }

        public final boolean component2() {
            return this.getAllOutcomesIsVisible;
        }

        public final boolean component3() {
            return this.hotIsVisible;
        }

        public final boolean component4() {
            return this.analyticIsVisible;
        }

        public final boolean component5() {
            return this.broadcastIsVisible;
        }

        public final boolean component6() {
            return this.eventStatusIconIsVisible;
        }

        public final boolean component7() {
            return this.marketAnalyticsIsVisible;
        }

        public final String component8() {
            return this.sportIconId;
        }

        public final String component9() {
            return this.team1TextCompetitor;
        }

        public final StaticData copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String sportIconId, String team1TextCompetitor, String team2TextCompetitor, String marketsCount) {
            Intrinsics.checkNotNullParameter(sportIconId, "sportIconId");
            Intrinsics.checkNotNullParameter(team1TextCompetitor, "team1TextCompetitor");
            Intrinsics.checkNotNullParameter(team2TextCompetitor, "team2TextCompetitor");
            Intrinsics.checkNotNullParameter(marketsCount, "marketsCount");
            return new StaticData(z, z2, z3, z4, z5, z6, z7, sportIconId, team1TextCompetitor, team2TextCompetitor, marketsCount);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StaticData) {
                StaticData staticData = (StaticData) obj;
                return this.marketDescriptionIsVisible == staticData.marketDescriptionIsVisible && this.getAllOutcomesIsVisible == staticData.getAllOutcomesIsVisible && this.hotIsVisible == staticData.hotIsVisible && this.analyticIsVisible == staticData.analyticIsVisible && this.broadcastIsVisible == staticData.broadcastIsVisible && this.eventStatusIconIsVisible == staticData.eventStatusIconIsVisible && this.marketAnalyticsIsVisible == staticData.marketAnalyticsIsVisible && Intrinsics.areEqual(this.sportIconId, staticData.sportIconId) && Intrinsics.areEqual(this.team1TextCompetitor, staticData.team1TextCompetitor) && Intrinsics.areEqual(this.team2TextCompetitor, staticData.team2TextCompetitor) && Intrinsics.areEqual(this.marketsCount, staticData.marketsCount);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
        public int hashCode() {
            boolean z = this.marketDescriptionIsVisible;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            ?? r2 = this.getAllOutcomesIsVisible;
            int i2 = r2;
            if (r2 != 0) {
                i2 = 1;
            }
            int i3 = (i + i2) * 31;
            ?? r22 = this.hotIsVisible;
            int i4 = r22;
            if (r22 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            ?? r23 = this.analyticIsVisible;
            int i6 = r23;
            if (r23 != 0) {
                i6 = 1;
            }
            int i7 = (i5 + i6) * 31;
            ?? r24 = this.broadcastIsVisible;
            int i8 = r24;
            if (r24 != 0) {
                i8 = 1;
            }
            int i9 = (i7 + i8) * 31;
            ?? r25 = this.eventStatusIconIsVisible;
            int i10 = r25;
            if (r25 != 0) {
                i10 = 1;
            }
            int i11 = (i9 + i10) * 31;
            boolean z2 = this.marketAnalyticsIsVisible;
            return ((((((((i11 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.sportIconId.hashCode()) * 31) + this.team1TextCompetitor.hashCode()) * 31) + this.team2TextCompetitor.hashCode()) * 31) + this.marketsCount.hashCode();
        }

        public String toString() {
            boolean z = this.marketDescriptionIsVisible;
            boolean z2 = this.getAllOutcomesIsVisible;
            boolean z3 = this.hotIsVisible;
            boolean z4 = this.analyticIsVisible;
            boolean z5 = this.broadcastIsVisible;
            boolean z6 = this.eventStatusIconIsVisible;
            boolean z7 = this.marketAnalyticsIsVisible;
            String str = this.sportIconId;
            String str2 = this.team1TextCompetitor;
            String str3 = this.team2TextCompetitor;
            String str4 = this.marketsCount;
            return "StaticData(marketDescriptionIsVisible=" + z + ", getAllOutcomesIsVisible=" + z2 + ", hotIsVisible=" + z3 + ", analyticIsVisible=" + z4 + ", broadcastIsVisible=" + z5 + ", eventStatusIconIsVisible=" + z6 + ", marketAnalyticsIsVisible=" + z7 + ", sportIconId=" + str + ", team1TextCompetitor=" + str2 + ", team2TextCompetitor=" + str3 + ", marketsCount=" + str4 + ")";
        }

        public StaticData(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String sportIconId, String team1TextCompetitor, String team2TextCompetitor, String marketsCount) {
            Intrinsics.checkNotNullParameter(sportIconId, "sportIconId");
            Intrinsics.checkNotNullParameter(team1TextCompetitor, "team1TextCompetitor");
            Intrinsics.checkNotNullParameter(team2TextCompetitor, "team2TextCompetitor");
            Intrinsics.checkNotNullParameter(marketsCount, "marketsCount");
            this.marketDescriptionIsVisible = z;
            this.getAllOutcomesIsVisible = z2;
            this.hotIsVisible = z3;
            this.analyticIsVisible = z4;
            this.broadcastIsVisible = z5;
            this.eventStatusIconIsVisible = z6;
            this.marketAnalyticsIsVisible = z7;
            this.sportIconId = sportIconId;
            this.team1TextCompetitor = team1TextCompetitor;
            this.team2TextCompetitor = team2TextCompetitor;
            this.marketsCount = marketsCount;
        }

        public final boolean getMarketDescriptionIsVisible() {
            return this.marketDescriptionIsVisible;
        }

        public final boolean getGetAllOutcomesIsVisible() {
            return this.getAllOutcomesIsVisible;
        }

        public final boolean getHotIsVisible() {
            return this.hotIsVisible;
        }

        public final boolean getAnalyticIsVisible() {
            return this.analyticIsVisible;
        }

        public final boolean getBroadcastIsVisible() {
            return this.broadcastIsVisible;
        }

        public final boolean getEventStatusIconIsVisible() {
            return this.eventStatusIconIsVisible;
        }

        public final boolean getMarketAnalyticsIsVisible() {
            return this.marketAnalyticsIsVisible;
        }

        public final String getSportIconId() {
            return this.sportIconId;
        }

        public final String getTeam1TextCompetitor() {
            return this.team1TextCompetitor;
        }

        public final String getTeam2TextCompetitor() {
            return this.team2TextCompetitor;
        }

        public final String getMarketsCount() {
            return this.marketsCount;
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$ScoreFields;", "", "scoreType", "", "inning", "", "homeGameScore", "", "awayGameScore", "team1MiddleScore", "team2MiddleScore", "team1MainScore", "team2MainScore", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAwayGameScore", "()Ljava/lang/String;", "getHomeGameScore", "getInning", "()I", "getScoreType", "()J", "getTeam1MainScore", "getTeam1MiddleScore", "getTeam2MainScore", "getTeam2MiddleScore", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ScoreFields {
        public static final int $stable = 0;
        private final String awayGameScore;
        private final String homeGameScore;
        private final int inning;
        private final long scoreType;
        private final String team1MainScore;
        private final String team1MiddleScore;
        private final String team2MainScore;
        private final String team2MiddleScore;

        public final long component1() {
            return this.scoreType;
        }

        public final int component2() {
            return this.inning;
        }

        public final String component3() {
            return this.homeGameScore;
        }

        public final String component4() {
            return this.awayGameScore;
        }

        public final String component5() {
            return this.team1MiddleScore;
        }

        public final String component6() {
            return this.team2MiddleScore;
        }

        public final String component7() {
            return this.team1MainScore;
        }

        public final String component8() {
            return this.team2MainScore;
        }

        public final ScoreFields copy(long j, int i, String homeGameScore, String awayGameScore, String team1MiddleScore, String team2MiddleScore, String str, String str2) {
            Intrinsics.checkNotNullParameter(homeGameScore, "homeGameScore");
            Intrinsics.checkNotNullParameter(awayGameScore, "awayGameScore");
            Intrinsics.checkNotNullParameter(team1MiddleScore, "team1MiddleScore");
            Intrinsics.checkNotNullParameter(team2MiddleScore, "team2MiddleScore");
            return new ScoreFields(j, i, homeGameScore, awayGameScore, team1MiddleScore, team2MiddleScore, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ScoreFields) {
                ScoreFields scoreFields = (ScoreFields) obj;
                return this.scoreType == scoreFields.scoreType && this.inning == scoreFields.inning && Intrinsics.areEqual(this.homeGameScore, scoreFields.homeGameScore) && Intrinsics.areEqual(this.awayGameScore, scoreFields.awayGameScore) && Intrinsics.areEqual(this.team1MiddleScore, scoreFields.team1MiddleScore) && Intrinsics.areEqual(this.team2MiddleScore, scoreFields.team2MiddleScore) && Intrinsics.areEqual(this.team1MainScore, scoreFields.team1MainScore) && Intrinsics.areEqual(this.team2MainScore, scoreFields.team2MainScore);
            }
            return false;
        }

        public int hashCode() {
            int m = ((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.scoreType) * 31) + this.inning) * 31) + this.homeGameScore.hashCode()) * 31) + this.awayGameScore.hashCode()) * 31) + this.team1MiddleScore.hashCode()) * 31) + this.team2MiddleScore.hashCode()) * 31;
            String str = this.team1MainScore;
            int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.team2MainScore;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            long j = this.scoreType;
            int i = this.inning;
            String str = this.homeGameScore;
            String str2 = this.awayGameScore;
            String str3 = this.team1MiddleScore;
            String str4 = this.team2MiddleScore;
            String str5 = this.team1MainScore;
            String str6 = this.team2MainScore;
            return "ScoreFields(scoreType=" + j + ", inning=" + i + ", homeGameScore=" + str + ", awayGameScore=" + str2 + ", team1MiddleScore=" + str3 + ", team2MiddleScore=" + str4 + ", team1MainScore=" + str5 + ", team2MainScore=" + str6 + ")";
        }

        public ScoreFields(long j, int i, String homeGameScore, String awayGameScore, String team1MiddleScore, String team2MiddleScore, String str, String str2) {
            Intrinsics.checkNotNullParameter(homeGameScore, "homeGameScore");
            Intrinsics.checkNotNullParameter(awayGameScore, "awayGameScore");
            Intrinsics.checkNotNullParameter(team1MiddleScore, "team1MiddleScore");
            Intrinsics.checkNotNullParameter(team2MiddleScore, "team2MiddleScore");
            this.scoreType = j;
            this.inning = i;
            this.homeGameScore = homeGameScore;
            this.awayGameScore = awayGameScore;
            this.team1MiddleScore = team1MiddleScore;
            this.team2MiddleScore = team2MiddleScore;
            this.team1MainScore = str;
            this.team2MainScore = str2;
        }

        public final long getScoreType() {
            return this.scoreType;
        }

        public final int getInning() {
            return this.inning;
        }

        public final String getHomeGameScore() {
            return this.homeGameScore;
        }

        public final String getAwayGameScore() {
            return this.awayGameScore;
        }

        public final String getTeam1MiddleScore() {
            return this.team1MiddleScore;
        }

        public final String getTeam2MiddleScore() {
            return this.team2MiddleScore;
        }

        public final String getTeam1MainScore() {
            return this.team1MainScore;
        }

        public final String getTeam2MainScore() {
            return this.team2MainScore;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$EventStatusPresentation;", "", "(Ljava/lang/String;I)V", "LINE", "ONLINE", "STOPPED", "CLOSED", "ENDED", "DEAD", "LINE_ONLINE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class EventStatusPresentation {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EventStatusPresentation[] $VALUES;
        public static final EventStatusPresentation LINE = new EventStatusPresentation("LINE", 0);
        public static final EventStatusPresentation ONLINE = new EventStatusPresentation("ONLINE", 1);
        public static final EventStatusPresentation STOPPED = new EventStatusPresentation("STOPPED", 2);
        public static final EventStatusPresentation CLOSED = new EventStatusPresentation("CLOSED", 3);
        public static final EventStatusPresentation ENDED = new EventStatusPresentation("ENDED", 4);
        public static final EventStatusPresentation DEAD = new EventStatusPresentation("DEAD", 5);
        public static final EventStatusPresentation LINE_ONLINE = new EventStatusPresentation("LINE_ONLINE", 6);

        private static final /* synthetic */ EventStatusPresentation[] $values() {
            return new EventStatusPresentation[]{LINE, ONLINE, STOPPED, CLOSED, ENDED, DEAD, LINE_ONLINE};
        }

        public static EnumEntries<EventStatusPresentation> getEntries() {
            return $ENTRIES;
        }

        public static EventStatusPresentation valueOf(String str) {
            return (EventStatusPresentation) Enum.valueOf(EventStatusPresentation.class, str);
        }

        public static EventStatusPresentation[] values() {
            return (EventStatusPresentation[]) $VALUES.clone();
        }

        private EventStatusPresentation(String str, int i) {
        }

        static {
            EventStatusPresentation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
