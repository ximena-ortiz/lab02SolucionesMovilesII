package com.softlabs.bet20.architecture.features.lobby.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel", f = "LobbyViewModel.kt", i = {0}, l = {278}, m = "loadTopPrematchEventsCount", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LobbyViewModel$loadTopPrematchEventsCount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LobbyViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel$loadTopPrematchEventsCount$1(LobbyViewModel lobbyViewModel, Continuation<? super LobbyViewModel$loadTopPrematchEventsCount$1> continuation) {
        super(continuation);
        this.this$0 = lobbyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadTopPrematchEventsCount;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadTopPrematchEventsCount = this.this$0.loadTopPrematchEventsCount(this);
        return loadTopPrematchEventsCount;
    }
}
