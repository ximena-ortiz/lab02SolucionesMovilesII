package com.softlabs.bet20.architecture.features.timer.gamblingTimer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
/* compiled from: GamblingTimerManager.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J#\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManager;", "", "cancelTimer", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetTimer", "startTimer", "action", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface GamblingTimerManager {
    Object cancelTimer(Continuation<? super Unit> continuation);

    Object resetTimer(Continuation<? super Unit> continuation);

    Object startTimer(Function0<Unit> function0, Continuation<? super Unit> continuation);

    /* compiled from: GamblingTimerManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object startTimer$default(GamblingTimerManager gamblingTimerManager, Function0 function0, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    function0 = null;
                }
                return gamblingTimerManager.startTimer(function0, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTimer");
        }
    }
}
