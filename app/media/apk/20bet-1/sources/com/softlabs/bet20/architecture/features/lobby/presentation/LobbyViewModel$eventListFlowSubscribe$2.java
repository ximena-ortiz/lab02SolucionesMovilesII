package com.softlabs.bet20.architecture.features.lobby.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$2", f = "LobbyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LobbyViewModel$eventListFlowSubscribe$2 extends SuspendLambda implements Function2<EventPresentationState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LobbyViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel$eventListFlowSubscribe$2(LobbyViewModel lobbyViewModel, Continuation<? super LobbyViewModel$eventListFlowSubscribe$2> continuation) {
        super(2, continuation);
        this.this$0 = lobbyViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LobbyViewModel$eventListFlowSubscribe$2 lobbyViewModel$eventListFlowSubscribe$2 = new LobbyViewModel$eventListFlowSubscribe$2(this.this$0, continuation);
        lobbyViewModel$eventListFlowSubscribe$2.L$0 = obj;
        return lobbyViewModel$eventListFlowSubscribe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EventPresentationState eventPresentationState, Continuation<? super Unit> continuation) {
        return ((LobbyViewModel$eventListFlowSubscribe$2) create(eventPresentationState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LobbyPresentationModel value;
        LobbyPresentationModel copy;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EventPresentationState eventPresentationState = (EventPresentationState) this.L$0;
        if (this.this$0.getTabLayoutSelected() != 2 && eventPresentationState != null) {
            MutableStateFlow<LobbyPresentationModel> lobbyDataFlow = this.this$0.getLobbyDataFlow();
            do {
                value = lobbyDataFlow.getValue();
                LobbyPresentationModel lobbyPresentationModel = value;
                LobbyPresentationModel.EventListData evenListData = lobbyPresentationModel.getEvenListData();
                copy = lobbyPresentationModel.copy((i & 1) != 0 ? lobbyPresentationModel.isDbLoaded : false, (i & 2) != 0 ? lobbyPresentationModel.searchOnClickAction : null, (i & 4) != 0 ? lobbyPresentationModel.smallStories : null, (i & 8) != 0 ? lobbyPresentationModel.stories : null, (i & 16) != 0 ? lobbyPresentationModel.authorizedData : null, (i & 32) != 0 ? lobbyPresentationModel.unauthorizedData : null, (i & 64) != 0 ? lobbyPresentationModel.preMatch : null, (i & 128) != 0 ? lobbyPresentationModel.onClickPreMatch : null, (i & 256) != 0 ? lobbyPresentationModel.live : null, (i & 512) != 0 ? lobbyPresentationModel.onClickLive : null, (i & 1024) != 0 ? lobbyPresentationModel.onClickCasino : null, (i & 2048) != 0 ? lobbyPresentationModel.onClickLatrobet : null, (i & 4096) != 0 ? lobbyPresentationModel.promoBlockers : null, (i & 8192) != 0 ? lobbyPresentationModel.evenListData : evenListData != null ? LobbyPresentationModel.EventListData.copy$default(evenListData, 0, eventPresentationState, null, 5, null) : null, (i & 16384) != 0 ? lobbyPresentationModel.resultOnClickAction : null, (i & 32768) != 0 ? lobbyPresentationModel.onTabClicked : null, (i & 65536) != 0 ? lobbyPresentationModel.forecastOnClickAction : null, (i & 131072) != 0 ? lobbyPresentationModel.onClickLeague : null, (i & 262144) != 0 ? lobbyPresentationModel.forecastHistoryList : null, (i & 524288) != 0 ? lobbyPresentationModel.errorOnClickAction : null, (i & 1048576) != 0 ? lobbyPresentationModel.timerText : null, (i & 2097152) != 0 ? lobbyPresentationModel.forecastPendingHistoryItem : null, (i & 4194304) != 0 ? lobbyPresentationModel.isRacingEnabled : false);
            } while (!lobbyDataFlow.compareAndSet(value, copy));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
