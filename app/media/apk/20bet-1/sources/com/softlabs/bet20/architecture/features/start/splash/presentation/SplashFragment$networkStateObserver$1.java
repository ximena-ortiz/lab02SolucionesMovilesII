package com.softlabs.bet20.architecture.features.start.splash.presentation;

import com.softlabs.bet20.architecture.core.network.NetworkManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SplashFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "networkState", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashFragment$networkStateObserver$1", f = "SplashFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SplashFragment$networkStateObserver$1 extends SuspendLambda implements Function2<NetworkManager.NetworkState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SplashFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashFragment$networkStateObserver$1(SplashFragment splashFragment, Continuation<? super SplashFragment$networkStateObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = splashFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SplashFragment$networkStateObserver$1 splashFragment$networkStateObserver$1 = new SplashFragment$networkStateObserver$1(this.this$0, continuation);
        splashFragment$networkStateObserver$1.L$0 = obj;
        return splashFragment$networkStateObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
        return ((SplashFragment$networkStateObserver$1) create(networkState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SplashViewModel viewModel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((NetworkManager.NetworkState) this.L$0) == NetworkManager.NetworkState.ACTIVE) {
            viewModel = this.this$0.getViewModel();
            viewModel.initialize();
        }
        return Unit.INSTANCE;
    }
}
