package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"loaderPromotionItem", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/LoaderPromotionItemModelBuilder;", "Lkotlin/ExtensionFunctionType;", "promotionEpoxyModel", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/PromotionEpoxyModelModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void loaderPromotionItem(ModelCollector modelCollector, Function1<? super LoaderPromotionItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoaderPromotionItemModel_ loaderPromotionItemModel_ = new LoaderPromotionItemModel_();
        modelInitializer.invoke(loaderPromotionItemModel_);
        modelCollector.add(loaderPromotionItemModel_);
    }

    public static final void promotionEpoxyModel(ModelCollector modelCollector, Function1<? super PromotionEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PromotionEpoxyModelModel_ promotionEpoxyModelModel_ = new PromotionEpoxyModelModel_();
        modelInitializer.invoke(promotionEpoxyModelModel_);
        modelCollector.add(promotionEpoxyModelModel_);
    }
}
