package com.softlabs.bet20.architecture.features.configuration.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadConfigurationUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCaseImpl", f = "LoadConfigurationUseCase.kt", i = {0, 1}, l = {18, 19, 21, 25}, m = "execute", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class LoadConfigurationUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadConfigurationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadConfigurationUseCaseImpl$execute$1(LoadConfigurationUseCaseImpl loadConfigurationUseCaseImpl, Continuation<? super LoadConfigurationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadConfigurationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
