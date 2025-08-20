package com.softlabs.bet20.architecture.features.forecast.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastOutcomesData;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastSelectedOutcome;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.core.domain.enums.OddsFormatType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: ForecastCacheManager.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\u001f\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J2\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J.\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120!2\u0006\u0010\"\u001a\u00020#H&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;", "", "forecastPresentationFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "getForecastPresentationFlow", "()Lkotlinx/coroutines/flow/Flow;", "clearForecastCache", "", "emitForecastPresentationModel", "operationStatus", "(Lcom/softlabs/core/domain/OperationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForecastOutcomesData", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastOutcomesData;", "getForecastPresentationModel", "updateForecastAfterOutcomeClick", "eventListDomain", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData;", "outcome", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "oddsFormatType", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "eventDomainState", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState$Success;", "updateSelectedForecastOutcomes", "forecastSelectedOutcome", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastSelectedOutcome;", "isSelected", "", "eventListDomainList", "", GlobalKt.ARG_EVENT_ID, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ForecastCacheManager {
    void clearForecastCache();

    Object emitForecastPresentationModel(OperationStatus<ForecastPresentationModel> operationStatus, Continuation<? super Unit> continuation);

    ForecastOutcomesData getForecastOutcomesData();

    Flow<OperationStatus<ForecastPresentationModel>> getForecastPresentationFlow();

    ForecastPresentationModel getForecastPresentationModel();

    void updateForecastAfterOutcomeClick(EventListDomainData eventListDomainData, EventListDomainData.Outcome outcome, AppLanguageManager appLanguageManager, OddsFormatType oddsFormatType, EventState.Success success);

    void updateSelectedForecastOutcomes(ForecastSelectedOutcome forecastSelectedOutcome, boolean z, List<EventListDomainData> list, long j);
}
