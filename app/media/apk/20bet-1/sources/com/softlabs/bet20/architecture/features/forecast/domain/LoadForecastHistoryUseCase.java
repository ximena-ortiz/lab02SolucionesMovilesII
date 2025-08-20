package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.core.domain.UseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
/* compiled from: LoadForecastHistoryUseCaseImpl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0001¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastHistoryUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/core/domain/OperationStatus;", "", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LoadForecastHistoryUseCase extends UseCase<Unit, OperationStatus<? extends List<? extends ForecastHistoryDomainModel>>> {
}
