package com.softlabs.bet20.architecture.features.language.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppLanguageManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl", f = "AppLanguageManager.kt", i = {0}, l = {138}, m = "tryToLoadSupportLanguagesAndUpdateLocal", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppLanguageManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1(AppLanguageManagerImpl appLanguageManagerImpl, Continuation<? super AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1> continuation) {
        super(continuation);
        this.this$0 = appLanguageManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.tryToLoadSupportLanguagesAndUpdateLocal(this);
    }
}
