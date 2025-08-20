package com.softlabs.bet20.architecture.features.pay_session;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.bet20.architecture.features.web.domain.PaymentSessionStatus;
import com.softlabs.bet20.architecture.features.web.domain.WebContentUseCase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaySessionLoaderViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.pay_session.PaySessionLoaderViewModel$getCashInfo$1", f = "PaySessionLoaderViewModel.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PaySessionLoaderViewModel$getCashInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CashType $paymentType;
    Object L$0;
    int label;
    final /* synthetic */ PaySessionLoaderViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaySessionLoaderViewModel$getCashInfo$1(PaySessionLoaderViewModel paySessionLoaderViewModel, CashType cashType, Continuation<? super PaySessionLoaderViewModel$getCashInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = paySessionLoaderViewModel;
        this.$paymentType = cashType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaySessionLoaderViewModel$getCashInfo$1(this.this$0, this.$paymentType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaySessionLoaderViewModel$getCashInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.MutableLiveData] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebContentUseCase webContentUseCase;
        MutableLiveData<PaymentSessionStatus> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<PaymentSessionStatus> cashUrlLiveData = this.this$0.getCashUrlLiveData();
            webContentUseCase = this.this$0.webContentUseCase;
            this.L$0 = cashUrlLiveData;
            this.label = 1;
            Object cashInfo = webContentUseCase.getCashInfo(this.$paymentType, this);
            if (cashInfo == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData = cashUrlLiveData;
            obj = cashInfo;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.postValue(obj);
        return Unit.INSTANCE;
    }
}
