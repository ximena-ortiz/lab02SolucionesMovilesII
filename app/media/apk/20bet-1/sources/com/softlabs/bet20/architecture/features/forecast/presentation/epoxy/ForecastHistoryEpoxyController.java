package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy;

import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModel_;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItem;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModel_;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModel_;
import com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModel_;
import com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.OutcomesStatusWithForecastStatus;
import com.softlabs.core.domain.OperationStatus;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastHistoryEpoxyController.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002H\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/ForecastHistoryEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/softlabs/core/domain/OperationStatus;", "", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "errorClickBtn", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getErrorClickBtn", "()Lkotlin/jvm/functions/Function0;", "buildModels", "data", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastHistoryEpoxyController extends TypedEpoxyController<OperationStatus<? extends List<? extends ForecastHistoryDomainModel>>> {
    public static final int $stable = 0;
    private final Function0<Unit> errorClickBtn;

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(OperationStatus<? extends List<? extends ForecastHistoryDomainModel>> operationStatus) {
        buildModels2((OperationStatus<? extends List<ForecastHistoryDomainModel>>) operationStatus);
    }

    public final Function0<Unit> getErrorClickBtn() {
        return this.errorClickBtn;
    }

    public ForecastHistoryEpoxyController(Function0<Unit> errorClickBtn) {
        Intrinsics.checkNotNullParameter(errorClickBtn, "errorClickBtn");
        this.errorClickBtn = errorClickBtn;
    }

    /* renamed from: buildModels  reason: avoid collision after fix types in other method */
    protected void buildModels2(OperationStatus<? extends List<ForecastHistoryDomainModel>> operationStatus) {
        if (!(operationStatus instanceof OperationStatus.Error)) {
            if (Intrinsics.areEqual(operationStatus, OperationStatus.Loading.INSTANCE)) {
                for (int i = 0; i < 5; i++) {
                    LoaderForecastHistoryItemViewModel_ loaderForecastHistoryItemViewModel_ = new LoaderForecastHistoryItemViewModel_();
                    loaderForecastHistoryItemViewModel_.mo6806id((CharSequence) "forecast_loader_id");
                    add(loaderForecastHistoryItemViewModel_);
                }
                return;
            } else if (operationStatus instanceof OperationStatus.Success) {
                OperationStatus.Success success = (OperationStatus.Success) operationStatus;
                if (!((Collection) success.getData()).isEmpty()) {
                    ForecastHistoryEpoxyController forecastHistoryEpoxyController = this;
                    new UniversalMarginViewItemModel_().mo6642id((CharSequence) "UniversalBottomMarginViewItemstarted").size(new UniversalMarginViewItem.ViewSize(0, 16)).addTo(forecastHistoryEpoxyController);
                    int i2 = 0;
                    for (Object obj : (Iterable) success.getData()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ForecastHistoryDomainModel forecastHistoryDomainModel = (ForecastHistoryDomainModel) obj;
                        ForecastHistoryItemViewModel_ forecastHistoryItemViewModel_ = new ForecastHistoryItemViewModel_();
                        ForecastHistoryItemViewModel_ forecastHistoryItemViewModel_2 = forecastHistoryItemViewModel_;
                        forecastHistoryItemViewModel_2.mo6785id((CharSequence) (ForecastHistoryEpoxyControllerKt.FORECAST_HISTORY_ID + i2));
                        forecastHistoryItemViewModel_2.idForecastHistory((CharSequence) forecastHistoryDomainModel.getId());
                        forecastHistoryItemViewModel_2.time((CharSequence) forecastHistoryDomainModel.getTime());
                        forecastHistoryItemViewModel_2.winningAmount(forecastHistoryDomainModel.getWinningAmount());
                        forecastHistoryItemViewModel_2.sportIcons(forecastHistoryDomainModel.getSportIcons());
                        forecastHistoryItemViewModel_2.outcomesNumber(forecastHistoryDomainModel.getOutcomes().size());
                        forecastHistoryItemViewModel_2.status(forecastHistoryDomainModel.getStatus());
                        forecastHistoryItemViewModel_2.outcomesStatus(new OutcomesStatusWithForecastStatus(forecastHistoryDomainModel.getOutcomes(), forecastHistoryDomainModel.getStatus()));
                        add(forecastHistoryItemViewModel_);
                        if (i2 == ((List) success.getData()).size() - 1) {
                            new UniversalMarginViewItemModel_().mo6642id((CharSequence) (ForecastActiveEpoxyControllerKt.universalBottomMarginViewItemId + i2)).size(new UniversalMarginViewItem.ViewSize(0, 16)).addTo(forecastHistoryEpoxyController);
                        } else {
                            new UniversalMarginViewItemModel_().mo6642id((CharSequence) (ForecastActiveEpoxyControllerKt.universalBottomMarginViewItemId + i2)).size(new UniversalMarginViewItem.ViewSize(0, 8)).addTo(forecastHistoryEpoxyController);
                        }
                        i2 = i3;
                    }
                    return;
                }
                PlaceHolderModelMHModel_ placeHolderModelMHModel_ = new PlaceHolderModelMHModel_();
                PlaceHolderModelMHModel_ placeHolderModelMHModel_2 = placeHolderModelMHModel_;
                placeHolderModelMHModel_2.mo6596id((CharSequence) "PLACEHOLDER_EMPTY");
                placeHolderModelMHModel_2.data(new PlaceHolderModel(PlaceHoldersUIData.FORECAST_HISTORY_EMPTY_PLACEHOLDER, null, null, null, null, null, 62, null));
                add(placeHolderModelMHModel_);
                return;
            } else {
                return;
            }
        }
        PlaceHolderModelMHModel_ placeHolderModelMHModel_3 = new PlaceHolderModelMHModel_();
        PlaceHolderModelMHModel_ placeHolderModelMHModel_4 = placeHolderModelMHModel_3;
        placeHolderModelMHModel_4.mo6596id((CharSequence) "ERROR_ID");
        placeHolderModelMHModel_4.data(new PlaceHolderModel(PlaceHoldersUIData.DEFAULT_ERROR_PLACEHOLDER, null, Integer.valueOf((int) R.string.tryAgain), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.ForecastHistoryEpoxyController$buildModels$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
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
                ForecastHistoryEpoxyController.this.getErrorClickBtn().invoke();
            }
        }, null, null, 50, null));
        add(placeHolderModelMHModel_3);
    }
}
