package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.network.model.response.casino.CasinoCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCasinoCategoriesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl", f = "GetCasinoCategoriesUseCase.kt", i = {}, l = {20, 21}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GetCasinoCategoriesUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCasinoCategoriesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCasinoCategoriesUseCaseImpl$execute$1(GetCasinoCategoriesUseCaseImpl getCasinoCategoriesUseCaseImpl, Continuation<? super GetCasinoCategoriesUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getCasinoCategoriesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute(false, (Continuation<? super List<CasinoCategory>>) this);
    }
}
