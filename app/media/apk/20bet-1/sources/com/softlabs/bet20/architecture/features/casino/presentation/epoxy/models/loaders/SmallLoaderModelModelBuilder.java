package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface SmallLoaderModelModelBuilder {
    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6722id(long p0);

    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6723id(long p0, long p1);

    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6724id(CharSequence p0);

    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6725id(CharSequence p0, long p1);

    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6726id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    SmallLoaderModelModelBuilder mo6727id(Number... p0);

    SmallLoaderModelModelBuilder onBind(OnModelBoundListener<SmallLoaderModelModel_, SmallLoaderModel> listener);

    SmallLoaderModelModelBuilder onUnbind(OnModelUnboundListener<SmallLoaderModelModel_, SmallLoaderModel> listener);

    SmallLoaderModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SmallLoaderModelModel_, SmallLoaderModel> listener);

    SmallLoaderModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SmallLoaderModelModel_, SmallLoaderModel> listener);

    /* renamed from: spanSizeOverride */
    SmallLoaderModelModelBuilder mo6728spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
