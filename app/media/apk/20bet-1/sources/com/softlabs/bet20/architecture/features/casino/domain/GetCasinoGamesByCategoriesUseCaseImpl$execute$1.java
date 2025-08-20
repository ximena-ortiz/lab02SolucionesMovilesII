package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.models.GamesByCategoriesData;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCasinoGamesByCategoriesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesByCategoriesUseCaseImpl", f = "GetCasinoGamesByCategoriesUseCase.kt", i = {}, l = {16}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GetCasinoGamesByCategoriesUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCasinoGamesByCategoriesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCasinoGamesByCategoriesUseCaseImpl$execute$1(GetCasinoGamesByCategoriesUseCaseImpl getCasinoGamesByCategoriesUseCaseImpl, Continuation<? super GetCasinoGamesByCategoriesUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getCasinoGamesByCategoriesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((GamesByCategoriesData) null, (Continuation<? super Map<String, ? extends List<CasinoGame>>>) this);
    }
}
