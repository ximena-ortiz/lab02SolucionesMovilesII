package com.softlabs.bet20.architecture.features.preMatch.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PreMatchUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase", f = "PreMatchUseCase.kt", i = {0}, l = {Opcodes.GOTO}, m = "getOutrights", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PreMatchUseCase$getOutrights$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PreMatchUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreMatchUseCase$getOutrights$1(PreMatchUseCase preMatchUseCase, Continuation<? super PreMatchUseCase$getOutrights$1> continuation) {
        super(continuation);
        this.this$0 = preMatchUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getOutrights(this);
    }
}
