package com.softlabs.domain.stories;

import com.softlabs.database.entities.StoriesEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SaveStoriesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.stories.SaveStoriesUseCase", f = "SaveStoriesUseCase.kt", i = {}, l = {10}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SaveStoriesUseCase$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveStoriesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveStoriesUseCase$execute$1(SaveStoriesUseCase saveStoriesUseCase, Continuation<? super SaveStoriesUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveStoriesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((StoriesEntity) null, (Continuation<? super Unit>) this);
    }
}
