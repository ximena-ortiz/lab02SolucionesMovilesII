package com.softlabs.bet20.architecture.features.bet_share.domain.usecase;

import com.softlabs.bet20.architecture.features.bet_share.domain.usecase.MyBetShareLinkUseCase;
import com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MyBetShareLinkUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_share.domain.usecase.MyBetShareLinkUseCase$execute$2", f = "MyBetShareLinkUseCase.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MyBetShareLinkUseCase$execute$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<CouponShareLink>>, Object> {
    final /* synthetic */ MyBetShareLinkUseCase.BetShareArguments $input;
    int label;
    final /* synthetic */ MyBetShareLinkUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBetShareLinkUseCase$execute$2(MyBetShareLinkUseCase myBetShareLinkUseCase, MyBetShareLinkUseCase.BetShareArguments betShareArguments, Continuation<? super MyBetShareLinkUseCase$execute$2> continuation) {
        super(1, continuation);
        this.this$0 = myBetShareLinkUseCase;
        this.$input = betShareArguments;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MyBetShareLinkUseCase$execute$2(this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<CouponShareLink>> continuation) {
        return ((MyBetShareLinkUseCase$execute$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MyBetsRemoteRepository myBetsRemoteRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            myBetsRemoteRepository = this.this$0.myBetsRemoteRepository;
            this.label = 1;
            obj = myBetsRemoteRepository.generateShareLink(this.$input.getBetId(), this);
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
