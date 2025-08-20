package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.databinding.FragmentFullEventBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "networkState", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$10", f = "FullEventFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventFragment$initObservers$10 extends SuspendLambda implements Function2<NetworkManager.NetworkState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullEventFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventFragment$initObservers$10(FullEventFragment fullEventFragment, Continuation<? super FullEventFragment$initObservers$10> continuation) {
        super(2, continuation);
        this.this$0 = fullEventFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullEventFragment$initObservers$10 fullEventFragment$initObservers$10 = new FullEventFragment$initObservers$10(this.this$0, continuation);
        fullEventFragment$initObservers$10.L$0 = obj;
        return fullEventFragment$initObservers$10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
        return ((FullEventFragment$initObservers$10) create(networkState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentFullEventBinding binding;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            binding = this.this$0.getBinding();
            binding.customActionBar.setNoInternetStub((NetworkManager.NetworkState) this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
