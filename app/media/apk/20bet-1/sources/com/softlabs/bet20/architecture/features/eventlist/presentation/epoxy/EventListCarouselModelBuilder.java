package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import java.util.List;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface EventListCarouselModelBuilder {
    EventListCarouselModelBuilder amount(int amount);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6741id(long p0);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6742id(long p0, long p1);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6743id(CharSequence p0);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6744id(CharSequence p0, long p1);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6745id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    EventListCarouselModelBuilder mo6746id(Number... p0);

    EventListCarouselModelBuilder market1Name(CharSequence market1Name);

    EventListCarouselModelBuilder market2Name(CharSequence market2Name);

    EventListCarouselModelBuilder market3Name(CharSequence market3Name);

    EventListCarouselModelBuilder market4Name(CharSequence market4Name);

    EventListCarouselModelBuilder models(List<? extends EpoxyModel<?>> models);

    EventListCarouselModelBuilder onBind(OnModelBoundListener<EventListCarouselModel_, EventListCarousel> listener);

    EventListCarouselModelBuilder onUnbind(OnModelUnboundListener<EventListCarouselModel_, EventListCarousel> listener);

    EventListCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<EventListCarouselModel_, EventListCarousel> listener);

    EventListCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EventListCarouselModel_, EventListCarousel> listener);

    /* renamed from: spanSizeOverride */
    EventListCarouselModelBuilder mo6747spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
