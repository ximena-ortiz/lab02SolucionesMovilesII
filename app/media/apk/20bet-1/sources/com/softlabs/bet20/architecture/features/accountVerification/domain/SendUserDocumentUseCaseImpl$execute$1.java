package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData;
import com.softlabs.network.model.response.accountVerification.UserDocument;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SendUserDocumentUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl", f = "SendUserDocumentUseCase.kt", i = {0}, l = {18}, m = "execute", n = {"input"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class SendUserDocumentUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SendUserDocumentUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendUserDocumentUseCaseImpl$execute$1(SendUserDocumentUseCaseImpl sendUserDocumentUseCaseImpl, Continuation<? super SendUserDocumentUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = sendUserDocumentUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((SendDocumentData) null, (Continuation<? super UserDocument>) this);
    }
}
