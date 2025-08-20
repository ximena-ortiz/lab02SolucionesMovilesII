package com.softlabs.bet20.architecture.features.market.data;

import com.softlabs.network.api.market.MarketApi;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MarketDescriptionRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/market/data/MarketDescriptionRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/market/data/MarketDescriptionRepository;", "api", "Lcom/softlabs/network/api/market/MarketApi;", "(Lcom/softlabs/network/api/market/MarketApi;)V", "getMarketDescription", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/market/MarketDescription;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketDescriptionRepositoryImpl implements MarketDescriptionRepository {
    public static final int $stable = 8;
    private final MarketApi api;

    public MarketDescriptionRepositoryImpl(MarketApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.market.data.MarketDescriptionRepository
    public Object getMarketDescription(String str, Continuation<? super ApiResult<ItemListResponse<MarketDescription>>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new MarketDescriptionRepositoryImpl$getMarketDescription$2(this, str, null), continuation, 3, null);
    }
}
