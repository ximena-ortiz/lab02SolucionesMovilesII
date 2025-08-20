package com.softlabs.bet20.architecture.features.start.passwordRecovery.domain;

import com.softlabs.bet20.architecture.features.start.passwordRecovery.data.ResetPasswordRequest;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PasswordRecoveryUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.PasswordRecoveryUseCaseImpl", f = "PasswordRecoveryUseCase.kt", i = {}, l = {14}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PasswordRecoveryUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PasswordRecoveryUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryUseCaseImpl$execute$1(PasswordRecoveryUseCaseImpl passwordRecoveryUseCaseImpl, Continuation<? super PasswordRecoveryUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = passwordRecoveryUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((ResetPasswordRequest) null, (Continuation<? super OperationStatus<Unit>>) this);
    }
}
