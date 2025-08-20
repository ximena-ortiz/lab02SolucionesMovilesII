package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PreMatchFilterLoaderItemEpoxyModelModelBuilder {
    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6971id(long p0);

    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6972id(long p0, long p1);

    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6973id(CharSequence p0);

    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6974id(CharSequence p0, long p1);

    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6975id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6976id(Number... p0);

    PreMatchFilterLoaderItemEpoxyModelModelBuilder onBind(OnModelBoundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener);

    PreMatchFilterLoaderItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener);

    PreMatchFilterLoaderItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener);

    PreMatchFilterLoaderItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    PreMatchFilterLoaderItemEpoxyModelModelBuilder mo6977spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
