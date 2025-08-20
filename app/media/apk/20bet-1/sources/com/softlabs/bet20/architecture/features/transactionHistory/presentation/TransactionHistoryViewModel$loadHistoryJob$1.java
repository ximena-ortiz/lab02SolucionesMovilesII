package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransactionHistoryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$loadHistoryJob$1", f = "TransactionHistoryViewModel.kt", i = {}, l = {80, 88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TransactionHistoryViewModel$loadHistoryJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $canceledTransactionId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TransactionHistoryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryViewModel$loadHistoryJob$1(TransactionHistoryViewModel transactionHistoryViewModel, String str, Continuation<? super TransactionHistoryViewModel$loadHistoryJob$1> continuation) {
        super(2, continuation);
        this.this$0 = transactionHistoryViewModel;
        this.$canceledTransactionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransactionHistoryViewModel$loadHistoryJob$1 transactionHistoryViewModel$loadHistoryJob$1 = new TransactionHistoryViewModel$loadHistoryJob$1(this.this$0, this.$canceledTransactionId, continuation);
        transactionHistoryViewModel$loadHistoryJob$1.L$0 = obj;
        return transactionHistoryViewModel$loadHistoryJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransactionHistoryViewModel$loadHistoryJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r0 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8f
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L52
            goto L4b
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r9 = r8.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = r9.getType()     // Catch: java.lang.Throwable -> L52
            java.lang.String r5 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L3b
            r1 = r2
            goto L3f
        L3b:
            java.lang.String r1 = r9.getType()     // Catch: java.lang.Throwable -> L52
        L3f:
            r9.setType(r1)     // Catch: java.lang.Throwable -> L52
            r8.label = r4     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel.access$loadHistory(r9, r8)     // Catch: java.lang.Throwable -> L52
            if (r9 != r0) goto L4b
            return r0
        L4b:
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r9 = (com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel) r9     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> L52
            goto L5d
        L52:
            r9 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        L5d:
            java.lang.String r1 = r8.$canceledTransactionId
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r4 = r8.this$0
            boolean r5 = kotlin.Result.m7710isSuccessimpl(r9)
            if (r5 == 0) goto L90
            r5 = r9
            com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r5 = (com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel) r5
            com.softlabs.core.data.models.ApplicationLanguageData r6 = r4.getApplicationLanguageData()
            java.util.Locale r7 = r4.getLanguageLocale()
            java.util.List r1 = com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.mapToPresentation(r5, r1, r6, r7)
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$loadHistoryJob$1$2$1 r6 = new com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$loadHistoryJob$1$2$1
            r6.<init>(r4, r1, r2)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8.L$0 = r9
            r8.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r8)
            if (r1 != r0) goto L8e
            return r0
        L8e:
            r0 = r9
        L8f:
            r9 = r0
        L90:
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r0 = r8.this$0
            java.lang.Throwable r9 = kotlin.Result.m7706exceptionOrNullimpl(r9)
            if (r9 == 0) goto La3
            androidx.lifecycle.MutableLiveData r0 = com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel.access$get_errorLiveData(r0)
            java.lang.String r9 = r9.getMessage()
            r0.postValue(r9)
        La3:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$loadHistoryJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
