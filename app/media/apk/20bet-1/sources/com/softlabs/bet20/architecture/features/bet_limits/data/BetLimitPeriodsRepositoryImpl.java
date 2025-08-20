package com.softlabs.bet20.architecture.features.bet_limits.data;

import com.softlabs.network.api.bet_limits.BetLimitsApi;
import com.softlabs.network.model.response.bet_limits.BetLimitPeriods;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitPeriodsRepository.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_limits/data/BetLimitPeriodsRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/bet_limits/data/BetLimitPeriodsRepository;", "api", "Lcom/softlabs/network/api/bet_limits/BetLimitsApi;", "(Lcom/softlabs/network/api/bet_limits/BetLimitsApi;)V", "loadBetLimitPeriods", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/bet_limits/BetLimitPeriods;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetLimitPeriodsRepositoryImpl implements BetLimitPeriodsRepository {
    public static final int $stable = 8;
    private final BetLimitsApi api;

    public BetLimitPeriodsRepositoryImpl(BetLimitsApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.bet_limits.data.BetLimitPeriodsRepository
    public Object loadBetLimitPeriods(Continuation<? super ApiResult<BetLimitPeriods>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetLimitPeriodsRepositoryImpl$loadBetLimitPeriods$2(this, null), continuation, 3, null);
    }
}
