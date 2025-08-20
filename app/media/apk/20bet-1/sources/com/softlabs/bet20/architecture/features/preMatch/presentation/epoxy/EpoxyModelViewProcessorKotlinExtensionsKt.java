package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"loadingPreMatchModel", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/LoadingPreMatchModelModelBuilder;", "Lkotlin/ExtensionFunctionType;", "preMatchFilterLoaderItemEpoxyModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/PreMatchFilterLoaderItemEpoxyModelModelBuilder;", "preMatchFilterMainItemEpoxyModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/PreMatchFilterMainItemEpoxyModelModelBuilder;", "preMatchFilterSecondaryItemEpoxyModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/PreMatchFilterSecondaryItemEpoxyModelModelBuilder;", "sportDataModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/SportDataModelModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void loadingPreMatchModel(ModelCollector modelCollector, Function1<? super LoadingPreMatchModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoadingPreMatchModelModel_ loadingPreMatchModelModel_ = new LoadingPreMatchModelModel_();
        modelInitializer.invoke(loadingPreMatchModelModel_);
        modelCollector.add(loadingPreMatchModelModel_);
    }

    public static final void preMatchFilterLoaderItemEpoxyModel(ModelCollector modelCollector, Function1<? super PreMatchFilterLoaderItemEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PreMatchFilterLoaderItemEpoxyModelModel_ preMatchFilterLoaderItemEpoxyModelModel_ = new PreMatchFilterLoaderItemEpoxyModelModel_();
        modelInitializer.invoke(preMatchFilterLoaderItemEpoxyModelModel_);
        modelCollector.add(preMatchFilterLoaderItemEpoxyModelModel_);
    }

    public static final void preMatchFilterMainItemEpoxyModel(ModelCollector modelCollector, Function1<? super PreMatchFilterMainItemEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PreMatchFilterMainItemEpoxyModelModel_ preMatchFilterMainItemEpoxyModelModel_ = new PreMatchFilterMainItemEpoxyModelModel_();
        modelInitializer.invoke(preMatchFilterMainItemEpoxyModelModel_);
        modelCollector.add(preMatchFilterMainItemEpoxyModelModel_);
    }

    public static final void preMatchFilterSecondaryItemEpoxyModel(ModelCollector modelCollector, Function1<? super PreMatchFilterSecondaryItemEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PreMatchFilterSecondaryItemEpoxyModelModel_ preMatchFilterSecondaryItemEpoxyModelModel_ = new PreMatchFilterSecondaryItemEpoxyModelModel_();
        modelInitializer.invoke(preMatchFilterSecondaryItemEpoxyModelModel_);
        modelCollector.add(preMatchFilterSecondaryItemEpoxyModelModel_);
    }

    public static final void sportDataModel(ModelCollector modelCollector, Function1<? super SportDataModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        SportDataModelModel_ sportDataModelModel_ = new SportDataModelModel_();
        modelInitializer.invoke(sportDataModelModel_);
        modelCollector.add(sportDataModelModel_);
    }
}
