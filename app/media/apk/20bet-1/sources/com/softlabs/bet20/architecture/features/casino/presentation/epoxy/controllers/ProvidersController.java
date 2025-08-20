package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModel_;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.ProvidersModel;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.LoaderModel;
import com.softlabs.network.model.response.casino.CasinoProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ProvidersController.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u000bH\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/ProvidersController;", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoBaseController;", "context", "Landroid/content/Context;", "currentProvider", "", "errorModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "onClicked", "Lkotlin/Function1;", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "value", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "getError", "()Z", "setError", "(Z)V", "loading", "getLoading", "setLoading", "", "providers", "getProviders", "()Ljava/util/List;", "setProviders", "(Ljava/util/List;)V", "buildLoading", "buildModels", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProvidersController extends CasinoBaseController {
    public static final int $stable = 8;
    private final Context context;
    private final Integer currentProvider;
    private boolean error;
    private final PlaceHolderModel errorModel;
    private boolean loading;
    private final Function1<CasinoProvider, Unit> onClicked;
    private List<CasinoProvider> providers;

    /* JADX WARN: Multi-variable type inference failed */
    public ProvidersController(Context context, Integer num, PlaceHolderModel errorModel, Function1<? super CasinoProvider, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.context = context;
        this.currentProvider = num;
        this.errorModel = errorModel;
        this.onClicked = onClicked;
        this.providers = CollectionsKt.emptyList();
    }

    public final List<CasinoProvider> getProviders() {
        return this.providers;
    }

    public final void setProviders(List<CasinoProvider> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.providers = value;
        setLoading(false);
        requestModelBuild();
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final void setLoading(boolean z) {
        setError(false);
        this.loading = z;
        if (z) {
            requestModelBuild();
        }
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

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        int currentBottomPadding = getCurrentBottomPadding();
        if (this.error) {
            buildError(this.errorModel);
        } else if (this.loading) {
            buildLoading();
        } else {
            for (CasinoProvider casinoProvider : this.providers) {
                new ProvidersModel(this.context, this.currentProvider, casinoProvider, this.onClicked).id(casinoProvider.getId()).addTo(this);
            }
            if (getCurrentBottomPadding() != 0) {
                UniversalMarginViewItemModel_ universalMarginViewItemModel_ = new UniversalMarginViewItemModel_();
                UniversalMarginViewItemModel_ universalMarginViewItemModel_2 = universalMarginViewItemModel_;
                universalMarginViewItemModel_2.mo6642id((CharSequence) "bottom_margin");
                universalMarginViewItemModel_2.paddingWithDp(Integer.valueOf(currentBottomPadding));
                add(universalMarginViewItemModel_);
            }
        }
    }

    private final void buildLoading() {
        for (int i = 11100; i < 11110; i++) {
            new LoaderModel().id(Integer.valueOf(i)).addTo(this);
        }
    }
}
