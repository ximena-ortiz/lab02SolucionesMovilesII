package com.softlabs.userinfo.domain.counries.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadCountriesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl", f = "LoadCountriesUseCase.kt", i = {}, l = {14}, m = "loadData", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoadCountriesUseCaseImpl$loadData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadCountriesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCountriesUseCaseImpl$loadData$1(LoadCountriesUseCaseImpl loadCountriesUseCaseImpl, Continuation<? super LoadCountriesUseCaseImpl$loadData$1> continuation) {
        super(continuation);
        this.this$0 = loadCountriesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadData = this.this$0.loadData(this);
        return loadData;
    }
}
