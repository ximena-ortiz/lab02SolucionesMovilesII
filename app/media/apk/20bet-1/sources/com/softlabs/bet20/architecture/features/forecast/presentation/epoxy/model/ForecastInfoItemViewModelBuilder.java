package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface ForecastInfoItemViewModelBuilder {
    ForecastInfoItemViewModelBuilder forecastInfo(ForecastPresentationModel forecastInfo);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6790id(long p0);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6791id(long p0, long p1);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6792id(CharSequence p0);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6793id(CharSequence p0, long p1);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6794id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    ForecastInfoItemViewModelBuilder mo6795id(Number... p0);

    ForecastInfoItemViewModelBuilder onBind(OnModelBoundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener);

    ForecastInfoItemViewModelBuilder onUnbind(OnModelUnboundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener);

    ForecastInfoItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener);

    ForecastInfoItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener);

    /* renamed from: spanSizeOverride */
    ForecastInfoItemViewModelBuilder mo6796spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
