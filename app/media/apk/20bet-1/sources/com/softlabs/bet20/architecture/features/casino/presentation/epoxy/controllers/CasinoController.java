package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModel_;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.ChipGroupModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SlotLiveModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.ChipGroupLoaderModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SlotsLiveLoaderModel;
import com.softlabs.network.model.response.casino.CasinoCategory;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoController.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Bx\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012)\u0010\u0007\u001a%\u0012\u0004\u0012\u00020\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0002\u0010\u0015J\b\u0010,\u001a\u00020\u000eH\u0002J\b\u0010-\u001a\u00020\u000eH\u0002J\b\u0010.\u001a\u00020\u000eH\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010#\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010&\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010\u0007\u001a%\u0012\u0004\u0012\u00020\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoController;", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoBaseController;", "errorModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "noInternetModel", "context", "Landroid/content/Context;", "onCategoryClick", "Lkotlin/Function2;", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "", "Lkotlin/ParameterName;", "name", "devId", "", "onGameClicked", "Lkotlin/Function1;", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "onSlotsClicked", "Lkotlin/Function0;", "onLiveClicked", "(Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "categories", "", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "value", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "getError", "()Z", "setError", "(Z)V", "loading", "getLoading", "setLoading", "networkError", "getNetworkError", "setNetworkError", "getOnLiveClicked", "()Lkotlin/jvm/functions/Function0;", "getOnSlotsClicked", "buildChipGroup", "buildChipGroupLoading", "buildModels", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoController extends CasinoBaseController {
    public static final int $stable = 8;
    private List<CasinoCategory> categories;
    private final Context context;
    private boolean error;
    private final PlaceHolderModel errorModel;
    private boolean loading;
    private boolean networkError;
    private final PlaceHolderModel noInternetModel;
    private final Function2<CasinoCategory, String, Unit> onCategoryClick;
    private final Function1<CasinoGame, Unit> onGameClicked;
    private final Function0<Unit> onLiveClicked;
    private final Function0<Unit> onSlotsClicked;

    public final Function0<Unit> getOnSlotsClicked() {
        return this.onSlotsClicked;
    }

    public final Function0<Unit> getOnLiveClicked() {
        return this.onLiveClicked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CasinoController(PlaceHolderModel errorModel, PlaceHolderModel noInternetModel, Context context, Function2<? super CasinoCategory, ? super String, Unit> onCategoryClick, Function1<? super CasinoGame, Unit> onGameClicked, Function0<Unit> onSlotsClicked, Function0<Unit> onLiveClicked) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        Intrinsics.checkNotNullParameter(noInternetModel, "noInternetModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        Intrinsics.checkNotNullParameter(onGameClicked, "onGameClicked");
        Intrinsics.checkNotNullParameter(onSlotsClicked, "onSlotsClicked");
        Intrinsics.checkNotNullParameter(onLiveClicked, "onLiveClicked");
        this.errorModel = errorModel;
        this.noInternetModel = noInternetModel;
        this.context = context;
        this.onCategoryClick = onCategoryClick;
        this.onGameClicked = onGameClicked;
        this.onSlotsClicked = onSlotsClicked;
        this.onLiveClicked = onLiveClicked;
        this.categories = CollectionsKt.emptyList();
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
        Object obj;
        int currentBottomPadding = getCurrentBottomPadding();
        if (this.networkError) {
            buildError(this.noInternetModel);
        } else if (this.error) {
            buildError(this.errorModel);
        } else {
            boolean z = false;
            if (this.loading) {
                new SlotsLiveLoaderModel().id("SlotsLive").addTo(this);
                buildHeaderLoading("PHeaderLoader");
                buildGameCarouselLoading("PLoader", 16);
                buildHeaderLoading("CHeaderLoader");
                buildChipGroupLoading();
                buildHeaderLoading("FGHeaderLoader");
                CasinoBaseController.buildGameCarouselLoading$default(this, "FGLoader", 0, 2, null);
                return;
            }
            new SlotLiveModel(this.onSlotsClicked, this.onLiveClicked).id("SlotsLive").addTo(this);
            Iterator<T> it = this.categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((CasinoCategory) obj).getDevId(), CasinoConstantsKt.DEV_ID_POPULAR)) {
                    break;
                }
            }
            final CasinoCategory casinoCategory = (CasinoCategory) obj;
            List<CasinoGame> games = casinoCategory != null ? casinoCategory.getGames() : null;
            List<CasinoGame> list = games;
            if (!((list == null || list.isEmpty()) ? true : true)) {
                CasinoController casinoController = this;
                CasinoBaseController.buildHeader$default(casinoController, Integer.valueOf((int) R.string.popular), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CasinoController$buildModels$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function2 function2;
                        Context context;
                        function2 = CasinoController.this.onCategoryClick;
                        Long id = casinoCategory.getId();
                        context = CasinoController.this.context;
                        String string = context.getString(R.string.popular);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        function2.invoke(new CasinoCategory(id, string, null, null, false, null, null, 124, null), casinoCategory.getDevId());
                    }
                }, "PopularHeader", false, 8, null);
                CasinoBaseController.buildGameCarousel$default(casinoController, games, "Popular", this.onGameClicked, 0, 8, null);
            }
            if (!this.categories.isEmpty()) {
                CasinoBaseController.buildHeader$default(this, Integer.valueOf((int) R.string.topCategories), null, "CategoriesHeader", false, 10, null);
                buildChipGroup();
            }
            for (final CasinoCategory casinoCategory2 : this.categories) {
                if ((!casinoCategory2.getGames().isEmpty()) && !Intrinsics.areEqual(casinoCategory2.getDevId(), CasinoConstantsKt.DEV_ID_POPULAR)) {
                    CasinoController casinoController2 = this;
                    CasinoBaseController.buildHeader$default(casinoController2, casinoCategory2.getName(), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CasinoController$buildModels$2$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Function2 function2;
                            function2 = CasinoController.this.onCategoryClick;
                            function2.invoke(casinoCategory2, null);
                        }
                    }, casinoCategory2.getName() + " header", false, 8, null);
                    CasinoBaseController.buildGameCarousel$default(casinoController2, casinoCategory2.getGames(), casinoCategory2.getName(), this.onGameClicked, 0, 8, null);
                }
            }
            if (getCurrentBottomPadding() != 0) {
                UniversalMarginViewItemModel_ universalMarginViewItemModel_ = new UniversalMarginViewItemModel_();
                UniversalMarginViewItemModel_ universalMarginViewItemModel_2 = universalMarginViewItemModel_;
                universalMarginViewItemModel_2.mo6642id((CharSequence) "bottom_margin");
                universalMarginViewItemModel_2.paddingWithDp(Integer.valueOf(currentBottomPadding));
                add(universalMarginViewItemModel_);
            }
            buildSpaceModel();
        }
    }

    private final void buildChipGroup() {
        new ChipGroupModel(this.context, this.categories, this.onCategoryClick).id("chipGroup").addTo(this);
    }

    private final void buildChipGroupLoading() {
        new ChipGroupLoaderModel().id("chipGroup").addTo(this);
    }
}
