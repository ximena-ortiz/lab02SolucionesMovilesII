package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadLatrobetSessionIdUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCaseImpl", f = "LoadLatrobetSessionIdUseCase.kt", i = {}, l = {15}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadLatrobetSessionIdUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadLatrobetSessionIdUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadLatrobetSessionIdUseCaseImpl$execute$1(LoadLatrobetSessionIdUseCaseImpl loadLatrobetSessionIdUseCaseImpl, Continuation<? super LoadLatrobetSessionIdUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadLatrobetSessionIdUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super OperationStatus<String>>) this);
    }
}
