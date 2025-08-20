package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadUserUnwatchedDocumentsCountUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserUnwatchedDocumentsCountUseCaseImpl", f = "LoadUserUnwatchedDocumentsCountUseCase.kt", i = {}, l = {20}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadUserUnwatchedDocumentsCountUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadUserUnwatchedDocumentsCountUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadUserUnwatchedDocumentsCountUseCaseImpl$execute$1(LoadUserUnwatchedDocumentsCountUseCaseImpl loadUserUnwatchedDocumentsCountUseCaseImpl, Continuation<? super LoadUserUnwatchedDocumentsCountUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadUserUnwatchedDocumentsCountUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super UserUnwatchedDocument>) this);
    }
}
