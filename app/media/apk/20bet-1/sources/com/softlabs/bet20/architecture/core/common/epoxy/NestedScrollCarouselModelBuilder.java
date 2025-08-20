package com.softlabs.bet20.architecture.core.common.epoxy;

import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import java.util.List;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface NestedScrollCarouselModelBuilder {
    NestedScrollCarouselModelBuilder hasFixedSize(boolean hasFixedSize);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6609id(long p0);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6610id(long p0, long p1);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6611id(CharSequence p0);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6612id(CharSequence p0, long p1);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6613id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    NestedScrollCarouselModelBuilder mo6614id(Number... p0);

    NestedScrollCarouselModelBuilder initialPrefetchItemCount(int initialPrefetchItemCount);

    NestedScrollCarouselModelBuilder models(List<? extends EpoxyModel<?>> models);

    NestedScrollCarouselModelBuilder numViewsToShowOnScreen(float numViewsToShowOnScreen);

    NestedScrollCarouselModelBuilder onBind(OnModelBoundListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener);

    NestedScrollCarouselModelBuilder onUnbind(OnModelUnboundListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener);

    NestedScrollCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener);

    NestedScrollCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener);

    NestedScrollCarouselModelBuilder padding(Carousel.Padding padding);

    NestedScrollCarouselModelBuilder paddingDp(int paddingDp);

    NestedScrollCarouselModelBuilder paddingRes(int paddingRes);

    /* renamed from: spanSizeOverride */
    NestedScrollCarouselModelBuilder mo6615spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
