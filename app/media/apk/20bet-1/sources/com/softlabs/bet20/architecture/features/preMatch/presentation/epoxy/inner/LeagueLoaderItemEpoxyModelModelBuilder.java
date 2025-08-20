package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LeagueLoaderItemEpoxyModelModelBuilder {
    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7003id(long p0);

    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7004id(long p0, long p1);

    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7005id(CharSequence p0);

    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7006id(CharSequence p0, long p1);

    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7007id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LeagueLoaderItemEpoxyModelModelBuilder mo7008id(Number... p0);

    LeagueLoaderItemEpoxyModelModelBuilder onBind(OnModelBoundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener);

    LeagueLoaderItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener);

    LeagueLoaderItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener);

    LeagueLoaderItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    LeagueLoaderItemEpoxyModelModelBuilder mo7009spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
