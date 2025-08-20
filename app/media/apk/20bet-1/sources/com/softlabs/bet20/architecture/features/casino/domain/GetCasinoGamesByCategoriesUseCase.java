package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.models.GamesByCategoriesData;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
/* compiled from: GetCasinoGamesByCategoriesUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0001¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesByCategoriesUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesByCategoriesData;", "", "", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GetCasinoGamesByCategoriesUseCase extends UseCase<GamesByCategoriesData, Map<String, ? extends List<? extends CasinoGame>>> {
}
