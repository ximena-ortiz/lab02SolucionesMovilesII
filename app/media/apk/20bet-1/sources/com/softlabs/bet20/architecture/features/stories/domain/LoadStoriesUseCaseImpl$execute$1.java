package com.softlabs.bet20.architecture.features.stories.domain;

import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadStoriesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesUseCaseImpl", f = "LoadStoriesUseCase.kt", i = {}, l = {14}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoadStoriesUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadStoriesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadStoriesUseCaseImpl$execute$1(LoadStoriesUseCaseImpl loadStoriesUseCaseImpl, Continuation<? super LoadStoriesUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadStoriesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super OperationStatus<SmallStoryList>>) this);
    }
}
