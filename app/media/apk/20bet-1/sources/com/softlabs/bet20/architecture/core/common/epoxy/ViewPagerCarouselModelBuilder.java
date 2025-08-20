package com.softlabs.bet20.architecture.core.common.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface ViewPagerCarouselModelBuilder {
    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6616id(long p0);

    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6617id(long p0, long p1);

    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6618id(CharSequence p0);

    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6619id(CharSequence p0, long p1);

    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6620id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    ViewPagerCarouselModelBuilder mo6621id(Number... p0);

    ViewPagerCarouselModelBuilder models(List<? extends EpoxyModel<?>> models);

    ViewPagerCarouselModelBuilder onBind(OnModelBoundListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener);

    ViewPagerCarouselModelBuilder onClick(Function1<? super Integer, Unit> onClick);

    ViewPagerCarouselModelBuilder onUnbind(OnModelUnboundListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener);

    ViewPagerCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener);

    ViewPagerCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener);

    ViewPagerCarouselModelBuilder positionCarousel(int positionCarousel);

    /* renamed from: spanSizeOverride */
    ViewPagerCarouselModelBuilder mo6622spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
