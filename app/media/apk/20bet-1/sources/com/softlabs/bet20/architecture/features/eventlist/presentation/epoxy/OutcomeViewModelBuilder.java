package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface OutcomeViewModelBuilder {
    OutcomeViewModelBuilder amount(int amount);

    OutcomeViewModelBuilder header(int stringRes);

    OutcomeViewModelBuilder header(int stringRes, Object... formatArgs);

    OutcomeViewModelBuilder header(CharSequence header);

    OutcomeViewModelBuilder headerQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6762id(long p0);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6763id(long p0, long p1);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6764id(CharSequence p0);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6765id(CharSequence p0, long p1);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6766id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    OutcomeViewModelBuilder mo6767id(Number... p0);

    OutcomeViewModelBuilder isSelected(EventListPresentationData.Outcome.OutcomeStatus isSelected);

    OutcomeViewModelBuilder modeOutcome(OutcomeMode modeOutcome);

    OutcomeViewModelBuilder odd(EventListPresentationData.Outcome.Odds odd);

    OutcomeViewModelBuilder onBind(OnModelBoundListener<OutcomeViewModel_, OutcomeView> listener);

    OutcomeViewModelBuilder onClick(EventListPresentationData.Outcome.OutcomeClick onClick);

    OutcomeViewModelBuilder onTouch(Function1<? super Integer, Unit> onTouch);

    OutcomeViewModelBuilder onUnbind(OnModelUnboundListener<OutcomeViewModel_, OutcomeView> listener);

    OutcomeViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OutcomeViewModel_, OutcomeView> listener);

    OutcomeViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OutcomeViewModel_, OutcomeView> listener);

    /* renamed from: spanSizeOverride */
    OutcomeViewModelBuilder mo6768spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
