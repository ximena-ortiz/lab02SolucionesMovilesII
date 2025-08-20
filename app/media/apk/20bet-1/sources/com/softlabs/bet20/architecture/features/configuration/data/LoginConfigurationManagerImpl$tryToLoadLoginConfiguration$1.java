package com.softlabs.bet20.architecture.features.configuration.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginConfigurationManagerImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl", f = "LoginConfigurationManagerImpl.kt", i = {0, 1}, l = {42, 36}, m = "tryToLoadLoginConfiguration", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginConfigurationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1(LoginConfigurationManagerImpl loginConfigurationManagerImpl, Continuation<? super LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1> continuation) {
        super(continuation);
        this.this$0 = loginConfigurationManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tryToLoadLoginConfiguration(this);
    }
}
