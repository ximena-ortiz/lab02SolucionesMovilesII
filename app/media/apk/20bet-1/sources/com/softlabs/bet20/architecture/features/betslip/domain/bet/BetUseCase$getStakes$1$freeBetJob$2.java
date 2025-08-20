package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.network.retrofit.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: BetUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$getStakes$1$freeBetJob$2", f = "BetUseCase.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class BetUseCase$getStakes$1$freeBetJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<BetUseCase.Stakes>> $bonusStakes;
    int label;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$getStakes$1$freeBetJob$2(BetUseCase betUseCase, Ref.ObjectRef<List<BetUseCase.Stakes>> objectRef, Continuation<? super BetUseCase$getStakes$1$freeBetJob$2> continuation) {
        super(2, continuation);
        this.this$0 = betUseCase;
        this.$bonusStakes = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BetUseCase$getStakes$1$freeBetJob$2(this.this$0, this.$bonusStakes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetUseCase$getStakes$1$freeBetJob$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List, T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BetRepository betRepository;
        ?? generateBonusStakes;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            betRepository = this.this$0.betRepository;
            this.label = 1;
            obj = betRepository.getActiveFreeBets(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        Ref.ObjectRef<List<BetUseCase.Stakes>> objectRef = this.$bonusStakes;
        generateBonusStakes = this.this$0.generateBonusStakes((ApiResult) obj);
        objectRef.element = generateBonusStakes;
        return Unit.INSTANCE;
    }
}
