package com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation;

import com.softlabs.network.model.response.exchange.ExchangeResponseModel;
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
/* compiled from: ComPointExchangeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel$exchangeData$1", f = "ComPointExchangeViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ComPointExchangeViewModel$exchangeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $amount;
    final /* synthetic */ ExchangeResponseModel $requestExchange;
    final /* synthetic */ String $type;
    final /* synthetic */ long $userId;
    int label;
    final /* synthetic */ ComPointExchangeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComPointExchangeViewModel$exchangeData$1(ComPointExchangeViewModel comPointExchangeViewModel, long j, String str, int i, ExchangeResponseModel exchangeResponseModel, Continuation<? super ComPointExchangeViewModel$exchangeData$1> continuation) {
        super(2, continuation);
        this.this$0 = comPointExchangeViewModel;
        this.$userId = j;
        this.$type = str;
        this.$amount = i;
        this.$requestExchange = exchangeResponseModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComPointExchangeViewModel$exchangeData$1(this.this$0, this.$userId, this.$type, this.$amount, this.$requestExchange, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComPointExchangeViewModel$exchangeData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startExchange;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            startExchange = this.this$0.startExchange(this.$userId, this.$type, this.$amount, this.$requestExchange, this);
            if (startExchange == coroutine_suspended) {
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
