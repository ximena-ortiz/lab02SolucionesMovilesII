package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface LoaderItemViewModelBuilder {
    /* renamed from: id */
    LoaderItemViewModelBuilder mo6755id(long p0);

    /* renamed from: id */
    LoaderItemViewModelBuilder mo6756id(long p0, long p1);

    /* renamed from: id */
    LoaderItemViewModelBuilder mo6757id(CharSequence p0);

    /* renamed from: id */
    LoaderItemViewModelBuilder mo6758id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderItemViewModelBuilder mo6759id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderItemViewModelBuilder mo6760id(Number... p0);

    LoaderItemViewModelBuilder onBind(OnModelBoundListener<LoaderItemViewModel_, LoaderItemView> listener);

    LoaderItemViewModelBuilder onUnbind(OnModelUnboundListener<LoaderItemViewModel_, LoaderItemView> listener);

    LoaderItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderItemViewModel_, LoaderItemView> listener);

    LoaderItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderItemViewModel_, LoaderItemView> listener);

    /* renamed from: spanSizeOverride */
    LoaderItemViewModelBuilder mo6761spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
