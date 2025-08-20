package com.softlabs.secure.domain.usecase;

import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.secure.domain.usecase.AuthBySignUseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthBySignUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.secure.domain.usecase.AuthBySignUseCase", f = "AuthBySignUseCase.kt", i = {0, 0}, l = {27, 37}, m = "execute", n = {"this", "input"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class AuthBySignUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthBySignUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthBySignUseCase$execute$1(AuthBySignUseCase authBySignUseCase, Continuation<? super AuthBySignUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = authBySignUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((AuthBySignUseCase.AuthBySignData) null, (Continuation<? super ApiResult<AuthResponse>>) this);
    }
}
