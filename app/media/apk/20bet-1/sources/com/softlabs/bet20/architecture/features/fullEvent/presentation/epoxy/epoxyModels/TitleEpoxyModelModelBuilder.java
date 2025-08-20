package com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.ShownMarkets;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.Tip;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface TitleEpoxyModelModelBuilder {
    TitleEpoxyModelModelBuilder animateShownMarketButton(ShownMarkets animateShownMarketButton);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6824id(long p0);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6825id(long p0, long p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6826id(CharSequence p0);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6827id(CharSequence p0, long p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6828id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    TitleEpoxyModelModelBuilder mo6829id(Number... p0);

    TitleEpoxyModelModelBuilder marketShownClick(ShownMarkets marketShownClick);

    TitleEpoxyModelModelBuilder onBind(OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    TitleEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    TitleEpoxyModelModelBuilder mo6830spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    TitleEpoxyModelModelBuilder tipText(Tip tipText);

    TitleEpoxyModelModelBuilder title(int stringRes);

    TitleEpoxyModelModelBuilder title(int stringRes, Object... formatArgs);

    TitleEpoxyModelModelBuilder title(CharSequence title);

    TitleEpoxyModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
