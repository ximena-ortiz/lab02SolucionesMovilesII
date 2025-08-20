package com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData;

import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsState;
import com.softlabs.core.domain.UseCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
/* compiled from: LoadPromotionsDataUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/loadPromotionsData/LoadPromotionsDataUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "allPromotionsDataFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "getAllPromotionsDataFlow", "()Lkotlinx/coroutines/flow/Flow;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface LoadPromotionsDataUseCase extends UseCase<Unit, Unit> {
    Flow<PromotionsState> getAllPromotionsDataFlow();
}
