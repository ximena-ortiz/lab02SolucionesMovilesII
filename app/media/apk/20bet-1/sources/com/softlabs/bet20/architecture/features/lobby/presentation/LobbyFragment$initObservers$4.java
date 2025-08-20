package com.softlabs.bet20.architecture.features.lobby.presentation;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LobbyFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel;", "data", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyFragment$initObservers$4", f = "LobbyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LobbyFragment$initObservers$4 extends SuspendLambda implements Function2<LobbyPresentationModel, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LobbyFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyFragment$initObservers$4(LobbyFragment lobbyFragment, Continuation<? super LobbyFragment$initObservers$4> continuation) {
        super(2, continuation);
        this.this$0 = lobbyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LobbyFragment$initObservers$4 lobbyFragment$initObservers$4 = new LobbyFragment$initObservers$4(this.this$0, continuation);
        lobbyFragment$initObservers$4.L$0 = obj;
        return lobbyFragment$initObservers$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LobbyPresentationModel lobbyPresentationModel, Continuation<? super Unit> continuation) {
        return ((LobbyFragment$initObservers$4) create(lobbyPresentationModel, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LobbyController lobbyController;
        HomeViewModel homeModel;
        HomeViewModel homeModel2;
        LobbyViewModel viewModel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LobbyPresentationModel lobbyPresentationModel = (LobbyPresentationModel) this.L$0;
            lobbyController = this.this$0.controller;
            if (lobbyController != null) {
                lobbyController.setData(lobbyPresentationModel);
            }
            homeModel = this.this$0.getHomeModel();
            if (homeModel.openDepositOnLoad()) {
                viewModel = this.this$0.getViewModel();
                viewModel.getNavigationLiveData().setValue(LobbyViewModel.Navigation.NavToDeposit.INSTANCE);
            }
            homeModel2 = this.this$0.getHomeModel();
            if (homeModel2.showMigrationSuccess()) {
                LobbyFragment lobbyFragment = this.this$0;
                String string = lobbyFragment.getString(R.string.congrats_verified);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                BaseFragment.showSuccessBalloonSnack$default(lobbyFragment, string, (BalloonSnack.LengthOfBalloonSnack) null, BalloonSnack.BalloonIcon.SUCCESS, (Function1) null, 10, (Object) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
