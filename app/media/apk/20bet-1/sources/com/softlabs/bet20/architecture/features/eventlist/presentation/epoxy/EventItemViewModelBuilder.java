package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.network.model.response.events.MatchStatisticData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface EventItemViewModelBuilder {
    EventItemViewModelBuilder clickAction(Function0<Unit> clickAction);

    EventItemViewModelBuilder eventStatus(EventListPresentationData.EventStatusPresentation eventStatus);

    /* renamed from: id */
    EventItemViewModelBuilder mo6734id(long p0);

    /* renamed from: id */
    EventItemViewModelBuilder mo6735id(long p0, long p1);

    /* renamed from: id */
    EventItemViewModelBuilder mo6736id(CharSequence p0);

    /* renamed from: id */
    EventItemViewModelBuilder mo6737id(CharSequence p0, long p1);

    /* renamed from: id */
    EventItemViewModelBuilder mo6738id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    EventItemViewModelBuilder mo6739id(Number... p0);

    EventItemViewModelBuilder onBind(OnModelBoundListener<EventItemViewModel_, EventItemView> listener);

    EventItemViewModelBuilder onUnbind(OnModelUnboundListener<EventItemViewModel_, EventItemView> listener);

    EventItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<EventItemViewModel_, EventItemView> listener);

    EventItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EventItemViewModel_, EventItemView> listener);

    EventItemViewModelBuilder redCard(MatchStatisticData redCard);

    EventItemViewModelBuilder scoreField(EventListPresentationData.ScoreFields scoreField);

    /* renamed from: spanSizeOverride */
    EventItemViewModelBuilder mo6740spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    EventItemViewModelBuilder staticData(EventListPresentationData.StaticData staticData);

    EventItemViewModelBuilder timeText(int stringRes);

    EventItemViewModelBuilder timeText(int stringRes, Object... formatArgs);

    EventItemViewModelBuilder timeText(CharSequence timeText);

    EventItemViewModelBuilder timeTextQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
