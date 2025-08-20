package com.softlabs.domain.stories;

import com.softlabs.database.entities.StoriesEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: StoriesManager.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/domain/stories/StoriesManager;", "", "getStories", "Lcom/softlabs/database/entities/StoriesEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveStories", "", "stories", "(Lcom/softlabs/database/entities/StoriesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface StoriesManager {
    Object getStories(Continuation<? super StoriesEntity> continuation);

    Object saveStories(StoriesEntity storiesEntity, Continuation<? super Unit> continuation);
}
