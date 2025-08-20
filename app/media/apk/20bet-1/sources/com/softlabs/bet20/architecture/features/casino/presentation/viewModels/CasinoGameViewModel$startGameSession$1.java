package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.response.casino.CasinoSessionResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: CasinoGameViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel$startGameSession$1", f = "CasinoGameViewModel.kt", i = {}, l = {57, 59, 64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class CasinoGameViewModel$startGameSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CasinoSessionRequest $gameRequestData;
    int label;
    final /* synthetic */ CasinoGameViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoGameViewModel$startGameSession$1(CasinoGameViewModel casinoGameViewModel, CasinoSessionRequest casinoSessionRequest, Continuation<? super CasinoGameViewModel$startGameSession$1> continuation) {
        super(2, continuation);
        this.this$0 = casinoGameViewModel;
        this.$gameRequestData = casinoSessionRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CasinoGameViewModel$startGameSession$1(this.this$0, this.$gameRequestData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasinoGameViewModel$startGameSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = UtilsKt.handleRequest$default(false, null, new CasinoGameViewModel$startGameSession$1$response$1(this.this$0, this.$gameRequestData, null), this, 3, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Error) {
            this.label = 2;
            if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(((ApiResult.Error) apiResult).getMessage()), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (apiResult instanceof ApiResult.Success) {
            String gameLaunchUrl = ((CasinoSessionResponse) ((ApiResult.Success) apiResult).getValue()).getGameLaunchUrl();
            String str = gameLaunchUrl;
            if (str != null && str.length() != 0) {
                z = false;
            }
            if (z) {
                this.label = 3;
                if (this.this$0.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message("500"), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.getGameUrlMobile().postValue(gameLaunchUrl);
            }
        }
        return Unit.INSTANCE;
    }
}
