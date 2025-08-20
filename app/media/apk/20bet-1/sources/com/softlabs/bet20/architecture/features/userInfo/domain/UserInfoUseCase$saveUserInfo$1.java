package com.softlabs.bet20.architecture.features.userInfo.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserInfoUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase", f = "UserInfoUseCase.kt", i = {0, 0}, l = {101}, m = "saveUserInfo", n = {"this", "$this$saveUserInfo_u24lambda_u240"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class UserInfoUseCase$saveUserInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserInfoUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoUseCase$saveUserInfo$1(UserInfoUseCase userInfoUseCase, Continuation<? super UserInfoUseCase$saveUserInfo$1> continuation) {
        super(continuation);
        this.this$0 = userInfoUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveUserInfo(null, this);
    }
}
