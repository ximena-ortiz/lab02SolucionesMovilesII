package com.softlabs.bet20.architecture.features.bet_limits.domain;

import com.softlabs.network.model.response.bet_limits.BetLimitItem;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadBetLimitPeriodsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_limits.domain.LoadBetLimitPeriodsUseCaseImpl", f = "LoadBetLimitPeriodsUseCase.kt", i = {}, l = {14}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadBetLimitPeriodsUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadBetLimitPeriodsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadBetLimitPeriodsUseCaseImpl$execute$1(LoadBetLimitPeriodsUseCaseImpl loadBetLimitPeriodsUseCaseImpl, Continuation<? super LoadBetLimitPeriodsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadBetLimitPeriodsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super HashMap<String, List<BetLimitItem>>>) this);
    }
}
