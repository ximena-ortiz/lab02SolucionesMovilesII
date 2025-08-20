package com.softlabs.bet20.architecture.features.lobby.presentation;

import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase;
import com.softlabs.bet20.architecture.features.preMatch.domain.data.TopLeagueDomainModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.TopLeaguePresentationModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$initObservers$5", f = "LobbyViewModel.kt", i = {}, l = {Opcodes.DCMPL, Opcodes.DCMPL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LobbyViewModel$initObservers$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LobbyViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel$initObservers$5(LobbyViewModel lobbyViewModel, Continuation<? super LobbyViewModel$initObservers$5> continuation) {
        super(2, continuation);
        this.this$0 = lobbyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LobbyViewModel$initObservers$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LobbyViewModel$initObservers$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreMatchUseCase preMatchUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            preMatchUseCase = this.this$0.sportExUseCase;
            this.label = 1;
            obj = FlowKt.stateIn(preMatchUseCase.getTopLeagueFlow(), ViewModelKt.getViewModelScope(this.this$0), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        } else {
            ResultKt.throwOnFailure(obj);
        }
        final LobbyViewModel lobbyViewModel = this.this$0;
        this.label = 2;
        if (((StateFlow) obj).collect(new FlowCollector<TopLeagueDomainModel>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$initObservers$5.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(TopLeagueDomainModel topLeagueDomainModel, Continuation continuation) {
                return emit2(topLeagueDomainModel, (Continuation<? super Unit>) continuation);
            }

            /* renamed from: emit  reason: avoid collision after fix types in other method */
            public final Object emit2(TopLeagueDomainModel topLeagueDomainModel, Continuation<? super Unit> continuation) {
                LobbyPresentationModel value;
                LobbyPresentationModel copy;
                if (topLeagueDomainModel != null) {
                    TopLeaguePresentationModel topLeaguePresentationModel = new TopLeaguePresentationModel(topLeagueDomainModel.getTopLeagueList(), null, topLeagueDomainModel.getScreenState(), 2, null);
                    MutableStateFlow<LobbyPresentationModel> lobbyDataFlow = LobbyViewModel.this.getLobbyDataFlow();
                    do {
                        value = lobbyDataFlow.getValue();
                        LobbyPresentationModel lobbyPresentationModel = value;
                        LobbyPresentationModel.EventListData evenListData = lobbyPresentationModel.getEvenListData();
                        copy = lobbyPresentationModel.copy((i & 1) != 0 ? lobbyPresentationModel.isDbLoaded : false, (i & 2) != 0 ? lobbyPresentationModel.searchOnClickAction : null, (i & 4) != 0 ? lobbyPresentationModel.smallStories : null, (i & 8) != 0 ? lobbyPresentationModel.stories : null, (i & 16) != 0 ? lobbyPresentationModel.authorizedData : null, (i & 32) != 0 ? lobbyPresentationModel.unauthorizedData : null, (i & 64) != 0 ? lobbyPresentationModel.preMatch : null, (i & 128) != 0 ? lobbyPresentationModel.onClickPreMatch : null, (i & 256) != 0 ? lobbyPresentationModel.live : null, (i & 512) != 0 ? lobbyPresentationModel.onClickLive : null, (i & 1024) != 0 ? lobbyPresentationModel.onClickCasino : null, (i & 2048) != 0 ? lobbyPresentationModel.onClickLatrobet : null, (i & 4096) != 0 ? lobbyPresentationModel.promoBlockers : null, (i & 8192) != 0 ? lobbyPresentationModel.evenListData : evenListData != null ? LobbyPresentationModel.EventListData.copy$default(evenListData, 0, null, topLeaguePresentationModel, 3, null) : null, (i & 16384) != 0 ? lobbyPresentationModel.resultOnClickAction : null, (i & 32768) != 0 ? lobbyPresentationModel.onTabClicked : null, (i & 65536) != 0 ? lobbyPresentationModel.forecastOnClickAction : null, (i & 131072) != 0 ? lobbyPresentationModel.onClickLeague : null, (i & 262144) != 0 ? lobbyPresentationModel.forecastHistoryList : null, (i & 524288) != 0 ? lobbyPresentationModel.errorOnClickAction : null, (i & 1048576) != 0 ? lobbyPresentationModel.timerText : null, (i & 2097152) != 0 ? lobbyPresentationModel.forecastPendingHistoryItem : null, (i & 4194304) != 0 ? lobbyPresentationModel.isRacingEnabled : false);
                    } while (!lobbyDataFlow.compareAndSet(value, copy));
                }
                return Unit.INSTANCE;
            }
        }, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}
