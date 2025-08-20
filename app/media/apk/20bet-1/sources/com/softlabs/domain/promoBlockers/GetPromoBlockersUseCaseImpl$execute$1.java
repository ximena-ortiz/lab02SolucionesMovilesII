package com.softlabs.domain.promoBlockers;

import com.softlabs.database.entities.PromoBlockers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetPromoBlockersUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl", f = "GetPromoBlockersUseCase.kt", i = {}, l = {10}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GetPromoBlockersUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetPromoBlockersUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPromoBlockersUseCaseImpl$execute$1(GetPromoBlockersUseCaseImpl getPromoBlockersUseCaseImpl, Continuation<? super GetPromoBlockersUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getPromoBlockersUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super PromoBlockers>) this);
    }
}
