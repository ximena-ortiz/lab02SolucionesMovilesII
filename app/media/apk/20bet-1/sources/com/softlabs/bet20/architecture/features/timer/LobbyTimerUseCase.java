package com.softlabs.bet20.architecture.features.timer;

import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: LobbyTimerUseCase.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;", "", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "(Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;)V", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "timeTimer", "", "timerFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getTimerFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "timerJob", "Lkotlinx/coroutines/Job;", "pauseTimer", "", "resetTimer", "startTimer", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LobbyTimerUseCase {
    public static final int $stable = 8;
    private final RootCoroutineScope coroutineScope;
    private int timeTimer;
    private final MutableStateFlow<String> timerFlow;
    private Job timerJob;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;

    public LobbyTimerUseCase(UserAlreadyLoggedInManager userAlreadyLoggedInManager) {
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        Intrinsics.checkNotNullExpressionValue("LobbyTimerUseCase", "getSimpleName(...)");
        this.coroutineScope = new RootCoroutineScope("LobbyTimerUseCase", null, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase$coroutineScope$1
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }
        });
        this.timerFlow = StateFlowKt.MutableStateFlow("");
    }

    public final MutableStateFlow<String> getTimerFlow() {
        return this.timerFlow;
    }

    public final void startTimer() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void resetTimer() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timeTimer = 0;
        this.timerFlow.setValue("");
    }

    public final void pauseTimer() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
