package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, d2 = {"balanceBannerViewItem", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/BalanceBannerViewItemModelBuilder;", "Lkotlin/ExtensionFunctionType;", "bottomLoaderViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/BottomLoaderViewItemModelBuilder;", "liveViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LiveViewItemModelBuilder;", "lobbyBannerItemView", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LobbyBannerItemViewModelBuilder;", "lobbyLeagueModel", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LobbyLeagueModelModelBuilder;", "searchViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SearchViewItemModelBuilder;", "signUpViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SignUpViewItemModelBuilder;", "sportViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SportViewItemModelBuilder;", "storiesCarouselViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/StoriesCarouselViewItemModelBuilder;", "tabLayoutViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/TabLayoutViewItemModelBuilder;", "timerLobbyViewItem", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/TimerLobbyViewItemModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void balanceBannerViewItem(ModelCollector modelCollector, Function1<? super BalanceBannerViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        BalanceBannerViewItemModel_ balanceBannerViewItemModel_ = new BalanceBannerViewItemModel_();
        modelInitializer.invoke(balanceBannerViewItemModel_);
        modelCollector.add(balanceBannerViewItemModel_);
    }

    public static final void bottomLoaderViewItem(ModelCollector modelCollector, Function1<? super BottomLoaderViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        BottomLoaderViewItemModel_ bottomLoaderViewItemModel_ = new BottomLoaderViewItemModel_();
        modelInitializer.invoke(bottomLoaderViewItemModel_);
        modelCollector.add(bottomLoaderViewItemModel_);
    }

    public static final void liveViewItem(ModelCollector modelCollector, Function1<? super LiveViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LiveViewItemModel_ liveViewItemModel_ = new LiveViewItemModel_();
        modelInitializer.invoke(liveViewItemModel_);
        modelCollector.add(liveViewItemModel_);
    }

    public static final void lobbyBannerItemView(ModelCollector modelCollector, Function1<? super LobbyBannerItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LobbyBannerItemViewModel_ lobbyBannerItemViewModel_ = new LobbyBannerItemViewModel_();
        modelInitializer.invoke(lobbyBannerItemViewModel_);
        modelCollector.add(lobbyBannerItemViewModel_);
    }

    public static final void lobbyLeagueModel(ModelCollector modelCollector, Function1<? super LobbyLeagueModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LobbyLeagueModelModel_ lobbyLeagueModelModel_ = new LobbyLeagueModelModel_();
        modelInitializer.invoke(lobbyLeagueModelModel_);
        modelCollector.add(lobbyLeagueModelModel_);
    }

    public static final void searchViewItem(ModelCollector modelCollector, Function1<? super SearchViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        SearchViewItemModel_ searchViewItemModel_ = new SearchViewItemModel_();
        modelInitializer.invoke(searchViewItemModel_);
        modelCollector.add(searchViewItemModel_);
    }

    public static final void signUpViewItem(ModelCollector modelCollector, Function1<? super SignUpViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        SignUpViewItemModel_ signUpViewItemModel_ = new SignUpViewItemModel_();
        modelInitializer.invoke(signUpViewItemModel_);
        modelCollector.add(signUpViewItemModel_);
    }

    public static final void sportViewItem(ModelCollector modelCollector, Function1<? super SportViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        SportViewItemModel_ sportViewItemModel_ = new SportViewItemModel_();
        modelInitializer.invoke(sportViewItemModel_);
        modelCollector.add(sportViewItemModel_);
    }

    public static final void storiesCarouselViewItem(ModelCollector modelCollector, Function1<? super StoriesCarouselViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        StoriesCarouselViewItemModel_ storiesCarouselViewItemModel_ = new StoriesCarouselViewItemModel_();
        modelInitializer.invoke(storiesCarouselViewItemModel_);
        modelCollector.add(storiesCarouselViewItemModel_);
    }

    public static final void tabLayoutViewItem(ModelCollector modelCollector, Function1<? super TabLayoutViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        TabLayoutViewItemModel_ tabLayoutViewItemModel_ = new TabLayoutViewItemModel_();
        modelInitializer.invoke(tabLayoutViewItemModel_);
        modelCollector.add(tabLayoutViewItemModel_);
    }

    public static final void timerLobbyViewItem(ModelCollector modelCollector, Function1<? super TimerLobbyViewItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        TimerLobbyViewItemModel_ timerLobbyViewItemModel_ = new TimerLobbyViewItemModel_();
        modelInitializer.invoke(timerLobbyViewItemModel_);
        modelCollector.add(timerLobbyViewItemModel_);
    }
}
