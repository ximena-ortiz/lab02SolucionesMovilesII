package com.softlabs.bet20.architecture.core.view.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItem;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface UniversalMarginViewItemModelBuilder {
    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6640id(long p0);

    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6641id(long p0, long p1);

    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6642id(CharSequence p0);

    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6643id(CharSequence p0, long p1);

    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6644id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    UniversalMarginViewItemModelBuilder mo6645id(Number... p0);

    UniversalMarginViewItemModelBuilder onBind(OnModelBoundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener);

    UniversalMarginViewItemModelBuilder onUnbind(OnModelUnboundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener);

    UniversalMarginViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener);

    UniversalMarginViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener);

    UniversalMarginViewItemModelBuilder paddingWithDp(Integer paddingWithDp);

    UniversalMarginViewItemModelBuilder size(UniversalMarginViewItem.ViewSize size);

    /* renamed from: spanSizeOverride */
    UniversalMarginViewItemModelBuilder mo6646spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
