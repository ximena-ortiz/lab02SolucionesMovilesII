package com.softlabs.bet20.architecture.features.start.splash.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SplashViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel", f = "SplashViewModel.kt", i = {0}, l = {Opcodes.INVOKESTATIC}, m = "updateApp", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SplashViewModel$updateApp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SplashViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel$updateApp$1(SplashViewModel splashViewModel, Continuation<? super SplashViewModel$updateApp$1> continuation) {
        super(continuation);
        this.this$0 = splashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateApp;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateApp = this.this$0.updateApp(this);
        return updateApp;
    }
}
