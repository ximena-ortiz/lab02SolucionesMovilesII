package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LiveViewItemModelBuilder {
    /* renamed from: id */
    LiveViewItemModelBuilder mo6876id(long p0);

    /* renamed from: id */
    LiveViewItemModelBuilder mo6877id(long p0, long p1);

    /* renamed from: id */
    LiveViewItemModelBuilder mo6878id(CharSequence p0);

    /* renamed from: id */
    LiveViewItemModelBuilder mo6879id(CharSequence p0, long p1);

    /* renamed from: id */
    LiveViewItemModelBuilder mo6880id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LiveViewItemModelBuilder mo6881id(Number... p0);

    LiveViewItemModelBuilder liveClickAction(Function0<Unit> liveClickAction);

    LiveViewItemModelBuilder liveData(NumberOfSports liveData);

    LiveViewItemModelBuilder onBind(OnModelBoundListener<LiveViewItemModel_, LiveViewItem> listener);

    LiveViewItemModelBuilder onUnbind(OnModelUnboundListener<LiveViewItemModel_, LiveViewItem> listener);

    LiveViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LiveViewItemModel_, LiveViewItem> listener);

    LiveViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LiveViewItemModel_, LiveViewItem> listener);

    /* renamed from: spanSizeOverride */
    LiveViewItemModelBuilder mo6882spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
