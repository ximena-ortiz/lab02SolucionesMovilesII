package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.features.casino.domain.CasinoCreateSessionUseCase;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.casino.CasinoSessionResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CasinoGameViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/casino/CasinoSessionResponse;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel$startGameSession$1$response$1", f = "CasinoGameViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CasinoGameViewModel$startGameSession$1$response$1 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<CasinoSessionResponse>>, Object> {
    final /* synthetic */ CasinoSessionRequest $gameRequestData;
    int label;
    final /* synthetic */ CasinoGameViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoGameViewModel$startGameSession$1$response$1(CasinoGameViewModel casinoGameViewModel, CasinoSessionRequest casinoSessionRequest, Continuation<? super CasinoGameViewModel$startGameSession$1$response$1> continuation) {
        super(1, continuation);
        this.this$0 = casinoGameViewModel;
        this.$gameRequestData = casinoSessionRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CasinoGameViewModel$startGameSession$1$response$1(this.this$0, this.$gameRequestData, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<CasinoSessionResponse>> continuation) {
        return ((CasinoGameViewModel$startGameSession$1$response$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CasinoCreateSessionUseCase casinoCreateSessionUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            casinoCreateSessionUseCase = this.this$0.createSessionUseCase;
            this.label = 1;
            obj = casinoCreateSessionUseCase.execute(this.$gameRequestData, this);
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
