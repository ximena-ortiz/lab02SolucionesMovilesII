package com.softlabs.bet20.architecture.features.timer;

import com.softlabs.bet20.architecture.features.lobby.presentation.utils.TimerFlow;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: LobbyTimerUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase$startTimer$1", f = "LobbyTimerUseCase.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class LobbyTimerUseCase$startTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LobbyTimerUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LobbyTimerUseCase$startTimer$1(LobbyTimerUseCase lobbyTimerUseCase, Continuation<? super LobbyTimerUseCase$startTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = lobbyTimerUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LobbyTimerUseCase$startTimer$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LobbyTimerUseCase$startTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TimerFlow timerFlow = TimerFlow.INSTANCE;
            i = this.this$0.timeTimer;
            final LobbyTimerUseCase lobbyTimerUseCase = this.this$0;
            this.label = 1;
            if (TimerFlow.getTimer$default(timerFlow, 0L, i, new Function2<String, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase$startTimer$1.1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                    invoke(str, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(String timerText, int i3) {
                    Intrinsics.checkNotNullParameter(timerText, "timerText");
                    LobbyTimerUseCase.this.timeTimer = i3;
                    LobbyTimerUseCase.this.getTimerFlow().setValue(timerText);
                }
            }, this, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
