package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface LoaderForecastActiveItemViewModelBuilder {
    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6797id(long p0);

    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6798id(long p0, long p1);

    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6799id(CharSequence p0);

    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6800id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6801id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderForecastActiveItemViewModelBuilder mo6802id(Number... p0);

    LoaderForecastActiveItemViewModelBuilder onBind(OnModelBoundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener);

    LoaderForecastActiveItemViewModelBuilder onUnbind(OnModelUnboundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener);

    LoaderForecastActiveItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener);

    LoaderForecastActiveItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener);

    /* renamed from: spanSizeOverride */
    LoaderForecastActiveItemViewModelBuilder mo6803spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
