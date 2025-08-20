package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: TransactionHistoryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$loadHistoryJob$1$2$1", f = "TransactionHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class TransactionHistoryViewModel$loadHistoryJob$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TransactionHistoryPresentationModel> $presentationData;
    int label;
    final /* synthetic */ TransactionHistoryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryViewModel$loadHistoryJob$1$2$1(TransactionHistoryViewModel transactionHistoryViewModel, List<TransactionHistoryPresentationModel> list, Continuation<? super TransactionHistoryViewModel$loadHistoryJob$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = transactionHistoryViewModel;
        this.$presentationData = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransactionHistoryViewModel$loadHistoryJob$1$2$1(this.this$0, this.$presentationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransactionHistoryViewModel$loadHistoryJob$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getTransactionHistoryLiveData().setValue(this.$presentationData);
        return Unit.INSTANCE;
    }
}
