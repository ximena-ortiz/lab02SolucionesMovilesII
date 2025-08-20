package com.softlabs.bet20.architecture.features.web.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebContentUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.web.domain.WebContentUseCase", f = "WebContentUseCase.kt", i = {0, 0}, l = {21, 29}, m = "getCashInfo", n = {"this", "paymentType"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class WebContentUseCase$getCashInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebContentUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebContentUseCase$getCashInfo$1(WebContentUseCase webContentUseCase, Continuation<? super WebContentUseCase$getCashInfo$1> continuation) {
        super(continuation);
        this.this$0 = webContentUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCashInfo(null, this);
    }
}
