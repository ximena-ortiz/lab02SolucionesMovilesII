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
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$cancelTransaction$1", f = "TransactionHistoryViewModel.kt", i = {}, l = {104, 106, 109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TransactionHistoryViewModel$cancelTransaction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TransactionHistoryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryViewModel$cancelTransaction$1(TransactionHistoryViewModel transactionHistoryViewModel, String str, Continuation<? super TransactionHistoryViewModel$cancelTransaction$1> continuation) {
        super(2, continuation);
        this.this$0 = transactionHistoryViewModel;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransactionHistoryViewModel$cancelTransaction$1 transactionHistoryViewModel$cancelTransaction$1 = new TransactionHistoryViewModel$cancelTransaction$1(this.this$0, this.$id, continuation);
        transactionHistoryViewModel$cancelTransaction$1.L$0 = obj;
        return transactionHistoryViewModel$cancelTransaction$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransactionHistoryViewModel$cancelTransaction$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> La1
            goto L9a
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> La1
            goto L7f
        L22:
            java.lang.Object r1 = r8.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r8.L$0
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r4 = (com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel) r4
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> La1
            goto L4f
        L2e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r9 = r8.this$0
            java.lang.String r1 = r8.$id
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> La1
            com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase r5 = com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel.access$getTransactionHistoryUseCase$p(r9)     // Catch: java.lang.Throwable -> La1
            r8.L$0 = r9     // Catch: java.lang.Throwable -> La1
            r8.L$1 = r1     // Catch: java.lang.Throwable -> La1
            r8.label = r4     // Catch: java.lang.Throwable -> La1
            java.lang.Object r4 = r5.cancelTransaction(r1, r8)     // Catch: java.lang.Throwable -> La1
            if (r4 != r0) goto L4c
            return r0
        L4c:
            r7 = r4
            r4 = r9
            r9 = r7
        L4f:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> La1
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> La1
            r5 = 404(0x194, float:5.66E-43)
            r6 = 0
            if (r9 == r5) goto L82
            r2 = 406(0x196, float:5.69E-43)
            if (r9 == r2) goto L67
            boolean r9 = r4.loadFirstPage(r1)     // Catch: java.lang.Throwable -> La1
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)     // Catch: java.lang.Throwable -> La1
            goto L9c
        L67:
            kotlinx.coroutines.flow.MutableSharedFlow r9 = r4.getErrorMessageFlow()     // Catch: java.lang.Throwable -> La1
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r1 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message     // Catch: java.lang.Throwable -> La1
            java.lang.String r2 = "406"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> La1
            r8.L$0 = r6     // Catch: java.lang.Throwable -> La1
            r8.L$1 = r6     // Catch: java.lang.Throwable -> La1
            r8.label = r3     // Catch: java.lang.Throwable -> La1
            java.lang.Object r9 = r9.emit(r1, r8)     // Catch: java.lang.Throwable -> La1
            if (r9 != r0) goto L7f
            return r0
        L7f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La1
            goto L9c
        L82:
            kotlinx.coroutines.flow.MutableSharedFlow r9 = r4.getErrorMessageFlow()     // Catch: java.lang.Throwable -> La1
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r1 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message     // Catch: java.lang.Throwable -> La1
            java.lang.String r3 = "404"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> La1
            r8.L$0 = r6     // Catch: java.lang.Throwable -> La1
            r8.L$1 = r6     // Catch: java.lang.Throwable -> La1
            r8.label = r2     // Catch: java.lang.Throwable -> La1
            java.lang.Object r9 = r9.emit(r1, r8)     // Catch: java.lang.Throwable -> La1
            if (r9 != r0) goto L9a
            return r0
        L9a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La1
        L9c:
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> La1
            goto Lac
        La1:
            r9 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        Lac:
            com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel r0 = r8.this$0
            java.lang.Throwable r9 = kotlin.Result.m7706exceptionOrNullimpl(r9)
            if (r9 == 0) goto Lbf
            androidx.lifecycle.MutableLiveData r0 = com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel.access$get_errorLiveData(r0)
            java.lang.String r9 = r9.getMessage()
            r0.postValue(r9)
        Lbf:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$cancelTransaction$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
