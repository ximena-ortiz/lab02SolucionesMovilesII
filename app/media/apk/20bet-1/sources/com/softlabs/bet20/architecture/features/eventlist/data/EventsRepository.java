package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
/* compiled from: EventsRepository.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J[\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r26\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&JI\u0010\u0018\u001a\u00020\b26\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventsRepository;", "", "updateEventFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState;", "getUpdateEventFlow", "()Lkotlinx/coroutines/flow/Flow;", "close", "", "getEvents", "requestData", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;", "withSocket", "", "outcomeClick", "Lkotlin/Function2;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;", "Lkotlin/ParameterName;", "name", "outcome", "isSelected", "(Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastEventData", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;", "processEventListWithCache", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EventsRepository {
    void close();

    Object getEvents(EventListRequestData eventListRequestData, boolean z, Function2<? super EventListDomainData.Outcome, ? super Boolean, Unit> function2, Continuation<? super Unit> continuation);

    EventData getLastEventData();

    Flow<EventState> getUpdateEventFlow();

    Object processEventListWithCache(Function2<? super EventListDomainData.Outcome, ? super Boolean, Unit> function2, Continuation<? super Unit> continuation);

    /* compiled from: EventsRepository.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getEvents$default(EventsRepository eventsRepository, EventListRequestData eventListRequestData, boolean z, Function2 function2, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                return eventsRepository.getEvents(eventListRequestData, z, function2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEvents");
        }
    }
}
