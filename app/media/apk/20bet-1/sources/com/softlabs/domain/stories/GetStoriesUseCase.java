package com.softlabs.domain.stories;

import com.softlabs.core.domain.UseCase;
import com.softlabs.data.StoriesLocalRepository;
import com.softlabs.database.entities.StoriesEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetStoriesUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/domain/stories/GetStoriesUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/database/entities/StoriesEntity;", "storiesLocalRepository", "Lcom/softlabs/data/StoriesLocalRepository;", "(Lcom/softlabs/data/StoriesLocalRepository;)V", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetStoriesUseCase implements UseCase<Unit, StoriesEntity> {
    private final StoriesLocalRepository storiesLocalRepository;

    public GetStoriesUseCase(StoriesLocalRepository storiesLocalRepository) {
        Intrinsics.checkNotNullParameter(storiesLocalRepository, "storiesLocalRepository");
        this.storiesLocalRepository = storiesLocalRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super StoriesEntity> continuation) {
        return this.storiesLocalRepository.getStories(continuation);
    }
}
