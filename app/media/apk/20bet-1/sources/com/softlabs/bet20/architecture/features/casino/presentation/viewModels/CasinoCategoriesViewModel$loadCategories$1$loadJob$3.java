package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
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
/* compiled from: CasinoCategoriesViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel$loadCategories$1$loadJob$3", f = "CasinoCategoriesViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class CasinoCategoriesViewModel$loadCategories$1$loadJob$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CasinoCategoriesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoCategoriesViewModel$loadCategories$1$loadJob$3(CasinoCategoriesViewModel casinoCategoriesViewModel, Continuation<? super CasinoCategoriesViewModel$loadCategories$1$loadJob$3> continuation) {
        super(2, continuation);
        this.this$0 = casinoCategoriesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CasinoCategoriesViewModel$loadCategories$1$loadJob$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasinoCategoriesViewModel$loadCategories$1$loadJob$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object popularGames;
        CasinoCategoriesViewModel casinoCategoriesViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CasinoCategoriesViewModel casinoCategoriesViewModel2 = this.this$0;
            this.L$0 = casinoCategoriesViewModel2;
            this.label = 1;
            popularGames = casinoCategoriesViewModel2.getPopularGames(CasinoConstantsKt.DEV_ID_POPULAR_LIVE, this);
            if (popularGames == coroutine_suspended) {
                return coroutine_suspended;
            }
            casinoCategoriesViewModel = casinoCategoriesViewModel2;
            obj = popularGames;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            casinoCategoriesViewModel = (CasinoCategoriesViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        casinoCategoriesViewModel.setPopularLive((List) obj);
        return Unit.INSTANCE;
    }
}
