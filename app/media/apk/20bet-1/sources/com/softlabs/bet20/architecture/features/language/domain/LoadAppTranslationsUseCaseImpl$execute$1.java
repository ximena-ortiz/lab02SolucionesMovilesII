package com.softlabs.bet20.architecture.features.language.domain;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadTranslationsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl", f = "LoadTranslationsUseCase.kt", i = {}, l = {17}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadAppTranslationsUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadAppTranslationsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadAppTranslationsUseCaseImpl$execute$1(LoadAppTranslationsUseCaseImpl loadAppTranslationsUseCaseImpl, Continuation<? super LoadAppTranslationsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadAppTranslationsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((String) null, (Continuation<? super HashMap<String, HashMap<String, HashMap<String, String>>>>) this);
    }
}
