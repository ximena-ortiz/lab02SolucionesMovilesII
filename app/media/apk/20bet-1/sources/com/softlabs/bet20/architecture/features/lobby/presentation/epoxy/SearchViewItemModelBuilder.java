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
public interface SearchViewItemModelBuilder {
    SearchViewItemModelBuilder clickAction(Function0<Unit> clickAction);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6899id(long p0);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6900id(long p0, long p1);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6901id(CharSequence p0);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6902id(CharSequence p0, long p1);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6903id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    SearchViewItemModelBuilder mo6904id(Number... p0);

    SearchViewItemModelBuilder onBind(OnModelBoundListener<SearchViewItemModel_, SearchViewItem> listener);

    SearchViewItemModelBuilder onUnbind(OnModelUnboundListener<SearchViewItemModel_, SearchViewItem> listener);

    SearchViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SearchViewItemModel_, SearchViewItem> listener);

    SearchViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SearchViewItemModel_, SearchViewItem> listener);

    /* renamed from: spanSizeOverride */
    SearchViewItemModelBuilder mo6905spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
