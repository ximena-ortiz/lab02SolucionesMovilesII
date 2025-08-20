package com.softlabs.bet20.architecture.features.forecast.presentation;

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
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$observeBalance$1", f = "ForecastViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ForecastViewModel$observeBalance$1 extends SuspendLambda implements Function2<UserBalanceAmount, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$observeBalance$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$observeBalance$1> continuation) {
        super(2, continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForecastViewModel$observeBalance$1 forecastViewModel$observeBalance$1 = new ForecastViewModel$observeBalance$1(this.this$0, continuation);
        forecastViewModel$observeBalance$1.L$0 = obj;
        return forecastViewModel$observeBalance$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(UserBalanceAmount userBalanceAmount, Continuation<? super Unit> continuation) {
        return ((ForecastViewModel$observeBalance$1) create(userBalanceAmount, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserAlreadyLoggedInManager userAlreadyLoggedInManager;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UserBalanceAmount userBalanceAmount = (UserBalanceAmount) this.L$0;
            userAlreadyLoggedInManager = this.this$0.userAlreadyLoggedInManager;
            if (userAlreadyLoggedInManager.isAuth()) {
                this.this$0.getUserBalanceLiveData().postValue(userBalanceAmount.getBalance());
            } else {
                this.this$0.getUserBalanceLiveData().postValue(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
