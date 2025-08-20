package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.network.model.response.language.SupportedLanguage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadLanguageUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl", f = "LoadLanguageUseCase.kt", i = {}, l = {12}, m = "execute", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LoadAppLanguageUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadAppLanguageUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadAppLanguageUseCaseImpl$execute$1(LoadAppLanguageUseCaseImpl loadAppLanguageUseCaseImpl, Continuation<? super LoadAppLanguageUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadAppLanguageUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super List<SupportedLanguage>>) this);
    }
}
