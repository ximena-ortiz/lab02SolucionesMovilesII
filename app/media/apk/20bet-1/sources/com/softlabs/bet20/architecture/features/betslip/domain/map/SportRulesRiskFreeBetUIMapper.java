package com.softlabs.bet20.architecture.features.betslip.domain.map;

import com.softlabs.bet20.architecture.features.eventlist.data.EventData;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventCompetitor;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations;
import com.softlabs.bet20.architecture.features.risk_free_bet.model.RiskFreeBetEventRequirement;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.core.mapper.Mapper;
import com.softlabs.network.model.response.preMatch.League;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportRulesRiskFreeBetUIMapper.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/domain/map/SportRulesRiskFreeBetUIMapper;", "Lcom/softlabs/core/mapper/Mapper;", "Lcom/softlabs/bet20/architecture/features/betslip/domain/map/SportRulesRiskFreeBetUIMapper$SportInputData;", "", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetEventRequirement;", "()V", "map", "from", "SportInputData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SportRulesRiskFreeBetUIMapper implements Mapper<SportInputData, List<? extends RiskFreeBetEventRequirement>> {
    public static final int $stable = 0;

    /* compiled from: SportRulesRiskFreeBetUIMapper.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/domain/map/SportRulesRiskFreeBetUIMapper$SportInputData;", "", "relations", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "events", "", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData$Event;", "(Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "getRelations", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class SportInputData {
        public static final int $stable = 8;
        private final List<EventData.Event> events;
        private final FullEventRelations relations;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SportInputData copy$default(SportInputData sportInputData, FullEventRelations fullEventRelations, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                fullEventRelations = sportInputData.relations;
            }
            if ((i & 2) != 0) {
                list = sportInputData.events;
            }
            return sportInputData.copy(fullEventRelations, list);
        }

        public final FullEventRelations component1() {
            return this.relations;
        }

        public final List<EventData.Event> component2() {
            return this.events;
        }

        public final SportInputData copy(FullEventRelations relations, List<EventData.Event> events) {
            Intrinsics.checkNotNullParameter(relations, "relations");
            Intrinsics.checkNotNullParameter(events, "events");
            return new SportInputData(relations, events);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SportInputData) {
                SportInputData sportInputData = (SportInputData) obj;
                return Intrinsics.areEqual(this.relations, sportInputData.relations) && Intrinsics.areEqual(this.events, sportInputData.events);
            }
            return false;
        }

        public int hashCode() {
            return (this.relations.hashCode() * 31) + this.events.hashCode();
        }

        public String toString() {
            FullEventRelations fullEventRelations = this.relations;
            List<EventData.Event> list = this.events;
            return "SportInputData(relations=" + fullEventRelations + ", events=" + list + ")";
        }

        public SportInputData(FullEventRelations relations, List<EventData.Event> events) {
            Intrinsics.checkNotNullParameter(relations, "relations");
            Intrinsics.checkNotNullParameter(events, "events");
            this.relations = relations;
            this.events = events;
        }

        public final FullEventRelations getRelations() {
            return this.relations;
        }

        public final List<EventData.Event> getEvents() {
            return this.events;
        }
    }

    @Override // com.softlabs.core.mapper.Mapper
    public List<RiskFreeBetEventRequirement> map(SportInputData from) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(from, "from");
        List<EventData.Event> events = from.getEvents();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(events, 10));
        for (EventData.Event event : events) {
            Iterator<T> it = from.getRelations().getCompetitors().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (event.getCompetitor1Id() == ((FullEventCompetitor) obj).getId()) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    break;
                }
            }
            FullEventCompetitor fullEventCompetitor = (FullEventCompetitor) obj;
            String str = (fullEventCompetitor == null || (str = fullEventCompetitor.getName()) == null) ? "" : "";
            Iterator<T> it2 = from.getRelations().getCompetitors().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (event.getCompetitor2Id() == ((FullEventCompetitor) obj2).getId()) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            FullEventCompetitor fullEventCompetitor2 = (FullEventCompetitor) obj2;
            String str2 = (fullEventCompetitor2 == null || (str2 = fullEventCompetitor2.getName()) == null) ? "" : "";
            Iterator<T> it3 = from.getRelations().getLeagues().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it3.next();
                if (event.getLeagueId() == ((League) obj3).getId()) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            League league = (League) obj3;
            long id = event.getId();
            String str3 = str + " / " + str2;
            String name = league != null ? league.getName() : null;
            arrayList.add(new RiskFreeBetEventRequirement(id, str3, name == null ? "" : name, NumberKt.orZero(Long.valueOf(event.getSportId()))));
        }
        return arrayList;
    }
}
