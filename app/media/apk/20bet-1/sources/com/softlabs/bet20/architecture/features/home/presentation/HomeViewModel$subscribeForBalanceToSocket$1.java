package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.core.utils.CurrencyUtilKt;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.socket.domain.model.payload.AccountBalanceChangedPayload;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$subscribeForBalanceToSocket$1", f = "HomeViewModel.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$subscribeForBalanceToSocket$1 extends SuspendLambda implements Function2<AccountBalanceChangedPayload, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$subscribeForBalanceToSocket$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$subscribeForBalanceToSocket$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$subscribeForBalanceToSocket$1 homeViewModel$subscribeForBalanceToSocket$1 = new HomeViewModel$subscribeForBalanceToSocket$1(this.this$0, continuation);
        homeViewModel$subscribeForBalanceToSocket$1.L$0 = obj;
        return homeViewModel$subscribeForBalanceToSocket$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AccountBalanceChangedPayload accountBalanceChangedPayload, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$subscribeForBalanceToSocket$1) create(accountBalanceChangedPayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserBalanceAmountManager userBalanceAmountManager;
        AppPrefs appPrefs;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userBalanceAmountManager = this.this$0.userBalanceAmountManager;
            Float boxFloat = Boxing.boxFloat(((AccountBalanceChangedPayload) this.L$0).getAmount());
            appPrefs = this.this$0.appPrefs;
            this.label = 1;
            if (userBalanceAmountManager.save(CurrencyUtilKt.formatAmount(boxFloat, appPrefs.getUserCurrencyCode().get()), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
