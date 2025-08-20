package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface LeagueViewItemModelBuilder {
    /* renamed from: id */
    LeagueViewItemModelBuilder mo6748id(long p0);

    /* renamed from: id */
    LeagueViewItemModelBuilder mo6749id(long p0, long p1);

    /* renamed from: id */
    LeagueViewItemModelBuilder mo6750id(CharSequence p0);

    /* renamed from: id */
    LeagueViewItemModelBuilder mo6751id(CharSequence p0, long p1);

    /* renamed from: id */
    LeagueViewItemModelBuilder mo6752id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LeagueViewItemModelBuilder mo6753id(Number... p0);

    LeagueViewItemModelBuilder onBind(OnModelBoundListener<LeagueViewItemModel_, LeagueViewItem> listener);

    LeagueViewItemModelBuilder onUnbind(OnModelUnboundListener<LeagueViewItemModel_, LeagueViewItem> listener);

    LeagueViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LeagueViewItemModel_, LeagueViewItem> listener);

    LeagueViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LeagueViewItemModel_, LeagueViewItem> listener);

    /* renamed from: spanSizeOverride */
    LeagueViewItemModelBuilder mo6754spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    LeagueViewItemModelBuilder staticData(EventListPresentationData.LeagueStaticData staticData);
}
