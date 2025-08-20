package com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadPromotionsDataUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData.LoadPromotionsDataUseCaseImpl", f = "LoadPromotionsDataUseCase.kt", i = {0, 1, 2, 2}, l = {39, 40, 43, 41}, m = "execute", n = {"this", "this", "this", "promoBlockers"}, s = {"L$0", "L$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LoadPromotionsDataUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadPromotionsDataUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadPromotionsDataUseCaseImpl$execute$1(LoadPromotionsDataUseCaseImpl loadPromotionsDataUseCaseImpl, Continuation<? super LoadPromotionsDataUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadPromotionsDataUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
