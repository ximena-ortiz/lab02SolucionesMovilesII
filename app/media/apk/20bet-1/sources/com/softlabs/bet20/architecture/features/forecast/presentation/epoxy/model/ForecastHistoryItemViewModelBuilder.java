package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface ForecastHistoryItemViewModelBuilder {
    ForecastHistoryItemViewModelBuilder clickOpenForecast(Function0<Unit> clickOpenForecast);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6783id(long p0);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6784id(long p0, long p1);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6785id(CharSequence p0);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6786id(CharSequence p0, long p1);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6787id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    ForecastHistoryItemViewModelBuilder mo6788id(Number... p0);

    ForecastHistoryItemViewModelBuilder idForecastHistory(int stringRes);

    ForecastHistoryItemViewModelBuilder idForecastHistory(int stringRes, Object... formatArgs);

    ForecastHistoryItemViewModelBuilder idForecastHistory(CharSequence idForecastHistory);

    ForecastHistoryItemViewModelBuilder idForecastHistoryQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    ForecastHistoryItemViewModelBuilder onBind(OnModelBoundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener);

    ForecastHistoryItemViewModelBuilder onUnbind(OnModelUnboundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener);

    ForecastHistoryItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener);

    ForecastHistoryItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener);

    ForecastHistoryItemViewModelBuilder outcomesNumber(int outcomesNumber);

    ForecastHistoryItemViewModelBuilder outcomesStatus(OutcomesStatusWithForecastStatus outcomesStatus);

    /* renamed from: spanSizeOverride */
    ForecastHistoryItemViewModelBuilder mo6789spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    ForecastHistoryItemViewModelBuilder sportIcons(List<String> sportIcons);

    ForecastHistoryItemViewModelBuilder status(ForecastHistoryStatus status);

    ForecastHistoryItemViewModelBuilder time(int stringRes);

    ForecastHistoryItemViewModelBuilder time(int stringRes, Object... formatArgs);

    ForecastHistoryItemViewModelBuilder time(CharSequence time);

    ForecastHistoryItemViewModelBuilder timeQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    ForecastHistoryItemViewModelBuilder winningAmount(List<String> winningAmount);
}
