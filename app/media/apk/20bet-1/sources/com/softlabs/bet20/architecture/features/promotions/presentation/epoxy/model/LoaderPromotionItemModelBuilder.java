package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LoaderPromotionItemModelBuilder {
    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7029id(long p0);

    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7030id(long p0, long p1);

    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7031id(CharSequence p0);

    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7032id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7033id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderPromotionItemModelBuilder mo7034id(Number... p0);

    LoaderPromotionItemModelBuilder onBind(OnModelBoundListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener);

    LoaderPromotionItemModelBuilder onUnbind(OnModelUnboundListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener);

    LoaderPromotionItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener);

    LoaderPromotionItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener);

    /* renamed from: spanSizeOverride */
    LoaderPromotionItemModelBuilder mo7035spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
