package com.softlabs.bet20.architecture.features.timer.gamblingTimer;

import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
/* compiled from: GamblingTimerManager.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\r\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManagerImpl;", "Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManager;", "()V", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "timeTimer", "", "timerJob", "Lkotlinx/coroutines/Job;", "cancelTimer", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetTimer", "startTimer", "action", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GamblingTimerManagerImpl implements GamblingTimerManager {
    private static final int HOUR = 3600;
    private final RootCoroutineScope coroutineScope;
    private int timeTimer;
    private Job timerJob;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public GamblingTimerManagerImpl() {
        Intrinsics.checkNotNullExpressionValue("GamblingTimerManagerImpl", "getSimpleName(...)");
        this.coroutineScope = new RootCoroutineScope("GamblingTimerManagerImpl", null, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManagerImpl$coroutineScope$1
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
    }

    @Override // com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManager
    public Object startTimer(Function0<Unit> function0, Continuation<? super Unit> continuation) {
        Job launch$default;
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new GamblingTimerManagerImpl$startTimer$2(this, function0, null), 3, null);
        this.timerJob = launch$default;
        return Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManager
    public Object resetTimer(Continuation<? super Unit> continuation) {
        this.timeTimer = 0;
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManager
    public Object cancelTimer(Continuation<? super Unit> continuation) {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: GamblingTimerManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManagerImpl$Companion;", "", "()V", "HOUR", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
