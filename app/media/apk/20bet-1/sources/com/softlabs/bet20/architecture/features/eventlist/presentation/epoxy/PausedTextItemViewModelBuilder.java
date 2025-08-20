package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface PausedTextItemViewModelBuilder {
    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6776id(long p0);

    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6777id(long p0, long p1);

    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6778id(CharSequence p0);

    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6779id(CharSequence p0, long p1);

    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6780id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PausedTextItemViewModelBuilder mo6781id(Number... p0);

    PausedTextItemViewModelBuilder onBind(OnModelBoundListener<PausedTextItemViewModel_, PausedTextItemView> listener);

    PausedTextItemViewModelBuilder onUnbind(OnModelUnboundListener<PausedTextItemViewModel_, PausedTextItemView> listener);

    PausedTextItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PausedTextItemViewModel_, PausedTextItemView> listener);

    PausedTextItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PausedTextItemViewModel_, PausedTextItemView> listener);

    /* renamed from: spanSizeOverride */
    PausedTextItemViewModelBuilder mo6782spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
