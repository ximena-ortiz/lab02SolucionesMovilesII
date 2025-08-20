package com.softlabs.bet20.architecture.features.lobby.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyLoaderManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl", f = "LobbyLoaderManager.kt", i = {0}, l = {38}, m = "loadSportMenuLineWithAttempts", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LobbyLoaderManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1(LobbyLoaderManagerImpl lobbyLoaderManagerImpl, Continuation<? super LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1> continuation) {
        super(continuation);
        this.this$0 = lobbyLoaderManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadSportMenuLineWithAttempts(this);
    }
}
