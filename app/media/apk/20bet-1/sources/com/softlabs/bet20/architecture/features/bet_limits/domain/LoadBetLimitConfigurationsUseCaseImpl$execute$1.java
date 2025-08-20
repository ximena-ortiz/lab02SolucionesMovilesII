package com.softlabs.bet20.architecture.features.bet_limits.domain;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadBetLimitConfigurationsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_limits.domain.LoadBetLimitConfigurationsUseCaseImpl", f = "LoadBetLimitConfigurationsUseCase.kt", i = {}, l = {11}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadBetLimitConfigurationsUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadBetLimitConfigurationsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadBetLimitConfigurationsUseCaseImpl$execute$1(LoadBetLimitConfigurationsUseCaseImpl loadBetLimitConfigurationsUseCaseImpl, Continuation<? super LoadBetLimitConfigurationsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadBetLimitConfigurationsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super HashMap<String, Boolean>>) this);
    }
}
