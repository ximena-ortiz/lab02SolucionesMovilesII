package com.softlabs.network.api.transactionHistory;

import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.DefaultApiResponse;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: TransactionHistoryApi.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006JQ\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/api/transactionHistory/TransactionHistoryApi;", "", "cancelTransaction", "Lcom/softlabs/network/model/response/DefaultApiResponse;", "transactionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "page", "", "from", "till", "limit", "type", "", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface TransactionHistoryApi {
    @POST("v2/user/payment/cancel/{id}")
    Object cancelTransaction(@Path("id") String str, Continuation<? super DefaultApiResponse> continuation);

    @GET("v2/payment/history")
    Object getTransactionHistory(@Query("page") int i, @Query("from") String str, @Query("till") String str2, @Query("limit") int i2, @Query("type[]") List<String> list, Continuation<? super BaseApiResponse<TransactionHistoryDataModel>> continuation);
}
