package com.softlabs.secure.domain.usecase;

import com.softlabs.secure.domain.usecase.ChangePinCodeDataUseCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChangePinCodeDataUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.secure.domain.usecase.ChangePinCodeDataUseCase", f = "ChangePinCodeDataUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {20, 27, 33}, m = "execute", n = {"this", "input", "secretPassword", "this", "secretPassword", "publicKey", "privateKey"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes6.dex */
public final class ChangePinCodeDataUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChangePinCodeDataUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePinCodeDataUseCase$execute$1(ChangePinCodeDataUseCase changePinCodeDataUseCase, Continuation<? super ChangePinCodeDataUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = changePinCodeDataUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((ChangePinCodeDataUseCase.ChangePinCodeData) null, (Continuation<? super Unit>) this);
    }
}
