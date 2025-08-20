package com.softlabs.bet20.architecture.features.start.passwordRecovery.domain;

import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CheckRecoveryTokenUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.CheckRecoveryTokenUseCaseImpl", f = "CheckRecoveryTokenUseCase.kt", i = {}, l = {13}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CheckRecoveryTokenUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckRecoveryTokenUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckRecoveryTokenUseCaseImpl$execute$1(CheckRecoveryTokenUseCaseImpl checkRecoveryTokenUseCaseImpl, Continuation<? super CheckRecoveryTokenUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = checkRecoveryTokenUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super OperationStatus<Unit>>) this);
    }
}
