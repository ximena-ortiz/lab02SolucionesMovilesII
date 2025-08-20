package com.softlabs.bet20.architecture.features.accountVerification.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResetUserUnwatchedDocumentsCountUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl", f = "ResetUserUnwatchedDocumentsCountUseCase.kt", i = {}, l = {12}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResetUserUnwatchedDocumentsCountUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1(ResetUserUnwatchedDocumentsCountUseCaseImpl resetUserUnwatchedDocumentsCountUseCaseImpl, Continuation<? super ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = resetUserUnwatchedDocumentsCountUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
