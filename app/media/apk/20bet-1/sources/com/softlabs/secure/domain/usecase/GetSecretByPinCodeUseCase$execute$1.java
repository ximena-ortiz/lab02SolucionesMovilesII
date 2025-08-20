package com.softlabs.secure.domain.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetSecretByPinCodeUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.secure.domain.usecase.GetSecretByPinCodeUseCase", f = "GetSecretByPinCodeUseCase.kt", i = {0}, l = {31}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class GetSecretByPinCodeUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetSecretByPinCodeUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetSecretByPinCodeUseCase$execute$1(GetSecretByPinCodeUseCase getSecretByPinCodeUseCase, Continuation<? super GetSecretByPinCodeUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getSecretByPinCodeUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((String) null, (Continuation<? super String>) this);
    }
}
