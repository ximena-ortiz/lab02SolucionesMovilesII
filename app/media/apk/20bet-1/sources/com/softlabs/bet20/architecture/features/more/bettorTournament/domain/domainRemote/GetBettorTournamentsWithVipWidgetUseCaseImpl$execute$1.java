package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote;

import com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetBettorTournamentsWithVipWidgetUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote.GetBettorTournamentsWithVipWidgetUseCaseImpl", f = "GetBettorTournamentsWithVipWidgetUseCaseImpl.kt", i = {0, 0, 1, 1, 1, 2}, l = {30, 42, 48, 50}, m = "execute", n = {"this", "input", "this", "input", "participationInfo", "this"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes6.dex */
public final class GetBettorTournamentsWithVipWidgetUseCaseImpl$execute$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetBettorTournamentsWithVipWidgetUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetBettorTournamentsWithVipWidgetUseCaseImpl$execute$1(GetBettorTournamentsWithVipWidgetUseCaseImpl getBettorTournamentsWithVipWidgetUseCaseImpl, Continuation<? super GetBettorTournamentsWithVipWidgetUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getBettorTournamentsWithVipWidgetUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((ActiveTournamentsResponse) null, (Continuation<? super MoreScreenPresentationState>) this);
    }
}
