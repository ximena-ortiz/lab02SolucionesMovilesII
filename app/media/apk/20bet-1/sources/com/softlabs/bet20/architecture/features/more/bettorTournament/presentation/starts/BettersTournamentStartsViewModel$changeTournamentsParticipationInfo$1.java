package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCase;
import com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BettersTournamentStartsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1", f = "BettersTournamentStartsViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TournamentParticipationInfoRequest $participationInfo;
    Object L$0;
    int label;
    final /* synthetic */ BettersTournamentStartsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1(BettersTournamentStartsViewModel bettersTournamentStartsViewModel, TournamentParticipationInfoRequest tournamentParticipationInfoRequest, Continuation<? super BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = bettersTournamentStartsViewModel;
        this.$participationInfo = tournamentParticipationInfoRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1(this.this$0, this.$participationInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BettersTournamentStartsViewModel$changeTournamentsParticipationInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.MutableLiveData] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChangeParticipationUseCase changeParticipationUseCase;
        MutableLiveData<ChangeParticipationState> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<ChangeParticipationState> changeTournamentsParticipationInfoData = this.this$0.getChangeTournamentsParticipationInfoData();
            changeParticipationUseCase = this.this$0.useCaseChangeParticipation;
            this.L$0 = changeTournamentsParticipationInfoData;
            this.label = 1;
            Object execute = changeParticipationUseCase.execute(this.$participationInfo, this);
            if (execute == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData = changeTournamentsParticipationInfoData;
            obj = execute;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.postValue(obj);
        return Unit.INSTANCE;
    }
}
