package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface TabLayoutViewItemModelBuilder {
    TabLayoutViewItemModelBuilder clickAction(Function1<? super Integer, Unit> clickAction);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6927id(long p0);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6928id(long p0, long p1);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6929id(CharSequence p0);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6930id(CharSequence p0, long p1);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6931id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    TabLayoutViewItemModelBuilder mo6932id(Number... p0);

    TabLayoutViewItemModelBuilder onBind(OnModelBoundListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener);

    TabLayoutViewItemModelBuilder onUnbind(OnModelUnboundListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener);

    TabLayoutViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener);

    TabLayoutViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener);

    TabLayoutViewItemModelBuilder selectedTab(int selectedTab);

    /* renamed from: spanSizeOverride */
    TabLayoutViewItemModelBuilder mo6933spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
