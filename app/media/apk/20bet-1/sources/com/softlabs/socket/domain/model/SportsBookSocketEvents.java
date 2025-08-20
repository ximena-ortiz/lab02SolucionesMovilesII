package com.softlabs.socket.domain.model;

import com.softlabs.socket.domain.model.payload.BasePayload;
import com.softlabs.socket.domain.model.payload.EventChangedPayload;
import com.softlabs.socket.domain.model.payload.EventStatusData;
import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
/* compiled from: SportsBookSocketEvents.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003Jc\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006%"}, d2 = {"Lcom/softlabs/socket/domain/model/SportsBookSocketEvents;", "", "channelName", "", "oddsChangeFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "sportStatusChangedFlow", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "eventStatusDataFlow", "Lcom/softlabs/socket/domain/model/payload/EventStatusData;", "eventChangedFlow", "Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "updateBetFlow", "Lcom/softlabs/socket/domain/model/payload/BasePayload;", "(Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)V", "getChannelName", "()Ljava/lang/String;", "getEventChangedFlow", "()Lkotlinx/coroutines/flow/Flow;", "getEventStatusDataFlow", "getOddsChangeFlow", "getSportStatusChangedFlow", "getUpdateBetFlow", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportsBookSocketEvents {
    private final String channelName;
    private final Flow<EventChangedPayload> eventChangedFlow;
    private final Flow<EventStatusData> eventStatusDataFlow;
    private final Flow<OddsChangePayload> oddsChangeFlow;
    private final Flow<SportStatusChangedPayload> sportStatusChangedFlow;
    private final Flow<BasePayload> updateBetFlow;

    public static /* synthetic */ SportsBookSocketEvents copy$default(SportsBookSocketEvents sportsBookSocketEvents, String str, Flow flow, Flow flow2, Flow flow3, Flow flow4, Flow flow5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sportsBookSocketEvents.channelName;
        }
        Flow<OddsChangePayload> flow6 = flow;
        if ((i & 2) != 0) {
            flow6 = sportsBookSocketEvents.oddsChangeFlow;
        }
        Flow flow7 = flow6;
        Flow<SportStatusChangedPayload> flow8 = flow2;
        if ((i & 4) != 0) {
            flow8 = sportsBookSocketEvents.sportStatusChangedFlow;
        }
        Flow flow9 = flow8;
        Flow<EventStatusData> flow10 = flow3;
        if ((i & 8) != 0) {
            flow10 = sportsBookSocketEvents.eventStatusDataFlow;
        }
        Flow flow11 = flow10;
        Flow<EventChangedPayload> flow12 = flow4;
        if ((i & 16) != 0) {
            flow12 = sportsBookSocketEvents.eventChangedFlow;
        }
        Flow flow13 = flow12;
        Flow<BasePayload> flow14 = flow5;
        if ((i & 32) != 0) {
            flow14 = sportsBookSocketEvents.updateBetFlow;
        }
        return sportsBookSocketEvents.copy(str, flow7, flow9, flow11, flow13, flow14);
    }

    public final String component1() {
        return this.channelName;
    }

    public final Flow<OddsChangePayload> component2() {
        return this.oddsChangeFlow;
    }

    public final Flow<SportStatusChangedPayload> component3() {
        return this.sportStatusChangedFlow;
    }

    public final Flow<EventStatusData> component4() {
        return this.eventStatusDataFlow;
    }

    public final Flow<EventChangedPayload> component5() {
        return this.eventChangedFlow;
    }

    public final Flow<BasePayload> component6() {
        return this.updateBetFlow;
    }

    public final SportsBookSocketEvents copy(String channelName, Flow<OddsChangePayload> oddsChangeFlow, Flow<SportStatusChangedPayload> sportStatusChangedFlow, Flow<EventStatusData> eventStatusDataFlow, Flow<EventChangedPayload> eventChangedFlow, Flow<BasePayload> updateBetFlow) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(oddsChangeFlow, "oddsChangeFlow");
        Intrinsics.checkNotNullParameter(sportStatusChangedFlow, "sportStatusChangedFlow");
        Intrinsics.checkNotNullParameter(eventStatusDataFlow, "eventStatusDataFlow");
        Intrinsics.checkNotNullParameter(eventChangedFlow, "eventChangedFlow");
        Intrinsics.checkNotNullParameter(updateBetFlow, "updateBetFlow");
        return new SportsBookSocketEvents(channelName, oddsChangeFlow, sportStatusChangedFlow, eventStatusDataFlow, eventChangedFlow, updateBetFlow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportsBookSocketEvents) {
            SportsBookSocketEvents sportsBookSocketEvents = (SportsBookSocketEvents) obj;
            return Intrinsics.areEqual(this.channelName, sportsBookSocketEvents.channelName) && Intrinsics.areEqual(this.oddsChangeFlow, sportsBookSocketEvents.oddsChangeFlow) && Intrinsics.areEqual(this.sportStatusChangedFlow, sportsBookSocketEvents.sportStatusChangedFlow) && Intrinsics.areEqual(this.eventStatusDataFlow, sportsBookSocketEvents.eventStatusDataFlow) && Intrinsics.areEqual(this.eventChangedFlow, sportsBookSocketEvents.eventChangedFlow) && Intrinsics.areEqual(this.updateBetFlow, sportsBookSocketEvents.updateBetFlow);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.channelName.hashCode() * 31) + this.oddsChangeFlow.hashCode()) * 31) + this.sportStatusChangedFlow.hashCode()) * 31) + this.eventStatusDataFlow.hashCode()) * 31) + this.eventChangedFlow.hashCode()) * 31) + this.updateBetFlow.hashCode();
    }

    public String toString() {
        String str = this.channelName;
        Flow<OddsChangePayload> flow = this.oddsChangeFlow;
        Flow<SportStatusChangedPayload> flow2 = this.sportStatusChangedFlow;
        Flow<EventStatusData> flow3 = this.eventStatusDataFlow;
        Flow<EventChangedPayload> flow4 = this.eventChangedFlow;
        Flow<BasePayload> flow5 = this.updateBetFlow;
        return "SportsBookSocketEvents(channelName=" + str + ", oddsChangeFlow=" + flow + ", sportStatusChangedFlow=" + flow2 + ", eventStatusDataFlow=" + flow3 + ", eventChangedFlow=" + flow4 + ", updateBetFlow=" + flow5 + ")";
    }

    public SportsBookSocketEvents(String channelName, Flow<OddsChangePayload> oddsChangeFlow, Flow<SportStatusChangedPayload> sportStatusChangedFlow, Flow<EventStatusData> eventStatusDataFlow, Flow<EventChangedPayload> eventChangedFlow, Flow<BasePayload> updateBetFlow) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(oddsChangeFlow, "oddsChangeFlow");
        Intrinsics.checkNotNullParameter(sportStatusChangedFlow, "sportStatusChangedFlow");
        Intrinsics.checkNotNullParameter(eventStatusDataFlow, "eventStatusDataFlow");
        Intrinsics.checkNotNullParameter(eventChangedFlow, "eventChangedFlow");
        Intrinsics.checkNotNullParameter(updateBetFlow, "updateBetFlow");
        this.channelName = channelName;
        this.oddsChangeFlow = oddsChangeFlow;
        this.sportStatusChangedFlow = sportStatusChangedFlow;
        this.eventStatusDataFlow = eventStatusDataFlow;
        this.eventChangedFlow = eventChangedFlow;
        this.updateBetFlow = updateBetFlow;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final Flow<OddsChangePayload> getOddsChangeFlow() {
        return this.oddsChangeFlow;
    }

    public final Flow<SportStatusChangedPayload> getSportStatusChangedFlow() {
        return this.sportStatusChangedFlow;
    }

    public final Flow<EventStatusData> getEventStatusDataFlow() {
        return this.eventStatusDataFlow;
    }

    public final Flow<EventChangedPayload> getEventChangedFlow() {
        return this.eventChangedFlow;
    }

    public final Flow<BasePayload> getUpdateBetFlow() {
        return this.updateBetFlow;
    }
}
