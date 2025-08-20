package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers;

import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.CategoriesModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.LoaderModel;
import com.softlabs.network.model.response.casino.CasinoCategory;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CategoriesController.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0002\u0010\u000fJ\b\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020\u0007H\u0002J\b\u0010.\u001a\u00020\u0007H\u0014R\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR$\u0010&\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010)\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CategoriesController;", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoBaseController;", "errorModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "noInternetModel", "onViewAllClick", "Lkotlin/Function0;", "", "onCategoryClick", "Lkotlin/Function2;", "", "", "onGameClicked", "Lkotlin/Function1;", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "(Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "carouselKey", "getCarouselKey", "()Ljava/lang/String;", "setCarouselKey", "(Ljava/lang/String;)V", "categories", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "value", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "getError", "()Z", "setError", "(Z)V", "games", "getGames", "setGames", "loading", "getLoading", "setLoading", "networkError", "getNetworkError", "setNetworkError", "buildCategories", "buildCategoriesLoading", "buildModels", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CategoriesController extends CasinoBaseController {
    public static final int $stable = 8;
    private String carouselKey;
    private List<CasinoCategory> categories;
    private boolean error;
    private final PlaceHolderModel errorModel;
    private List<CasinoGame> games;
    private boolean loading;
    private boolean networkError;
    private final PlaceHolderModel noInternetModel;
    private final Function2<String, Long, Unit> onCategoryClick;
    private final Function1<CasinoGame, Unit> onGameClicked;
    private final Function0<Unit> onViewAllClick;

    /* JADX WARN: Multi-variable type inference failed */
    public CategoriesController(PlaceHolderModel errorModel, PlaceHolderModel noInternetModel, Function0<Unit> onViewAllClick, Function2<? super String, ? super Long, Unit> onCategoryClick, Function1<? super CasinoGame, Unit> onGameClicked) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        Intrinsics.checkNotNullParameter(noInternetModel, "noInternetModel");
        Intrinsics.checkNotNullParameter(onViewAllClick, "onViewAllClick");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        Intrinsics.checkNotNullParameter(onGameClicked, "onGameClicked");
        this.errorModel = errorModel;
        this.noInternetModel = noInternetModel;
        this.onViewAllClick = onViewAllClick;
        this.onCategoryClick = onCategoryClick;
        this.onGameClicked = onGameClicked;
        this.carouselKey = "";
        this.games = CollectionsKt.emptyList();
        this.categories = CollectionsKt.emptyList();
    }

    public final String getCarouselKey() {
        return this.carouselKey;
    }

    public final void setCarouselKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.carouselKey = str;
    }

    public final List<CasinoGame> getGames() {
        return this.games;
    }

    public final void setGames(List<CasinoGame> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.games = list;
    }

    public final List<CasinoCategory> getCategories() {
        return this.categories;
    }

    public final void setCategories(List<CasinoCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final void setLoading(boolean z) {
        setError(false);
        setNetworkError(false);
        this.loading = z;
        requestModelBuild();
    }

    public final boolean getError() {
        return this.error;
    }

    public final void setError(boolean z) {
        this.error = z;
        if (z) {
            requestModelBuild();
        }
    }

    public final boolean getNetworkError() {
        return this.networkError;
    }

    public final void setNetworkError(boolean z) {
        this.networkError = z;
        if (z) {
            requestModelBuild();
        }
    }

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        if (this.networkError) {
            buildError(this.noInternetModel);
        } else if (this.error) {
            buildError(this.errorModel);
        } else if (this.loading) {
            buildHeaderLoading("header");
            CasinoBaseController.buildGameCarouselLoading$default(this, "Popular", 0, 2, null);
            buildCategoriesLoading();
        } else {
            if (!this.games.isEmpty()) {
                buildHeader(Integer.valueOf((int) R.string.popular), this.onViewAllClick, "header", false);
                buildGameCarousel(this.games, this.carouselKey, this.onGameClicked, 16);
            }
            buildCategories();
        }
    }

    private final void buildCategoriesLoading() {
        for (int i = 11100; i < 11107; i++) {
            new LoaderModel().id(Integer.valueOf(i)).addTo(this);
        }
    }

    private final void buildCategories() {
        for (CasinoCategory casinoCategory : this.categories) {
            new CategoriesModel(casinoCategory, this.onCategoryClick).id(casinoCategory.getId()).addTo(this);
        }
    }
}
