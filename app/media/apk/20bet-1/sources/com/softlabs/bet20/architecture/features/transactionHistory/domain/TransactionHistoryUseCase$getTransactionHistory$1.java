package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransactionHistoryUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryUseCase", f = "TransactionHistoryUseCase.kt", i = {0, 0}, l = {36}, m = "getTransactionHistory", n = {"this", "page"}, s = {"L$0", "I$0"})
/* loaded from: classes6.dex */
public final class TransactionHistoryUseCase$getTransactionHistory$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TransactionHistoryUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryUseCase$getTransactionHistory$1(TransactionHistoryUseCase transactionHistoryUseCase, Continuation<? super TransactionHistoryUseCase$getTransactionHistory$1> continuation) {
        super(continuation);
        this.this$0 = transactionHistoryUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTransactionHistory(0, null, this);
    }
}
