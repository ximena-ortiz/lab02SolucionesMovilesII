package com.softlabs.bet20.architecture.features.transactionHistory.data;

import com.softlabs.network.api.transactionHistory.TransactionHistoryApi;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
/* compiled from: TransactionHistoryRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJI\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/data/TransactionHistoryRepository;", "Lorg/koin/core/component/KoinComponent;", "api", "Lcom/softlabs/network/api/transactionHistory/TransactionHistoryApi;", "(Lcom/softlabs/network/api/transactionHistory/TransactionHistoryApi;)V", "cancelTransaction", "", "transactionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "page", "from", "till", "limit", "type", "", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryRepository implements KoinComponent {
    public static final int $stable = 8;
    private final TransactionHistoryApi api;

    public TransactionHistoryRepository(TransactionHistoryApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final Object getTransactionHistory(int i, String str, String str2, int i2, List<String> list, Continuation<? super ApiResult<TransactionHistoryDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new TransactionHistoryRepository$getTransactionHistory$2(this, i, str, str2, i2, list, null), continuation, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cancelTransaction(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$cancelTransaction$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$cancelTransaction$1 r0 = (com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$cancelTransaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$cancelTransaction$1 r0 = new com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$cancelTransaction$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.network.api.transactionHistory.TransactionHistoryApi r6 = r4.api
            r0.label = r3
            java.lang.Object r6 = r6.cancelTransaction(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            com.softlabs.network.model.response.DefaultApiResponse r6 = (com.softlabs.network.model.response.DefaultApiResponse) r6
            int r5 = r6.getCode()
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository.cancelTransaction(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
