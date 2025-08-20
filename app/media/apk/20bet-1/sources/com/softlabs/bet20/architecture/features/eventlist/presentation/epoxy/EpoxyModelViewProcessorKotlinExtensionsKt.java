package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"eventItemView", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/EventItemViewModelBuilder;", "Lkotlin/ExtensionFunctionType;", "eventListCarousel", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/EventListCarouselModelBuilder;", "leagueViewItem", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/LeagueViewItemModelBuilder;", "loaderItemView", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/LoaderItemViewModelBuilder;", "outcomeView", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/OutcomeViewModelBuilder;", "outrightViewItem", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/OutrightViewItemModelBuilder;", "pausedTextItemView", "Lcom/softlabs/bet20/architecture/features/eventlist/presentation/epoxy/PausedTextItemViewModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void eventItemView(ModelCollector modelCollector, Function1<? super EventItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        EventItemViewModel_ eventItemViewModel_ = new EventItemViewModel_();
        modelInitializer.invoke(eventItemViewModel_);
        modelCollector.add(eventItemViewModel_);
    }

    public static final void eventListCarousel(ModelCollector modelCollector, Function1<? super EventListCarouselModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        EventListCarouselModel_ eventListCarouselModel_ = new EventListCarouselModel_();
        modelInitializer.invoke(eventListCarouselModel_);
        modelCollector.add(eventListCarouselModel_);
    }

    public static final void leagueViewItem(ModelCollector modelCollector, Function1<? super LeagueViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LeagueViewItemModel_ leagueViewItemModel_ = new LeagueViewItemModel_();
        modelInitializer.invoke(leagueViewItemModel_);
        modelCollector.add(leagueViewItemModel_);
    }

    public static final void loaderItemView(ModelCollector modelCollector, Function1<? super LoaderItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoaderItemViewModel_ loaderItemViewModel_ = new LoaderItemViewModel_();
        modelInitializer.invoke(loaderItemViewModel_);
        modelCollector.add(loaderItemViewModel_);
    }

    public static final void outcomeView(ModelCollector modelCollector, Function1<? super OutcomeViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        OutcomeViewModel_ outcomeViewModel_ = new OutcomeViewModel_();
        modelInitializer.invoke(outcomeViewModel_);
        modelCollector.add(outcomeViewModel_);
    }

    public static final void outrightViewItem(ModelCollector modelCollector, Function1<? super OutrightViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        OutrightViewItemModel_ outrightViewItemModel_ = new OutrightViewItemModel_();
        modelInitializer.invoke(outrightViewItemModel_);
        modelCollector.add(outrightViewItemModel_);
    }

    public static final void pausedTextItemView(ModelCollector modelCollector, Function1<? super PausedTextItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PausedTextItemViewModel_ pausedTextItemViewModel_ = new PausedTextItemViewModel_();
        modelInitializer.invoke(pausedTextItemViewModel_);
        modelCollector.add(pausedTextItemViewModel_);
    }
}
