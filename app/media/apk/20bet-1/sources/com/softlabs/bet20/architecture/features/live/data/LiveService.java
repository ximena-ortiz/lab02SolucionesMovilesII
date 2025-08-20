package com.softlabs.bet20.architecture.features.live.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeagueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: LiveService.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J7\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/data/LiveService;", "", "getSportMenu", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeagueData;", "type", "", "lang", TypedValues.CycleType.S_WAVE_PERIOD, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LiveService {
    @GET("v2/menu/{type}/{lang}")
    Object getSportMenu(@Path("type") String str, @Path("lang") String str2, @Query("period") Integer num, Continuation<? super BaseResponse<SportLeagueData>> continuation);

    /* compiled from: LiveService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getSportMenu$default(LiveService liveService, String str, String str2, Integer num, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    num = null;
                }
                return liveService.getSportMenu(str, str2, num, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSportMenu");
        }
    }
}
