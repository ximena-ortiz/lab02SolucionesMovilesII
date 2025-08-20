package com.softlabs.bet20.architecture.features.fullEvent.domain;

import androidx.core.app.NotificationCompat;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventEvent;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventMarket;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventPlayer;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventResult;
import com.softlabs.network.model.response.AttributesPayload;
import com.softlabs.network.model.response.events.MatchStatisticData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDomainModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0004HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u009f\u0001\u00108\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006?"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventDomainModel;", "", "groups", "", "", NotificationCompat.CATEGORY_EVENT, "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;", "attributes", "Lcom/softlabs/network/model/response/AttributesPayload;", "status", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventResult;", "players", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventPlayer;", "markets", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventMarket;", "marketsWithTip", "relations", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "generalFields", "Lcom/softlabs/bet20/architecture/features/fullEvent/domain/GeneralFieldsForEvent;", "broadcastLink", "redCards", "Lcom/softlabs/network/model/response/events/MatchStatisticData;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;Lcom/softlabs/network/model/response/AttributesPayload;Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventResult;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;Lcom/softlabs/bet20/architecture/features/fullEvent/domain/GeneralFieldsForEvent;Ljava/lang/String;Lcom/softlabs/network/model/response/events/MatchStatisticData;)V", "getAttributes", "()Lcom/softlabs/network/model/response/AttributesPayload;", "getBroadcastLink", "()Ljava/lang/String;", "getEvent", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;", "getGeneralFields", "()Lcom/softlabs/bet20/architecture/features/fullEvent/domain/GeneralFieldsForEvent;", "getGroups", "()Ljava/util/List;", "setGroups", "(Ljava/util/List;)V", "getMarkets", "getMarketsWithTip", "getPlayers", "getRedCards", "()Lcom/softlabs/network/model/response/events/MatchStatisticData;", "getRelations", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "getStatus", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventResult;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventDomainModel {
    public static final int $stable = 8;
    private final AttributesPayload attributes;
    private final String broadcastLink;
    private final FullEventEvent event;
    private final GeneralFieldsForEvent generalFields;
    private List<String> groups;
    private final List<FullEventMarket> markets;
    private final List<FullEventMarket> marketsWithTip;
    private final List<FullEventPlayer> players;
    private final MatchStatisticData redCards;
    private final FullEventRelations relations;
    private final FullEventResult status;

    public final List<String> component1() {
        return this.groups;
    }

    public final String component10() {
        return this.broadcastLink;
    }

    public final MatchStatisticData component11() {
        return this.redCards;
    }

    public final FullEventEvent component2() {
        return this.event;
    }

    public final AttributesPayload component3() {
        return this.attributes;
    }

    public final FullEventResult component4() {
        return this.status;
    }

    public final List<FullEventPlayer> component5() {
        return this.players;
    }

    public final List<FullEventMarket> component6() {
        return this.markets;
    }

    public final List<FullEventMarket> component7() {
        return this.marketsWithTip;
    }

    public final FullEventRelations component8() {
        return this.relations;
    }

    public final GeneralFieldsForEvent component9() {
        return this.generalFields;
    }

    public final FullEventDomainModel copy(List<String> groups, FullEventEvent fullEventEvent, AttributesPayload attributesPayload, FullEventResult fullEventResult, List<FullEventPlayer> players, List<FullEventMarket> list, List<FullEventMarket> list2, FullEventRelations fullEventRelations, GeneralFieldsForEvent generalFieldsForEvent, String broadcastLink, MatchStatisticData matchStatisticData) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(broadcastLink, "broadcastLink");
        return new FullEventDomainModel(groups, fullEventEvent, attributesPayload, fullEventResult, players, list, list2, fullEventRelations, generalFieldsForEvent, broadcastLink, matchStatisticData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventDomainModel) {
            FullEventDomainModel fullEventDomainModel = (FullEventDomainModel) obj;
            return Intrinsics.areEqual(this.groups, fullEventDomainModel.groups) && Intrinsics.areEqual(this.event, fullEventDomainModel.event) && Intrinsics.areEqual(this.attributes, fullEventDomainModel.attributes) && Intrinsics.areEqual(this.status, fullEventDomainModel.status) && Intrinsics.areEqual(this.players, fullEventDomainModel.players) && Intrinsics.areEqual(this.markets, fullEventDomainModel.markets) && Intrinsics.areEqual(this.marketsWithTip, fullEventDomainModel.marketsWithTip) && Intrinsics.areEqual(this.relations, fullEventDomainModel.relations) && Intrinsics.areEqual(this.generalFields, fullEventDomainModel.generalFields) && Intrinsics.areEqual(this.broadcastLink, fullEventDomainModel.broadcastLink) && Intrinsics.areEqual(this.redCards, fullEventDomainModel.redCards);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.groups.hashCode() * 31;
        FullEventEvent fullEventEvent = this.event;
        int hashCode2 = (hashCode + (fullEventEvent == null ? 0 : fullEventEvent.hashCode())) * 31;
        AttributesPayload attributesPayload = this.attributes;
        int hashCode3 = (hashCode2 + (attributesPayload == null ? 0 : attributesPayload.hashCode())) * 31;
        FullEventResult fullEventResult = this.status;
        int hashCode4 = (((hashCode3 + (fullEventResult == null ? 0 : fullEventResult.hashCode())) * 31) + this.players.hashCode()) * 31;
        List<FullEventMarket> list = this.markets;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<FullEventMarket> list2 = this.marketsWithTip;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FullEventRelations fullEventRelations = this.relations;
        int hashCode7 = (hashCode6 + (fullEventRelations == null ? 0 : fullEventRelations.hashCode())) * 31;
        GeneralFieldsForEvent generalFieldsForEvent = this.generalFields;
        int hashCode8 = (((hashCode7 + (generalFieldsForEvent == null ? 0 : generalFieldsForEvent.hashCode())) * 31) + this.broadcastLink.hashCode()) * 31;
        MatchStatisticData matchStatisticData = this.redCards;
        return hashCode8 + (matchStatisticData != null ? matchStatisticData.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.groups;
        FullEventEvent fullEventEvent = this.event;
        AttributesPayload attributesPayload = this.attributes;
        FullEventResult fullEventResult = this.status;
        List<FullEventPlayer> list2 = this.players;
        List<FullEventMarket> list3 = this.markets;
        List<FullEventMarket> list4 = this.marketsWithTip;
        FullEventRelations fullEventRelations = this.relations;
        GeneralFieldsForEvent generalFieldsForEvent = this.generalFields;
        String str = this.broadcastLink;
        MatchStatisticData matchStatisticData = this.redCards;
        return "FullEventDomainModel(groups=" + list + ", event=" + fullEventEvent + ", attributes=" + attributesPayload + ", status=" + fullEventResult + ", players=" + list2 + ", markets=" + list3 + ", marketsWithTip=" + list4 + ", relations=" + fullEventRelations + ", generalFields=" + generalFieldsForEvent + ", broadcastLink=" + str + ", redCards=" + matchStatisticData + ")";
    }

    public FullEventDomainModel(List<String> groups, FullEventEvent fullEventEvent, AttributesPayload attributesPayload, FullEventResult fullEventResult, List<FullEventPlayer> players, List<FullEventMarket> list, List<FullEventMarket> list2, FullEventRelations fullEventRelations, GeneralFieldsForEvent generalFieldsForEvent, String broadcastLink, MatchStatisticData matchStatisticData) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(broadcastLink, "broadcastLink");
        this.groups = groups;
        this.event = fullEventEvent;
        this.attributes = attributesPayload;
        this.status = fullEventResult;
        this.players = players;
        this.markets = list;
        this.marketsWithTip = list2;
        this.relations = fullEventRelations;
        this.generalFields = generalFieldsForEvent;
        this.broadcastLink = broadcastLink;
        this.redCards = matchStatisticData;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final void setGroups(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.groups = list;
    }

    public final FullEventEvent getEvent() {
        return this.event;
    }

    public final AttributesPayload getAttributes() {
        return this.attributes;
    }

    public final FullEventResult getStatus() {
        return this.status;
    }

    public final List<FullEventPlayer> getPlayers() {
        return this.players;
    }

    public final List<FullEventMarket> getMarkets() {
        return this.markets;
    }

    public final List<FullEventMarket> getMarketsWithTip() {
        return this.marketsWithTip;
    }

    public final FullEventRelations getRelations() {
        return this.relations;
    }

    public final GeneralFieldsForEvent getGeneralFields() {
        return this.generalFields;
    }

    public final String getBroadcastLink() {
        return this.broadcastLink;
    }

    public final MatchStatisticData getRedCards() {
        return this.redCards;
    }
}
