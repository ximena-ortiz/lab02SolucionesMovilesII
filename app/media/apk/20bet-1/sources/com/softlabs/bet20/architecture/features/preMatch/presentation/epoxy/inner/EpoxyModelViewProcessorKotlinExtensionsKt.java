package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"leagueLoaderItemEpoxyModel", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/inner/LeagueLoaderItemEpoxyModelModelBuilder;", "Lkotlin/ExtensionFunctionType;", "preMatchAndLeagueModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/inner/PreMatchAndLeagueModelModelBuilder;", "prematchLeagueModel", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/inner/PrematchLeagueModelModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void leagueLoaderItemEpoxyModel(ModelCollector modelCollector, Function1<? super LeagueLoaderItemEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LeagueLoaderItemEpoxyModelModel_ leagueLoaderItemEpoxyModelModel_ = new LeagueLoaderItemEpoxyModelModel_();
        modelInitializer.invoke(leagueLoaderItemEpoxyModelModel_);
        modelCollector.add(leagueLoaderItemEpoxyModelModel_);
    }

    public static final void preMatchAndLeagueModel(ModelCollector modelCollector, Function1<? super PreMatchAndLeagueModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PreMatchAndLeagueModelModel_ preMatchAndLeagueModelModel_ = new PreMatchAndLeagueModelModel_();
        modelInitializer.invoke(preMatchAndLeagueModelModel_);
        modelCollector.add(preMatchAndLeagueModelModel_);
    }

    public static final void prematchLeagueModel(ModelCollector modelCollector, Function1<? super PrematchLeagueModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        PrematchLeagueModelModel_ prematchLeagueModelModel_ = new PrematchLeagueModelModel_();
        modelInitializer.invoke(prematchLeagueModelModel_);
        modelCollector.add(prematchLeagueModelModel_);
    }
}
