package com.softlabs.bet20.architecture.features.forecast.utils;

import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastDataExtensionUtils.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"tryToGetEventList", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastDataExtensionUtilsKt {
    public static final List<EventListPresentationData> tryToGetEventList(EventPresentationState eventPresentationState) {
        Intrinsics.checkNotNullParameter(eventPresentationState, "<this>");
        if (eventPresentationState instanceof EventPresentationState.Success) {
            return ((EventPresentationState.Success) eventPresentationState).getEventList();
        }
        return null;
    }
}
