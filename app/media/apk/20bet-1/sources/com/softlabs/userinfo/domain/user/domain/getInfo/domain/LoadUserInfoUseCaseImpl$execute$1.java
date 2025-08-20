package com.softlabs.userinfo.domain.user.domain.getInfo.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadUserInfoUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl", f = "LoadUserInfoUseCase.kt", i = {0, 1, 1}, l = {Opcodes.DCMPL, Opcodes.D2F, Opcodes.I2S}, m = "execute", n = {"this", "this", "countries"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LoadUserInfoUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadUserInfoUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadUserInfoUseCaseImpl$execute$1(LoadUserInfoUseCaseImpl loadUserInfoUseCaseImpl, Continuation<? super LoadUserInfoUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadUserInfoUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
