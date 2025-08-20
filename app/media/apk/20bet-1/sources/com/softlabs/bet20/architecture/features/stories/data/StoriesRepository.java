package com.softlabs.bet20.architecture.features.stories.data;

import com.softlabs.network.model.response.DefaultApiResponse;
import com.softlabs.network.model.response.stories.StoriesDataModel;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: FullStoryRepository.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/data/StoriesRepository;", "", "confirmToken", "Lcom/softlabs/network/model/response/DefaultApiResponse;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStories", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/stories/StoriesDataModel;", "lang", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface StoriesRepository {
    Object confirmToken(String str, Continuation<? super DefaultApiResponse> continuation);

    Object loadStories(String str, Continuation<? super ApiResult<StoriesDataModel>> continuation);
}
