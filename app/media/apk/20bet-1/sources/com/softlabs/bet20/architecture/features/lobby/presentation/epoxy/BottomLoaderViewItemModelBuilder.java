package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface BottomLoaderViewItemModelBuilder {
    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6869id(long p0);

    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6870id(long p0, long p1);

    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6871id(CharSequence p0);

    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6872id(CharSequence p0, long p1);

    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6873id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    BottomLoaderViewItemModelBuilder mo6874id(Number... p0);

    BottomLoaderViewItemModelBuilder onBind(OnModelBoundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener);

    BottomLoaderViewItemModelBuilder onUnbind(OnModelUnboundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener);

    BottomLoaderViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener);

    BottomLoaderViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener);

    /* renamed from: spanSizeOverride */
    BottomLoaderViewItemModelBuilder mo6875spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
