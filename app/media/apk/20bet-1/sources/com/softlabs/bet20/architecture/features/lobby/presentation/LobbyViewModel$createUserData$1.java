package com.softlabs.bet20.architecture.features.lobby.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel", f = "LobbyViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {254, 255}, m = "createUserData", n = {"this", "$this$update$iv", "prevValue$iv", "this", "$this$update$iv", "prevValue$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class LobbyViewModel$createUserData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LobbyViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel$createUserData$1(LobbyViewModel lobbyViewModel, Continuation<? super LobbyViewModel$createUserData$1> continuation) {
        super(continuation);
        this.this$0 = lobbyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createUserData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createUserData = this.this$0.createUserData(this);
        return createUserData;
    }
}
