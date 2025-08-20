package com.softlabs.userinfo.domain.user.domain.getInfo.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadUserInfoUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl", f = "LoadUserInfoUseCase.kt", i = {0}, l = {57, 64, 70, 76, 91, 93, 103, 109, 115}, m = "loadGetInfo", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LoadUserInfoUseCaseImpl$loadGetInfo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadUserInfoUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadUserInfoUseCaseImpl$loadGetInfo$1(LoadUserInfoUseCaseImpl loadUserInfoUseCaseImpl, Continuation<? super LoadUserInfoUseCaseImpl$loadGetInfo$1> continuation) {
        super(continuation);
        this.this$0 = loadUserInfoUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadGetInfo;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadGetInfo = this.this$0.loadGetInfo(this);
        return loadGetInfo;
    }
}
