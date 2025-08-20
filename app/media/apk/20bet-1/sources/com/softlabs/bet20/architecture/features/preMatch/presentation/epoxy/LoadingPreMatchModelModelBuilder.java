package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LoadingPreMatchModelModelBuilder {
    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6964id(long p0);

    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6965id(long p0, long p1);

    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6966id(CharSequence p0);

    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6967id(CharSequence p0, long p1);

    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6968id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoadingPreMatchModelModelBuilder mo6969id(Number... p0);

    LoadingPreMatchModelModelBuilder onBind(OnModelBoundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener);

    LoadingPreMatchModelModelBuilder onUnbind(OnModelUnboundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener);

    LoadingPreMatchModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener);

    LoadingPreMatchModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener);

    /* renamed from: spanSizeOverride */
    LoadingPreMatchModelModelBuilder mo6970spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
