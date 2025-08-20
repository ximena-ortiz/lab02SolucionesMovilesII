package com.softlabs.secure.domain.usecase;

import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetUserSessionByPinCodeUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.secure.domain.usecase.GetUserSessionByPinCodeUseCase", f = "GetUserSessionByPinCodeUseCase.kt", i = {0}, l = {15, 16}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class GetUserSessionByPinCodeUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetUserSessionByPinCodeUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserSessionByPinCodeUseCase$execute$1(GetUserSessionByPinCodeUseCase getUserSessionByPinCodeUseCase, Continuation<? super GetUserSessionByPinCodeUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getUserSessionByPinCodeUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((GetUserSessionByPinCodeUseCase.GetUserSessionData) null, (Continuation<? super ApiResult<AuthResponse>>) this);
    }
}
