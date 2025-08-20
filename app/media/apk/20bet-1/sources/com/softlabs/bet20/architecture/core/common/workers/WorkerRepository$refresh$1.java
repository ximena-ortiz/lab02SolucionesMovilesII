package com.softlabs.bet20.architecture.core.common.workers;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WorkerRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.common.workers.WorkerRepository", f = "WorkerRepository.kt", i = {}, l = {12}, m = "refresh", n = {}, s = {})
/* loaded from: classes5.dex */
public final class WorkerRepository$refresh$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WorkerRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerRepository$refresh$1(WorkerRepository workerRepository, Continuation<? super WorkerRepository$refresh$1> continuation) {
        super(continuation);
        this.this$0 = workerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refresh(null, this);
    }
}
