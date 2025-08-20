package com.softlabs.bet20.architecture.features.start.splash.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SplashUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase", f = "SplashUseCase.kt", i = {0}, l = {23}, m = "confirmToken", n = {"emptyListIsNotError$iv"}, s = {"I$0"})
/* loaded from: classes6.dex */
public final class SplashUseCase$confirmToken$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SplashUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashUseCase$confirmToken$1(SplashUseCase splashUseCase, Continuation<? super SplashUseCase$confirmToken$1> continuation) {
        super(continuation);
        this.this$0 = splashUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.confirmToken(null, this);
    }
}
