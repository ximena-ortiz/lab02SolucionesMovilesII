package com.softlabs.bet20.architecture.features.home.domain;

import com.softlabs.bet20.architecture.features.home.domain.domainLocal.BackgroundTimeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: BackgroundTimeManagerImpl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/BackgroundTimeManager;", "", "clearBackgroundStopTime", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBackgroundTimeState", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState;", "setBackgroundStopTime", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface BackgroundTimeManager {
    Object clearBackgroundStopTime(Continuation<? super Unit> continuation);

    Object getBackgroundTimeState(Continuation<? super BackgroundTimeState> continuation);

    Object setBackgroundStopTime(Continuation<? super Unit> continuation);
}
