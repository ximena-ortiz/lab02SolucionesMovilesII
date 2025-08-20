package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentsData;
import com.softlabs.network.model.response.accountVerification.UserDocuments;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SendUserMultiDocumentUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserMultiDocumentUseCaseImpl", f = "SendUserMultiDocumentUseCase.kt", i = {0}, l = {18}, m = "execute", n = {"input"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class SendUserMultiDocumentUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SendUserMultiDocumentUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendUserMultiDocumentUseCaseImpl$execute$1(SendUserMultiDocumentUseCaseImpl sendUserMultiDocumentUseCaseImpl, Continuation<? super SendUserMultiDocumentUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = sendUserMultiDocumentUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((SendDocumentsData) null, (Continuation<? super UserDocuments>) this);
    }
}
