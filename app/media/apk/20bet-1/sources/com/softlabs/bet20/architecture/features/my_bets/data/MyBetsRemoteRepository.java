package com.softlabs.bet20.architecture.features.my_bets.data;

import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.CurrentAmountData;
import com.softlabs.network.model.response.MyBetsResponseDataModel;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
/* compiled from: MyBetsRemoteRepository.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007JG\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J-\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;", "", "generateShareLink", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", MyBetsFragment.ARG_BET_ID, "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyBets", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/MyBetsResponseDataModel;", "page", "", "from", "till", "limit", "status", "", "lang", "(IIIILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitCashout", "Lretrofit2/Response;", "currentAmountData", "Lcom/softlabs/network/model/response/CurrentAmountData;", "(JLcom/softlabs/network/model/response/CurrentAmountData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface MyBetsRemoteRepository {
    Object generateShareLink(long j, Continuation<? super BaseApiResponse<CouponShareLink>> continuation);

    Object getMyBets(int i, int i2, int i3, int i4, String str, String str2, Continuation<? super ApiResult<MyBetsResponseDataModel>> continuation);

    Object submitCashout(long j, CurrentAmountData currentAmountData, Continuation<? super Response<BaseApiResponse<Object>>> continuation);
}
