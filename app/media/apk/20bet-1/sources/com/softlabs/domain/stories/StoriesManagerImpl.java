package com.softlabs.domain.stories;

import com.softlabs.database.entities.StoriesEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StoriesManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/domain/stories/StoriesManagerImpl;", "Lcom/softlabs/domain/stories/StoriesManager;", "saveStoriesUseCase", "Lcom/softlabs/domain/stories/SaveStoriesUseCase;", "getStoriesUseCase", "Lcom/softlabs/domain/stories/GetStoriesUseCase;", "(Lcom/softlabs/domain/stories/SaveStoriesUseCase;Lcom/softlabs/domain/stories/GetStoriesUseCase;)V", "getStories", "Lcom/softlabs/database/entities/StoriesEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveStories", "", "stories", "(Lcom/softlabs/database/entities/StoriesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesManagerImpl implements StoriesManager {
    private final GetStoriesUseCase getStoriesUseCase;
    private final SaveStoriesUseCase saveStoriesUseCase;

    public StoriesManagerImpl(SaveStoriesUseCase saveStoriesUseCase, GetStoriesUseCase getStoriesUseCase) {
        Intrinsics.checkNotNullParameter(saveStoriesUseCase, "saveStoriesUseCase");
        Intrinsics.checkNotNullParameter(getStoriesUseCase, "getStoriesUseCase");
        this.saveStoriesUseCase = saveStoriesUseCase;
        this.getStoriesUseCase = getStoriesUseCase;
    }

    @Override // com.softlabs.domain.stories.StoriesManager
    public Object getStories(Continuation<? super StoriesEntity> continuation) {
        return this.getStoriesUseCase.execute((GetStoriesUseCase) Unit.INSTANCE, (Continuation) continuation);
    }

    @Override // com.softlabs.domain.stories.StoriesManager
    public Object saveStories(StoriesEntity storiesEntity, Continuation<? super Unit> continuation) {
        Object execute = this.saveStoriesUseCase.execute(storiesEntity, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}
