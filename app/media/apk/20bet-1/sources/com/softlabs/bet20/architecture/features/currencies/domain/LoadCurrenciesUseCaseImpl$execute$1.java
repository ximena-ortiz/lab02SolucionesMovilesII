package com.softlabs.bet20.architecture.features.currencies.domain;

import com.softlabs.network.model.response.common.Currency;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadCurrenciesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.currencies.domain.LoadCurrenciesUseCaseImpl", f = "LoadCurrenciesUseCase.kt", i = {}, l = {14}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadCurrenciesUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadCurrenciesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCurrenciesUseCaseImpl$execute$1(LoadCurrenciesUseCaseImpl loadCurrenciesUseCaseImpl, Continuation<? super LoadCurrenciesUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadCurrenciesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super List<Currency>>) this);
    }
}
