package com.softlabs.bet20.architecture.features.sport_menu.domain;

import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import com.softlabs.core.data.domain.models.LangAndAttemptsDto;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadSportMenuLineWithAttemptsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLineWithAttemptsUseCaseImpl", f = "LoadSportMenuLineWithAttemptsUseCase.kt", i = {0, 0}, l = {16, 22}, m = "execute", n = {"this", "input"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LoadSportMenuLineWithAttemptsUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadSportMenuLineWithAttemptsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadSportMenuLineWithAttemptsUseCaseImpl$execute$1(LoadSportMenuLineWithAttemptsUseCaseImpl loadSportMenuLineWithAttemptsUseCaseImpl, Continuation<? super LoadSportMenuLineWithAttemptsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadSportMenuLineWithAttemptsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((LangAndAttemptsDto) null, (Continuation<? super OperationStatus<NumberOfSports>>) this);
    }
}
