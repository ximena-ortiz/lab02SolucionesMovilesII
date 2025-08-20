package com.softlabs.bet20.architecture.features.preMatch.data;

import com.google.gson.internal.LinkedTreeMap;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeagueData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.CalendarDataResponse;
import com.softlabs.bet20.architecture.features.preMatch.domain.data.OutrightDataModel;
import com.softlabs.bet20.model.common.LeagueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: PreMatchService.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JS\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\fJ9\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/PreMatchService;", "", "getCalendar", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "Lcom/google/gson/internal/LinkedTreeMap;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeagueData;", "lang", "utc", "", "dateFrom", "dateTo", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewCalendar", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/CalendarDataResponse;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOutrigts", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightDataModel;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopChampionshipsLine", "Lcom/softlabs/bet20/model/common/LeagueData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PreMatchService {
    @GET("v2/menu/calendar/{lang}")
    Object getCalendar(@Path("lang") String str, @Query("utc") Integer num, @Query("dateFrom") String str2, @Query("dateTo") String str3, Continuation<? super BaseResponse<LinkedTreeMap<String, SportLeagueData>>> continuation);

    @GET("v3/menu/calendar/{lang}")
    Object getNewCalendar(@Path("lang") String str, @Query("utc") Integer num, @Query("dateFrom") String str2, Continuation<? super BaseResponse<CalendarDataResponse>> continuation);

    @GET("v3/menu/outrights/{lang}")
    Object getOutrigts(@Path("lang") String str, Continuation<? super BaseResponse<OutrightDataModel>> continuation);

    @GET("v2/menu/leagues/top-line/{lang}")
    Object getTopChampionshipsLine(@Path("lang") String str, Continuation<? super BaseResponse<LeagueData>> continuation);

    /* compiled from: PreMatchService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getCalendar$default(PreMatchService preMatchService, String str, Integer num, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return preMatchService.getCalendar(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCalendar");
        }

        public static /* synthetic */ Object getNewCalendar$default(PreMatchService preMatchService, String str, Integer num, String str2, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    num = null;
                }
                if ((i & 4) != 0) {
                    str2 = null;
                }
                return preMatchService.getNewCalendar(str, num, str2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNewCalendar");
        }
    }
}
