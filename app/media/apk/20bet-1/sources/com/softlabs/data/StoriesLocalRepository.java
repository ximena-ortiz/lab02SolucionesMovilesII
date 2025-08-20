package com.softlabs.data;

import com.softlabs.database.AppDataBaseProvider;
import com.softlabs.database.entities.StoriesDao;
import com.softlabs.database.entities.StoriesEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StoriesLocalRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/data/StoriesLocalRepository;", "", "dataBase", "Lcom/softlabs/database/AppDataBaseProvider;", "(Lcom/softlabs/database/AppDataBaseProvider;)V", "promoDao", "Lcom/softlabs/database/entities/StoriesDao;", "getStories", "Lcom/softlabs/database/entities/StoriesEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveStories", "", "stories", "(Lcom/softlabs/database/entities/StoriesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesLocalRepository {
    private final AppDataBaseProvider dataBase;
    private final StoriesDao promoDao;

    public StoriesLocalRepository(AppDataBaseProvider dataBase) {
        Intrinsics.checkNotNullParameter(dataBase, "dataBase");
        this.dataBase = dataBase;
        this.promoDao = dataBase.getDb().storiesDao();
    }

    public final Object getStories(Continuation<? super StoriesEntity> continuation) {
        return StoriesDao.DefaultImpls.getStories$default(this.promoDao, 0L, continuation, 1, null);
    }

    public final Object saveStories(StoriesEntity storiesEntity, Continuation<? super Unit> continuation) {
        Object stories = this.promoDao.setStories(storiesEntity, continuation);
        return stories == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? stories : Unit.INSTANCE;
    }
}
