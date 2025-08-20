package com.softlabs.bet20.architecture.features.transactionHistory.data;

import com.softlabs.network.api.transactionHistory.TransactionHistoryApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransactionHistoryRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.data.TransactionHistoryRepository$getTransactionHistory$2", f = "TransactionHistoryRepository.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TransactionHistoryRepository$getTransactionHistory$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<TransactionHistoryDataModel>>, Object> {
    final /* synthetic */ String $from;
    final /* synthetic */ int $limit;
    final /* synthetic */ int $page;
    final /* synthetic */ String $till;
    final /* synthetic */ List<String> $type;
    int label;
    final /* synthetic */ TransactionHistoryRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryRepository$getTransactionHistory$2(TransactionHistoryRepository transactionHistoryRepository, int i, String str, String str2, int i2, List<String> list, Continuation<? super TransactionHistoryRepository$getTransactionHistory$2> continuation) {
        super(1, continuation);
        this.this$0 = transactionHistoryRepository;
        this.$page = i;
        this.$from = str;
        this.$till = str2;
        this.$limit = i2;
        this.$type = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TransactionHistoryRepository$getTransactionHistory$2(this.this$0, this.$page, this.$from, this.$till, this.$limit, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<TransactionHistoryDataModel>> continuation) {
        return ((TransactionHistoryRepository$getTransactionHistory$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransactionHistoryApi transactionHistoryApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            transactionHistoryApi = this.this$0.api;
            this.label = 1;
            obj = transactionHistoryApi.getTransactionHistory(this.$page, this.$from, this.$till, this.$limit, this.$type, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
