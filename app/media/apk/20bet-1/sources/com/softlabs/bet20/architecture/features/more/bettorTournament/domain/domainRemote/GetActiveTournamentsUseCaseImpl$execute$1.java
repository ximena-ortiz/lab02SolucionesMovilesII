package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote;

import com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetActiveTournamentsUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote.GetActiveTournamentsUseCaseImpl", f = "GetActiveTournamentsUseCaseImpl.kt", i = {}, l = {16}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GetActiveTournamentsUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetActiveTournamentsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetActiveTournamentsUseCaseImpl$execute$1(GetActiveTournamentsUseCaseImpl getActiveTournamentsUseCaseImpl, Continuation<? super GetActiveTournamentsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getActiveTournamentsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super MoreScreenPresentationState>) this);
    }
}
