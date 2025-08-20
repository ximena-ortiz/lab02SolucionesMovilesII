package com.softlabs.bet20.architecture.features.accountVerification.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserUnwatchedDocumentsManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl", f = "UserUnwatchedDocumentsManager.kt", i = {0}, l = {37, 30}, m = "resetUserDocumentsCount", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserUnwatchedDocumentsManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1(UserUnwatchedDocumentsManagerImpl userUnwatchedDocumentsManagerImpl, Continuation<? super UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1> continuation) {
        super(continuation);
        this.this$0 = userUnwatchedDocumentsManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resetUserDocumentsCount(this);
    }
}
