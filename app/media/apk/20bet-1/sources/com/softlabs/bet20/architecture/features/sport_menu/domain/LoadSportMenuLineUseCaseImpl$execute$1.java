package com.softlabs.bet20.architecture.features.sport_menu.domain;

import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadSportMenuLineUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLineUseCaseImpl", f = "LoadSportMenuLineUseCase.kt", i = {}, l = {16}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoadSportMenuLineUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadSportMenuLineUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadSportMenuLineUseCaseImpl$execute$1(LoadSportMenuLineUseCaseImpl loadSportMenuLineUseCaseImpl, Continuation<? super LoadSportMenuLineUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadSportMenuLineUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super OperationStatus<NumberOfSports>>) this);
    }
}
