package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface BalanceBannerViewItemModelBuilder {
    BalanceBannerViewItemModelBuilder clickDepositAction(Function0<Unit> clickDepositAction);

    BalanceBannerViewItemModelBuilder clickRootAction(Function0<Unit> clickRootAction);

    BalanceBannerViewItemModelBuilder data(String data);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6862id(long p0);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6863id(long p0, long p1);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6864id(CharSequence p0);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6865id(CharSequence p0, long p1);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6866id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    BalanceBannerViewItemModelBuilder mo6867id(Number... p0);

    BalanceBannerViewItemModelBuilder onBind(OnModelBoundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener);

    BalanceBannerViewItemModelBuilder onUnbind(OnModelUnboundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener);

    BalanceBannerViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener);

    BalanceBannerViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener);

    /* renamed from: spanSizeOverride */
    BalanceBannerViewItemModelBuilder mo6868spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
