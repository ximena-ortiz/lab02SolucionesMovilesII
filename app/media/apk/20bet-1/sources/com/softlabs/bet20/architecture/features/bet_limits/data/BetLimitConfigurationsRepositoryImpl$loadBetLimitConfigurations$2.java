package com.softlabs.bet20.architecture.features.bet_limits.data;

import com.softlabs.network.api.bet_limits.BetLimitsApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.bet_limits.BetLimitConfigurations;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: BetLimitConfigurationsRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/bet_limits/BetLimitConfigurations;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_limits.data.BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2", f = "BetLimitConfigurationsRepository.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<BetLimitConfigurations>>, Object> {
    int label;
    final /* synthetic */ BetLimitConfigurationsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2(BetLimitConfigurationsRepositoryImpl betLimitConfigurationsRepositoryImpl, Continuation<? super BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2> continuation) {
        super(1, continuation);
        this.this$0 = betLimitConfigurationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<BetLimitConfigurations>> continuation) {
        return ((BetLimitConfigurationsRepositoryImpl$loadBetLimitConfigurations$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BetLimitsApi betLimitsApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            betLimitsApi = this.this$0.api;
            this.label = 1;
            obj = betLimitsApi.loadBetLimitConfigurations(this);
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
