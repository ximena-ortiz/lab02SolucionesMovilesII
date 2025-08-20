package com.softlabs.bet20.architecture.features.my_bets.presentation;

import com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetContract;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
/* compiled from: MultiBetComposeViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/softlabs/bet20/architecture/features/my_bets/presentation/MultiBetContract$MultiBetsData;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$receiveMultiBetsData$flow$1", f = "MultiBetComposeViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MultiBetComposeViewModel$receiveMultiBetsData$flow$1 extends SuspendLambda implements Function2<FlowCollector<? super MultiBetContract.MultiBetsData>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MultiBetContract.MultiBetsData $data;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBetComposeViewModel$receiveMultiBetsData$flow$1(MultiBetContract.MultiBetsData multiBetsData, Continuation<? super MultiBetComposeViewModel$receiveMultiBetsData$flow$1> continuation) {
        super(2, continuation);
        this.$data = multiBetsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiBetComposeViewModel$receiveMultiBetsData$flow$1 multiBetComposeViewModel$receiveMultiBetsData$flow$1 = new MultiBetComposeViewModel$receiveMultiBetsData$flow$1(this.$data, continuation);
        multiBetComposeViewModel$receiveMultiBetsData$flow$1.L$0 = obj;
        return multiBetComposeViewModel$receiveMultiBetsData$flow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super MultiBetContract.MultiBetsData> flowCollector, Continuation<? super Unit> continuation) {
        return ((MultiBetComposeViewModel$receiveMultiBetsData$flow$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(this.$data, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
