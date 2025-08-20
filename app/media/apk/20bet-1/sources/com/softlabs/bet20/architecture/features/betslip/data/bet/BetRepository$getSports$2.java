package com.softlabs.bet20.architecture.features.betslip.data.bet;

import com.softlabs.network.api.coupon.BetService;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.sport_menu.Sports;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/sport_menu/Sports;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository$getSports$2", f = "BetRepository.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetRepository$getSports$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<Sports>>, Object> {
    final /* synthetic */ String $lang;
    int label;
    final /* synthetic */ BetRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetRepository$getSports$2(BetRepository betRepository, String str, Continuation<? super BetRepository$getSports$2> continuation) {
        super(1, continuation);
        this.this$0 = betRepository;
        this.$lang = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BetRepository$getSports$2(this.this$0, this.$lang, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<Sports>> continuation) {
        return ((BetRepository$getSports$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BetService betService;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            betService = this.this$0.service;
            Intrinsics.checkNotNullExpressionValue(betService, "access$getService$p(...)");
            this.label = 1;
            obj = BetService.DefaultImpls.getSports$default(betService, 0, 0, this.$lang, this, 3, null);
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
