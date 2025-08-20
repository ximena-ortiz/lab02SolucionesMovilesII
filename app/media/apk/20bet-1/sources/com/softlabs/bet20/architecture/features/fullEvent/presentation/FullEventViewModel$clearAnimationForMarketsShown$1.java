package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: FullEventViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$clearAnimationForMarketsShown$1", f = "FullEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class FullEventViewModel$clearAnimationForMarketsShown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FullEventViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventViewModel$clearAnimationForMarketsShown$1(FullEventViewModel fullEventViewModel, Continuation<? super FullEventViewModel$clearAnimationForMarketsShown$1> continuation) {
        super(2, continuation);
        this.this$0 = fullEventViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullEventViewModel$clearAnimationForMarketsShown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullEventViewModel$clearAnimationForMarketsShown$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<BetsOneGroup> betsOneGroup;
        ShownMarkets copy;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FullEventPresentationModel value = this.this$0.getEventData().getValue();
        if (value != null && (betsOneGroup = value.getBetsOneGroup()) != null) {
            for (BetsOneGroup betsOneGroup2 : betsOneGroup) {
                for (FullEventBetsOneCategory fullEventBetsOneCategory : betsOneGroup2.getBetsOneCategory()) {
                    copy = r3.copy((r18 & 1) != 0 ? r3.isNeedAnimation : false, (r18 & 2) != 0 ? r3.isMarketsShown : false, (r18 & 4) != 0 ? r3.image : 0, (r18 & 8) != 0 ? r3.groupName : null, (r18 & 16) != 0 ? r3.categoryTitle : null, (r18 & 32) != 0 ? r3.tabName : null, (r18 & 64) != 0 ? r3.animateMarkets : null, (r18 & 128) != 0 ? fullEventBetsOneCategory.getShownMarkets().clearMarkets : null);
                    fullEventBetsOneCategory.setShownMarkets(copy);
                }
            }
        }
        this.this$0.getEventData().postValue(value);
        return Unit.INSTANCE;
    }
}
