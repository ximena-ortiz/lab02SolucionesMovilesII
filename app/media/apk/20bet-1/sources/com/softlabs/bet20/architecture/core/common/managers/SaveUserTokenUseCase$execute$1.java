package com.softlabs.bet20.architecture.core.common.managers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TokenManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.common.managers.SaveUserTokenUseCase", f = "TokenManager.kt", i = {}, l = {38}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SaveUserTokenUseCase$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveUserTokenUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveUserTokenUseCase$execute$1(SaveUserTokenUseCase saveUserTokenUseCase, Continuation<? super SaveUserTokenUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveUserTokenUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((String) null, (Continuation<? super Unit>) this);
    }
}
