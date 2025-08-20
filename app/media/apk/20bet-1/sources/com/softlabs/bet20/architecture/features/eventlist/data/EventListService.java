package com.softlabs.bet20.architecture.features.eventlist.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import io.sentry.protocol.SentryThread;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: EventListService.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JÍ\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0010\b\u0003\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\u0010\b\u0003\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0010\b\u0003\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u001f\u001a\u00020\u00112\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0011H§@ø\u0001\u0000¢\u0006\u0002\u0010!J!\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u001f\u001a\u00020\u0011H§@ø\u0001\u0000¢\u0006\u0002\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListService;", "", "getEventListCoroutine", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;", "isTopLiveEq", "", GlobalKt.ARG_SPORT_ID, "", "limit", "oddsExists", "leagueId", "leagueIdList", "", "isTopEq", SentryThread.JsonKeys.MAIN, "team1eq", "", "team1neq", "team2eq", "team2neq", GlobalKt.ARG_EVENT_ID, "eventIdList", "statusIn", "timeGreatThan", "timeGreatThanEq", "timeLessThan", "timeLessThanEq", "relations", TypedValues.CycleType.S_WAVE_PERIOD, "page", "lang", FirebaseAnalytics.Event.SEARCH, "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOutrigts", "Lcom/softlabs/bet20/architecture/features/eventlist/data/OutrightDataModel;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EventListService {
    @GET("event/list")
    Object getEventListCoroutine(@Query("isTopLive_eq") Integer num, @Query("sportId_eq") Long l, @Query("limit") Integer num2, @Query("oddsExists_eq") Integer num3, @Query("leagueId_eq") Long l2, @Query("leagueId_in[]") List<Long> list, @Query("isTop_eq") Integer num4, @Query("main") Integer num5, @Query("team1_eq") String str, @Query("team1_neq") String str2, @Query("team2_eq") String str3, @Query("team2_neq") String str4, @Query("eventId_eq") Long l3, @Query("eventId_in[]") List<Long> list2, @Query("status_in[]") List<Integer> list3, @Query("time_gt") String str5, @Query("time_gte") String str6, @Query("time_lt") String str7, @Query("time_lte") String str8, @Query("relations[]") List<String> list4, @Query("period") Integer num6, @Query("page") Integer num7, @Query("lang") String str9, @Query("search") String str10, Continuation<? super BaseResponse<EventData>> continuation);

    @GET("v3/menu/outrights/{lang}")
    Object getOutrigts(@Path("lang") String str, Continuation<? super BaseResponse<OutrightDataModel>> continuation);

    /* compiled from: EventListService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getEventListCoroutine$default(EventListService eventListService, Integer num, Long l, Integer num2, Integer num3, Long l2, List list, Integer num4, Integer num5, String str, String str2, String str3, String str4, Long l3, List list2, List list3, String str5, String str6, String str7, String str8, List list4, Integer num6, Integer num7, String str9, String str10, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return eventListService.getEventListCoroutine((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : num5, (i & 256) != 0 ? null : str, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : l3, (i & 8192) != 0 ? null : list2, (i & 16384) != 0 ? null : list3, (32768 & i) != 0 ? null : str5, (65536 & i) != 0 ? null : str6, (131072 & i) != 0 ? null : str7, (262144 & i) != 0 ? null : str8, (524288 & i) != 0 ? null : list4, (1048576 & i) != 0 ? null : num6, (2097152 & i) != 0 ? null : num7, str9, (i & 8388608) != 0 ? null : str10, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEventListCoroutine");
        }
    }
}
