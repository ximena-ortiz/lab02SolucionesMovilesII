package com.softlabs.domain.promoBlockers;

import com.softlabs.database.entities.PromoBlockers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SavePromoBlockersUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.promoBlockers.SavePromoBlockersUseCaseImpl", f = "SavePromoBlockersUseCase.kt", i = {}, l = {10}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SavePromoBlockersUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SavePromoBlockersUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavePromoBlockersUseCaseImpl$execute$1(SavePromoBlockersUseCaseImpl savePromoBlockersUseCaseImpl, Continuation<? super SavePromoBlockersUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = savePromoBlockersUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((PromoBlockers) null, (Continuation<? super Unit>) this);
    }
}
