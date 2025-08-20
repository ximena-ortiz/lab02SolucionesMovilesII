package com.softlabs.bet20.architecture.features.start.verification.domain;

import com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SendVerificationUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl", f = "SendVerificationUseCaseImpl.kt", i = {}, l = {21}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SendVerificationUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SendVerificationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendVerificationUseCaseImpl$execute$1(SendVerificationUseCaseImpl sendVerificationUseCaseImpl, Continuation<? super SendVerificationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = sendVerificationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((SendVerificationUseCaseImpl.VerificationModel) null, (Continuation<? super Unit>) this);
    }
}
