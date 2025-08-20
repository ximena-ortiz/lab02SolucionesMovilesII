package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueDomainModel;
import com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueUseCase;
import com.softlabs.bet20.architecture.features.fullLeague.domain.LeagueStaticDataDomainModel;
import com.softlabs.bet20.architecture.features.fullLeague.domain.OutrightDomainState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullLeagueViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueViewModel$firstInit$1", f = "FullLeagueViewModel.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullLeagueViewModel$firstInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FullLeagueViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueViewModel$firstInit$1(FullLeagueViewModel fullLeagueViewModel, Continuation<? super FullLeagueViewModel$firstInit$1> continuation) {
        super(2, continuation);
        this.this$0 = fullLeagueViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullLeagueViewModel$firstInit$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullLeagueViewModel$firstInit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FullLeagueUseCase fullLeagueUseCase;
        FullLeagueUseCase fullLeagueUseCase2;
        LeagueStaticDataDomainModel leagueStaticData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fullLeagueUseCase = this.this$0.fullLeagueUseCase;
            this.label = 1;
            if (fullLeagueUseCase.getOutright(this.this$0.getLeagueId(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.isFirstTimeSubscribed = false;
        fullLeagueUseCase2 = this.this$0.fullLeagueUseCase;
        OutrightDomainState value = fullLeagueUseCase2.getOutrightFlow().getValue();
        FullLeagueViewModel fullLeagueViewModel = this.this$0;
        OutrightDomainState outrightDomainState = value;
        if (outrightDomainState instanceof OutrightDomainState.Success) {
            long outrightId = fullLeagueViewModel.getOutrightId();
            FullLeagueDomainModel fullLeagueDomainModel = ((OutrightDomainState.Success) outrightDomainState).getFullLeagueDomainModel();
            fullLeagueViewModel.subscribeOnOutright(outrightId, (fullLeagueDomainModel == null || (leagueStaticData = fullLeagueDomainModel.getLeagueStaticData()) == null) ? null : Boxing.boxInt(leagueStaticData.getEventType()));
        }
        return Unit.INSTANCE;
    }
}
