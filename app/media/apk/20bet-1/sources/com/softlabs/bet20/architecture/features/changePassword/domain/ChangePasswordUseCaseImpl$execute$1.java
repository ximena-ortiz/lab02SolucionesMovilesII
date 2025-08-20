package com.softlabs.bet20.architecture.features.changePassword.domain;

import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.request.changePassword.ChangePasswordRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChangePasswordUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl", f = "ChangePasswordUseCaseImpl.kt", i = {0, 0}, l = {24}, m = "execute", n = {"this", "input"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class ChangePasswordUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChangePasswordUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePasswordUseCaseImpl$execute$1(ChangePasswordUseCaseImpl changePasswordUseCaseImpl, Continuation<? super ChangePasswordUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = changePasswordUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((ChangePasswordRequest) null, (Continuation<? super OperationStatus<Unit>>) this);
    }
}
