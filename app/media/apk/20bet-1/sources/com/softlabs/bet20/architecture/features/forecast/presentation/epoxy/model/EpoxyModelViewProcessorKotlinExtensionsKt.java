package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"forecastHistoryItemView", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/ForecastHistoryItemViewModelBuilder;", "Lkotlin/ExtensionFunctionType;", "forecastInfoItemView", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/ForecastInfoItemViewModelBuilder;", "loaderForecastActiveItemView", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/LoaderForecastActiveItemViewModelBuilder;", "loaderForecastHistoryItemView", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/LoaderForecastHistoryItemViewModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void forecastHistoryItemView(ModelCollector modelCollector, Function1<? super ForecastHistoryItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        ForecastHistoryItemViewModel_ forecastHistoryItemViewModel_ = new ForecastHistoryItemViewModel_();
        modelInitializer.invoke(forecastHistoryItemViewModel_);
        modelCollector.add(forecastHistoryItemViewModel_);
    }

    public static final void forecastInfoItemView(ModelCollector modelCollector, Function1<? super ForecastInfoItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        ForecastInfoItemViewModel_ forecastInfoItemViewModel_ = new ForecastInfoItemViewModel_();
        modelInitializer.invoke(forecastInfoItemViewModel_);
        modelCollector.add(forecastInfoItemViewModel_);
    }

    public static final void loaderForecastActiveItemView(ModelCollector modelCollector, Function1<? super LoaderForecastActiveItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoaderForecastActiveItemViewModel_ loaderForecastActiveItemViewModel_ = new LoaderForecastActiveItemViewModel_();
        modelInitializer.invoke(loaderForecastActiveItemViewModel_);
        modelCollector.add(loaderForecastActiveItemViewModel_);
    }

    public static final void loaderForecastHistoryItemView(ModelCollector modelCollector, Function1<? super LoaderForecastHistoryItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoaderForecastHistoryItemViewModel_ loaderForecastHistoryItemViewModel_ = new LoaderForecastHistoryItemViewModel_();
        modelInitializer.invoke(loaderForecastHistoryItemViewModel_);
        modelCollector.add(loaderForecastHistoryItemViewModel_);
    }
}
