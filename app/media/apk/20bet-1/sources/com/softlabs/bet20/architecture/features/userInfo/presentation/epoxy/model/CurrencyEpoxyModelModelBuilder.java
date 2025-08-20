package com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface CurrencyEpoxyModelModelBuilder {
    CurrencyEpoxyModelModelBuilder currencyData(CurrencyData currencyData);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7104id(long p0);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7105id(long p0, long p1);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7106id(CharSequence p0);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7107id(CharSequence p0, long p1);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7108id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    CurrencyEpoxyModelModelBuilder mo7109id(Number... p0);

    CurrencyEpoxyModelModelBuilder onBind(OnModelBoundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener);

    CurrencyEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener);

    CurrencyEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener);

    CurrencyEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    CurrencyEpoxyModelModelBuilder mo7110spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
