package com.softlabs.bet20.architecture.features.language.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppTranslationsManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl", f = "AppTranslationsManager.kt", i = {}, l = {18, 18}, m = "loadAppTranslations", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AppTranslationsManagerImpl$loadAppTranslations$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppTranslationsManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppTranslationsManagerImpl$loadAppTranslations$1(AppTranslationsManagerImpl appTranslationsManagerImpl, Continuation<? super AppTranslationsManagerImpl$loadAppTranslations$1> continuation) {
        super(continuation);
        this.this$0 = appTranslationsManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadAppTranslations(null, this);
    }
}
