package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.socket.domain.model.BroadcastState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState;", "state", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$subscribeForBroadcastState$1", f = "FullEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventViewModel$subscribeForBroadcastState$1 extends SuspendLambda implements Function2<BroadcastState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullEventViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventViewModel$subscribeForBroadcastState$1(FullEventViewModel fullEventViewModel, Continuation<? super FullEventViewModel$subscribeForBroadcastState$1> continuation) {
        super(2, continuation);
        this.this$0 = fullEventViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullEventViewModel$subscribeForBroadcastState$1 fullEventViewModel$subscribeForBroadcastState$1 = new FullEventViewModel$subscribeForBroadcastState$1(this.this$0, continuation);
        fullEventViewModel$subscribeForBroadcastState$1.L$0 = obj;
        return fullEventViewModel$subscribeForBroadcastState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BroadcastState broadcastState, Continuation<? super Unit> continuation) {
        return ((FullEventViewModel$subscribeForBroadcastState$1) create(broadcastState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BroadcastState broadcastState = (BroadcastState) this.L$0;
        if (broadcastState != null) {
            mutableLiveData = this.this$0._broadcastLiveData;
            mutableLiveData.postValue(broadcastState);
        }
        return Unit.INSTANCE;
    }
}
