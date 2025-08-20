package com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.ShownMarkets;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface TitleEpoxyModelModelBuilder {
    TitleEpoxyModelModelBuilder animateShownMarketButton(ShownMarkets animateShownMarketButton);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6847id(long p0);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6848id(long p0, long p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6849id(CharSequence p0);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6850id(CharSequence p0, long p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6851id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6852id(Number... p0);

    TitleEpoxyModelModelBuilder marketShownClick(ShownMarkets marketShownClick);

    TitleEpoxyModelModelBuilder onBind(OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    TitleEpoxyModelModelBuilder mo6853spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    TitleEpoxyModelModelBuilder title(int stringRes);

    TitleEpoxyModelModelBuilder title(int stringRes, Object... formatArgs);

    TitleEpoxyModelModelBuilder title(CharSequence title);

    TitleEpoxyModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
