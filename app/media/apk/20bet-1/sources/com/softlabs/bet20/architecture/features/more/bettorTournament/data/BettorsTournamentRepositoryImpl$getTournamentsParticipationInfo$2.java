package com.softlabs.bet20.architecture.features.more.bettorTournament.data;

import com.softlabs.network.api.bettorTournaments.BettorsTournamentApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.bettorTournaments.TournamentParticipationInfoResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: BettorsTournamentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2", f = "BettorsTournamentRepositoryImpl.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<List<? extends TournamentParticipationInfoResponse>>>, Object> {
    int label;
    final /* synthetic */ BettorsTournamentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2(BettorsTournamentRepositoryImpl bettorsTournamentRepositoryImpl, Continuation<? super BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2> continuation) {
        super(1, continuation);
        this.this$0 = bettorsTournamentRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BaseApiResponse<List<? extends TournamentParticipationInfoResponse>>> continuation) {
        return invoke2((Continuation<? super BaseApiResponse<List<TournamentParticipationInfoResponse>>>) continuation);
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super BaseApiResponse<List<TournamentParticipationInfoResponse>>> continuation) {
        return ((BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BettorsTournamentApi bettorsTournamentApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            bettorsTournamentApi = this.this$0.api;
            this.label = 1;
            obj = BettorsTournamentApi.DefaultImpls.getTournamentsParticipationInfo$default(bettorsTournamentApi, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
