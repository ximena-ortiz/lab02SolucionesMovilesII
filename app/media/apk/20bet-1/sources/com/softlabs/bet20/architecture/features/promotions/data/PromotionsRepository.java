package com.softlabs.bet20.architecture.features.promotions.data;

import com.softlabs.network.model.response.promotions.PromotionData;
import com.softlabs.network.retrofit.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: PromotionRepository.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/data/PromotionsRepository;", "", "getPromotionList", "Lcom/softlabs/network/retrofit/ApiResult;", "", "Lcom/softlabs/network/model/response/promotions/PromotionData;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PromotionsRepository {
    Object getPromotionList(String str, Continuation<? super ApiResult<? extends List<PromotionData>>> continuation);
}
