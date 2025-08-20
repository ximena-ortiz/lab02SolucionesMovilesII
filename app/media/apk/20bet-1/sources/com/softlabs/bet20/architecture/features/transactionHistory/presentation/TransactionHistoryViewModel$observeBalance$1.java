package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.userinfo.domain.user.domain.UserBalanceAmount;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransactionHistoryViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.transactionHistory.presentation.TransactionHistoryViewModel$observeBalance$1", f = "TransactionHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TransactionHistoryViewModel$observeBalance$1 extends SuspendLambda implements Function2<UserBalanceAmount, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TransactionHistoryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionHistoryViewModel$observeBalance$1(TransactionHistoryViewModel transactionHistoryViewModel, Continuation<? super TransactionHistoryViewModel$observeBalance$1> continuation) {
        super(2, continuation);
        this.this$0 = transactionHistoryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TransactionHistoryViewModel$observeBalance$1 transactionHistoryViewModel$observeBalance$1 = new TransactionHistoryViewModel$observeBalance$1(this.this$0, continuation);
        transactionHistoryViewModel$observeBalance$1.L$0 = obj;
        return transactionHistoryViewModel$observeBalance$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(UserBalanceAmount userBalanceAmount, Continuation<? super Unit> continuation) {
        return ((TransactionHistoryViewModel$observeBalance$1) create(userBalanceAmount, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserAlreadyLoggedInManager userAlreadyLoggedInManager;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UserBalanceAmount userBalanceAmount = (UserBalanceAmount) this.L$0;
            userAlreadyLoggedInManager = this.this$0.userAlreadyLoggedInManager;
            if (userAlreadyLoggedInManager.isAuth()) {
                mutableLiveData2 = this.this$0._userBalanceLiveData;
                mutableLiveData2.postValue(userBalanceAmount.getBalance());
            } else {
                mutableLiveData = this.this$0._userBalanceLiveData;
                mutableLiveData.postValue(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
