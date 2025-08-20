package com.softlabs.bet20.architecture.features.start.passwordRecovery.domain;

import com.softlabs.bet20.architecture.features.start.passwordRecovery.data.SendResetLinkRequest;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SendResetLinkUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.SendResetLinkUseCaseImpl", f = "SendResetLinkUseCase.kt", i = {}, l = {14}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SendResetLinkUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SendResetLinkUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendResetLinkUseCaseImpl$execute$1(SendResetLinkUseCaseImpl sendResetLinkUseCaseImpl, Continuation<? super SendResetLinkUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = sendResetLinkUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((SendResetLinkRequest) null, (Continuation<? super OperationStatus<Unit>>) this);
    }
}
