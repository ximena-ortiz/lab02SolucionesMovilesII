package com.softlabs.network.api.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.network.api.auth.AuthRepositoryImpl", f = "AuthRepository.kt", i = {}, l = {79}, m = "checkPinCode", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AuthRepositoryImpl$checkPinCode$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthRepositoryImpl$checkPinCode$1(AuthRepositoryImpl authRepositoryImpl, Continuation<? super AuthRepositoryImpl$checkPinCode$1> continuation) {
        super(continuation);
        this.this$0 = authRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.checkPinCode(null, null, this);
    }
}
