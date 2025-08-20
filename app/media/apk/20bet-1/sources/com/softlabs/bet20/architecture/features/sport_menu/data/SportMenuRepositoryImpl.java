package com.softlabs.bet20.architecture.features.sport_menu.data;

import com.softlabs.network.api.sport_menu.SportMenuApi;
import com.softlabs.network.model.response.sport_menu.SportLeagueData;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportMenuRepository.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/sport_menu/data/SportMenuRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/sport_menu/data/SportMenuRepository;", "api", "Lcom/softlabs/network/api/sport_menu/SportMenuApi;", "(Lcom/softlabs/network/api/sport_menu/SportMenuApi;)V", "loadSportMenuLine", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/sport_menu/SportLeagueData;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSportMenuLive", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportMenuRepositoryImpl implements SportMenuRepository {
    public static final int $stable = 8;
    private final SportMenuApi api;

    public SportMenuRepositoryImpl(SportMenuApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.sport_menu.data.SportMenuRepository
    public Object loadSportMenuLive(String str, Continuation<? super ApiResult<SportLeagueData>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new SportMenuRepositoryImpl$loadSportMenuLive$2(this, str, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.sport_menu.data.SportMenuRepository
    public Object loadSportMenuLine(String str, Continuation<? super ApiResult<SportLeagueData>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new SportMenuRepositoryImpl$loadSportMenuLine$2(this, str, null), continuation, 3, null);
    }
}
