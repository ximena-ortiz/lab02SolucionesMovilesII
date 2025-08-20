package com.softlabs.bet20.architecture.features.my_bets.data;

import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.network.api.myBets.MyBetsApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.CurrentAmountData;
import com.softlabs.network.model.response.GenerateShareLinkData;
import com.softlabs.network.model.response.MyBetsResponseDataModel;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;
/* compiled from: MyBetsRemoteRepository.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J-\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00060\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;", "api", "Lcom/softlabs/network/api/myBets/MyBetsApi;", "(Lcom/softlabs/network/api/myBets/MyBetsApi;)V", "generateShareLink", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", MyBetsFragment.ARG_BET_ID, "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyBets", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/MyBetsResponseDataModel;", "page", "", "from", "till", "limit", "status", "", "lang", "(IIIILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitCashout", "Lretrofit2/Response;", "", "currentAmountData", "Lcom/softlabs/network/model/response/CurrentAmountData;", "(JLcom/softlabs/network/model/response/CurrentAmountData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsRepositoryImpl implements MyBetsRemoteRepository {
    public static final int $stable = 8;
    private final MyBetsApi api;

    public MyBetsRepositoryImpl(MyBetsApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository
    public Object getMyBets(int i, int i2, int i3, int i4, String str, String str2, Continuation<? super ApiResult<MyBetsResponseDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new MyBetsRepositoryImpl$getMyBets$2(this, i, i2, i3, i4, str, str2, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository
    public Object submitCashout(long j, CurrentAmountData currentAmountData, Continuation<? super Response<BaseApiResponse<Object>>> continuation) {
        return this.api.submitCashout(j, currentAmountData, continuation);
    }

    @Override // com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository
    public Object generateShareLink(long j, Continuation<? super BaseApiResponse<CouponShareLink>> continuation) {
        return this.api.generateShareLink(new GenerateShareLinkData(j), continuation);
    }
}
