package com.softlabs.bet20.architecture.features.bet_duration.data;

import com.softlabs.network.api.bet_duration.BetDurationApi;
import com.softlabs.network.model.request.bet_duration.BetDurationRequestModel;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetDurationRepository.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_duration/data/BetDurationRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/bet_duration/data/BetDurationRepository;", "api", "Lcom/softlabs/network/api/bet_duration/BetDurationApi;", "(Lcom/softlabs/network/api/bet_duration/BetDurationApi;)V", "saveBetDurationToRemote", "Lcom/softlabs/network/retrofit/ApiResult;", "", "betDurationRequestModel", "Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;", "(Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetDurationRepositoryImpl implements BetDurationRepository {
    public static final int $stable = 8;
    private final BetDurationApi api;

    public BetDurationRepositoryImpl(BetDurationApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.bet_duration.data.BetDurationRepository
    public Object saveBetDurationToRemote(BetDurationRequestModel betDurationRequestModel, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BetDurationRepositoryImpl$saveBetDurationToRemote$2(this, betDurationRequestModel, null), continuation, 3, null);
    }
}
