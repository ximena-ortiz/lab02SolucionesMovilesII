package com.softlabs.bet20.architecture.features.lobby.presentation;

import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$initObservers$4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$initObservers$4$1", f = "LobbyViewModel.kt", i = {0}, l = {Opcodes.D2F}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LobbyViewModel$initObservers$4$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LobbyViewModel$initObservers$4.AnonymousClass1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel$initObservers$4$1$emit$1(LobbyViewModel$initObservers$4.AnonymousClass1 anonymousClass1, Continuation<? super LobbyViewModel$initObservers$4$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit2((String) null, (Continuation<? super Unit>) this);
    }
}
