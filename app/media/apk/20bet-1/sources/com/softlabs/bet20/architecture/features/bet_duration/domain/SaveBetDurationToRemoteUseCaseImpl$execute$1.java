package com.softlabs.bet20.architecture.features.bet_duration.domain;

import com.softlabs.network.model.request.bet_duration.BetDurationRequestModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SaveBetDurationToRemoteUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_duration.domain.SaveBetDurationToRemoteUseCaseImpl", f = "SaveBetDurationToRemoteUseCase.kt", i = {}, l = {15}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SaveBetDurationToRemoteUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveBetDurationToRemoteUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveBetDurationToRemoteUseCaseImpl$execute$1(SaveBetDurationToRemoteUseCaseImpl saveBetDurationToRemoteUseCaseImpl, Continuation<? super SaveBetDurationToRemoteUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveBetDurationToRemoteUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((BetDurationRequestModel) null, (Continuation<? super Unit>) this);
    }
}
