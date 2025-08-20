package com.softlabs.bet20.architecture.features.bet_limits.domain;

import com.softlabs.core.domain.UseCase;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
/* compiled from: LoadBetLimitConfigurationsUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00060\u0001¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_limits/domain/LoadBetLimitConfigurationsUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LoadBetLimitConfigurationsUseCase extends UseCase<Unit, HashMap<String, Boolean>> {
}
