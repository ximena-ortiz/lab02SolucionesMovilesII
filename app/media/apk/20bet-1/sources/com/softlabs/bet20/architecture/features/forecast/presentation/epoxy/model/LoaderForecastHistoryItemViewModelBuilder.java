package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface LoaderForecastHistoryItemViewModelBuilder {
    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6804id(long p0);

    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6805id(long p0, long p1);

    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6806id(CharSequence p0);

    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6807id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6808id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderForecastHistoryItemViewModelBuilder mo6809id(Number... p0);

    LoaderForecastHistoryItemViewModelBuilder onBind(OnModelBoundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener);

    LoaderForecastHistoryItemViewModelBuilder onUnbind(OnModelUnboundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener);

    LoaderForecastHistoryItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener);

    LoaderForecastHistoryItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener);

    /* renamed from: spanSizeOverride */
    LoaderForecastHistoryItemViewModelBuilder mo6810spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
