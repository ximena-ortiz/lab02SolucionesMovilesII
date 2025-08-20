package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PromotionEpoxyModelModelBuilder {
    PromotionEpoxyModelModelBuilder clickCopyBtn(DepositItem clickCopyBtn);

    PromotionEpoxyModelModelBuilder clickPromotion(PromotionItem clickPromotion);

    PromotionEpoxyModelModelBuilder description(String description);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7036id(long p0);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7037id(long p0, long p1);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7038id(CharSequence p0);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7039id(CharSequence p0, long p1);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7040id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PromotionEpoxyModelModelBuilder mo7041id(Number... p0);

    PromotionEpoxyModelModelBuilder image(PromotionsImageData image);

    PromotionEpoxyModelModelBuilder onBind(OnModelBoundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener);

    PromotionEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener);

    PromotionEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener);

    PromotionEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener);

    PromotionEpoxyModelModelBuilder promocode(int stringRes);

    PromotionEpoxyModelModelBuilder promocode(int stringRes, Object... formatArgs);

    PromotionEpoxyModelModelBuilder promocode(CharSequence promocode);

    PromotionEpoxyModelModelBuilder promocodeQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: spanSizeOverride */
    PromotionEpoxyModelModelBuilder mo7042spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    PromotionEpoxyModelModelBuilder title(int stringRes);

    PromotionEpoxyModelModelBuilder title(int stringRes, Object... formatArgs);

    PromotionEpoxyModelModelBuilder title(CharSequence title);

    PromotionEpoxyModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PromotionEpoxyModelModelBuilder type(String type);
}
