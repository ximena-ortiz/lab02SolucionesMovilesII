package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.features.fullLeague.presentation.OutrightDataState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: FullLeagueViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueViewModel$clearAnimateShowMarketButton$1", f = "FullLeagueViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class FullLeagueViewModel$clearAnimateShowMarketButton$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FullLeagueViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueViewModel$clearAnimateShowMarketButton$1(FullLeagueViewModel fullLeagueViewModel, Continuation<? super FullLeagueViewModel$clearAnimateShowMarketButton$1> continuation) {
        super(2, continuation);
        this.this$0 = fullLeagueViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullLeagueViewModel$clearAnimateShowMarketButton$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullLeagueViewModel$clearAnimateShowMarketButton$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OutrightDataState value = this.this$0.getOutrightData().getValue();
        if (value instanceof OutrightDataState.Success) {
            for (OutrightMarketPresentationModel outrightMarketPresentationModel : ((OutrightDataState.Success) value).getMarkets()) {
                outrightMarketPresentationModel.setShownMarkets(ShownMarkets.copy$default(outrightMarketPresentationModel.getShownMarkets(), false, false, 0, null, null, null, null, 126, null));
            }
        }
        this.this$0.getOutrightData().postValue(value);
        return Unit.INSTANCE;
    }
}
