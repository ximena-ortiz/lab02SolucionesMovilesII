package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers;

import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.CarouselModel_;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModel_;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.BigGameModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.HeaderModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SpaceModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.BigLoaderModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.HeaderLoaderModel;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoBaseController.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J<\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0016J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0016J4\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\nH\u0016J\u0016\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoBaseController;", "Lcom/airbnb/epoxy/EpoxyController;", "()V", "currentBottomPadding", "", "getCurrentBottomPadding", "()I", "setCurrentBottomPadding", "(I)V", "buildError", "", "errorModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "buildGameCarousel", "games", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "key", "", "onClicked", "Lkotlin/Function1;", "bottomDp", "buildGameCarouselLoading", "bottomPadding", "buildHeader", "headerResource", "", "onViewAllClick", "Lkotlin/Function0;", "hasTopMargin", "", "buildHeaderLoading", "buildSpaceModel", "onCouponVisibilityChange", "couponVisible", "fastBetEnabled", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class CasinoBaseController extends EpoxyController {
    public static final int $stable = 8;
    private int currentBottomPadding;

    public CasinoBaseController() {
        Carousel.setDefaultGlobalSnapHelperFactory(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getCurrentBottomPadding() {
        return this.currentBottomPadding;
    }

    protected final void setCurrentBottomPadding(int i) {
        this.currentBottomPadding = i;
    }

    public final void onCouponVisibilityChange(boolean z, boolean z2) {
        this.currentBottomPadding = (z && z2) ? R.dimen.extraPaddingWithFastBet : z ? R.dimen.extraPaddingWithCoupon : 0;
        try {
            requestModelBuild();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buildHeaderLoading(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        new HeaderLoaderModel().id(key).addTo(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void buildHeader$default(CasinoBaseController casinoBaseController, Object obj, Function0 function0, String str, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildHeader");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        casinoBaseController.buildHeader(obj, function0, str, z);
    }

    public void buildHeader(Object headerResource, Function0<Unit> function0, String key, boolean z) {
        Intrinsics.checkNotNullParameter(headerResource, "headerResource");
        Intrinsics.checkNotNullParameter(key, "key");
        new HeaderModel(z, headerResource, function0).id(key).addTo(this);
    }

    public static /* synthetic */ void buildGameCarouselLoading$default(CasinoBaseController casinoBaseController, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildGameCarouselLoading");
        }
        if ((i2 & 2) != 0) {
            i = 10;
        }
        casinoBaseController.buildGameCarouselLoading(str, i);
    }

    public void buildGameCarouselLoading(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<Number> listOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        for (Number number : listOf) {
            arrayList.add(new BigLoaderModel().id(Integer.valueOf(number.intValue())));
        }
        CarouselModel_ carouselModel_ = new CarouselModel_();
        CarouselModel_ carouselModel_2 = carouselModel_;
        carouselModel_2.id((CharSequence) key);
        carouselModel_2.padding(Carousel.Padding.dp(16, 14, 8, i, 0));
        carouselModel_2.hasFixedSize(true);
        carouselModel_2.models((List<? extends EpoxyModel<?>>) arrayList);
        add(carouselModel_);
    }

    public static /* synthetic */ void buildGameCarousel$default(CasinoBaseController casinoBaseController, List list, String str, Function1 function1, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildGameCarousel");
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        casinoBaseController.buildGameCarousel(list, str, function1, i);
    }

    public void buildGameCarousel(List<CasinoGame> games, String key, final Function1<? super CasinoGame, Unit> onClicked, int i) {
        Intrinsics.checkNotNullParameter(games, "games");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        List<CasinoGame> list = games;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CasinoGame casinoGame : list) {
            arrayList.add(new BigGameModel(casinoGame, new Function1<CasinoGame, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CasinoBaseController$buildGameCarousel$gameModels$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(CasinoGame game) {
                    Intrinsics.checkNotNullParameter(game, "game");
                    onClicked.invoke(game);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CasinoGame casinoGame2) {
                    invoke2(casinoGame2);
                    return Unit.INSTANCE;
                }
            }).id(casinoGame.getId()));
        }
        CarouselModel_ carouselModel_ = new CarouselModel_();
        CarouselModel_ carouselModel_2 = carouselModel_;
        carouselModel_2.id((CharSequence) key);
        carouselModel_2.padding(Carousel.Padding.dp(16, 16, 8, i, 0));
        carouselModel_2.models((List<? extends EpoxyModel<?>>) arrayList);
        add(carouselModel_);
    }

    public void buildError(PlaceHolderModel errorModel) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        PlaceHolderModelMHModel_ placeHolderModelMHModel_ = new PlaceHolderModelMHModel_();
        PlaceHolderModelMHModel_ placeHolderModelMHModel_2 = placeHolderModelMHModel_;
        placeHolderModelMHModel_2.mo6596id((CharSequence) "PLACEHOLDER_ERROR");
        placeHolderModelMHModel_2.data(errorModel);
        add(placeHolderModelMHModel_);
    }

    public void buildSpaceModel() {
        new SpaceModel().id("space").addTo(this);
    }
}
