package com.softlabs.bet20.architecture.features.latrobet_session_id.data;

import com.softlabs.network.api.latrobet_session_id.LatrobetSessionIdApi;
import com.softlabs.network.model.response.latrobet_session_id.SessionIdResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;
/* compiled from: LoadLatrobetSessionIdRepository.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/latrobet_session_id/data/LoadLatrobetSessionIdRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/data/LoadLatrobetSessionIdRepository;", "api", "Lcom/softlabs/network/api/latrobet_session_id/LatrobetSessionIdApi;", "(Lcom/softlabs/network/api/latrobet_session_id/LatrobetSessionIdApi;)V", "loadLatrobetSessionId", "Lretrofit2/Response;", "Lcom/softlabs/network/model/response/latrobet_session_id/SessionIdResponse;", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadLatrobetSessionIdRepositoryImpl implements LoadLatrobetSessionIdRepository {
    public static final int $stable = 8;
    private final LatrobetSessionIdApi api;

    public LoadLatrobetSessionIdRepositoryImpl(LatrobetSessionIdApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.latrobet_session_id.data.LoadLatrobetSessionIdRepository
    public Object loadLatrobetSessionId(String str, Continuation<? super Response<SessionIdResponse>> continuation) {
        return this.api.loadSessionId(str, continuation);
    }
}
