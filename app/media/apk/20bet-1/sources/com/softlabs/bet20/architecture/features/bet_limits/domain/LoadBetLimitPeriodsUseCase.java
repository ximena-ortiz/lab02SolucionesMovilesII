package com.softlabs.bet20.architecture.features.bet_limits.domain;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.bet_limits.BetLimitItem;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
/* compiled from: LoadBetLimitPeriodsUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u000026\u0012\u0004\u0012\u00020\u0002\u0012,\u0012*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00070\u0001¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_limits/domain/LoadBetLimitPeriodsUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Ljava/util/HashMap;", "", "", "Lcom/softlabs/network/model/response/bet_limits/BetLimitItem;", "Lkotlin/collections/HashMap;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LoadBetLimitPeriodsUseCase extends UseCase<Unit, HashMap<String, List<? extends BetLimitItem>>> {
}
