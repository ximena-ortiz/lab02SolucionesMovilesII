package com.softlabs.bet20.architecture.features.fullEvent.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.bet20.model.common.SportData;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.market.MarketDescription;
import io.sentry.protocol.SentryThread;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: FullEventService.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JK\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ;\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u00062\b\b\u0003\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J9\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00032\u0010\b\u0001\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\b\b\u0001\u0010\f\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventService;", "", "getEventList", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventDataDataModel;", SentryThread.JsonKeys.MAIN, "", GlobalKt.ARG_EVENT_ID, "", "relations", "", "", "lang", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSports", "Lcom/softlabs/bet20/model/common/SportData;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "status", TypedValues.CycleType.S_WAVE_PERIOD, "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVariants", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/market/MarketDescription;", "variants", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FullEventService {
    @GET("event/list")
    Object getEventList(@Query("main") Integer num, @Query("eventId_eq") Long l, @Query("relations[]") List<String> list, @Query("lang") String str, Continuation<? super BaseResponse<FullEventDataDataModel>> continuation);

    @GET("sport/list/{status}/{period}/{lang}")
    Object getSports(@Path("status") int i, @Path("period") int i2, @Path("lang") String str, Continuation<? super BaseResponse<SportData<Sport>>> continuation);

    @GET("variant/list")
    Object getVariants(@Query("variantId_in[]") List<Long> list, @Query("lang") String str, Continuation<? super BaseResponse<ItemListResponse<MarketDescription>>> continuation);

    /* compiled from: FullEventService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getEventList$default(FullEventService fullEventService, Integer num, Long l, List list, String str, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return fullEventService.getEventList((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : list, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEventList");
        }

        public static /* synthetic */ Object getSports$default(FullEventService fullEventService, int i, int i2, String str, Continuation continuation, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = -1;
                }
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                return fullEventService.getSports(i, i2, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSports");
        }
    }
}
