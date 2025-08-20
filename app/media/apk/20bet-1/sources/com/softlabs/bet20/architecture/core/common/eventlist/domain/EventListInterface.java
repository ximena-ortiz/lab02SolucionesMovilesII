package com.softlabs.bet20.architecture.core.common.eventlist.domain;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.MutableStateFlow;
/* compiled from: EventListInterface.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001Jw\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListInterface;", "", "eventListStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState;", "getEventListStateFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "navigateToLoginFlow", "", "getNavigateToLoginFlow", "getEventList", "isTop", "", GlobalKt.ARG_DISPLAY_MODE, "Lcom/softlabs/network/model/response/events/EventStatus;", GlobalKt.ARG_SPORT_ID, "", "searchString", "", "leagueIds", "", "isReloadInit", "isWithSorting", "strDateFrom", "strDateTo", "(Ljava/lang/Boolean;Lcom/softlabs/network/model/response/events/EventStatus;Ljava/lang/Long;Ljava/lang/String;[JZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EventListInterface {
    Object getEventList(Boolean bool, EventStatus eventStatus, Long l, String str, long[] jArr, boolean z, boolean z2, String str2, String str3, Continuation<? super Unit> continuation);

    MutableStateFlow<EventState> getEventListStateFlow();

    MutableStateFlow<Unit> getNavigateToLoginFlow();

    /* compiled from: EventListInterface.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getEventList$default(EventListInterface eventListInterface, Boolean bool, EventStatus eventStatus, Long l, String str, long[] jArr, boolean z, boolean z2, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return eventListInterface.getEventList((i & 1) != 0 ? false : bool, eventStatus, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : jArr, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? null : str3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEventList");
        }
    }
}
