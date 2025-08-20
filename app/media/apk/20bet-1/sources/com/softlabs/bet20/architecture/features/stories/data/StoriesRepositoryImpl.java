package com.softlabs.bet20.architecture.features.stories.data;

import com.softlabs.network.api.stories.StoriesApi;
import com.softlabs.network.model.response.DefaultApiResponse;
import com.softlabs.network.model.response.stories.StoriesDataModel;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullStoryRepository.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/data/StoriesRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/stories/data/StoriesRepository;", "api", "Lcom/softlabs/network/api/stories/StoriesApi;", "(Lcom/softlabs/network/api/stories/StoriesApi;)V", "confirmToken", "Lcom/softlabs/network/model/response/DefaultApiResponse;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStories", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/stories/StoriesDataModel;", "lang", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesRepositoryImpl implements StoriesRepository {
    public static final int $stable = 8;
    private final StoriesApi api;

    public StoriesRepositoryImpl(StoriesApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.stories.data.StoriesRepository
    public Object loadStories(String str, Continuation<? super ApiResult<StoriesDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new StoriesRepositoryImpl$loadStories$2(this, str, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.stories.data.StoriesRepository
    public Object confirmToken(String str, Continuation<? super DefaultApiResponse> continuation) {
        return this.api.confirmToken(str, continuation);
    }
}
