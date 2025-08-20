package com.softlabs.bet20.architecture.features.lobby.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.TopLeaguePresentationModel;
import com.softlabs.bet20.architecture.features.stories.domain.SmallStory;
import com.softlabs.database.entities.PromoBlockers;
import com.softlabs.network.model.response.stories.StoriesDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LobbyPresentationModel.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001:\u0004fghiBé\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u001d\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\b\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010(\u001a\u00020\u0003¢\u0006\u0002\u0010)J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u0011\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0018HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0015\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u001dHÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010S\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001dHÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\bHÆ\u0003J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010&HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010#HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u0011\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jï\u0002\u0010a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\b2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010(\u001a\u00020\u0003HÆ\u0001J\u0013\u0010b\u001a\u00020\u00032\b\u0010c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010d\u001a\u00020\u001eHÖ\u0001J\t\u0010e\u001a\u00020&HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0019\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0019\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0013\u0010'\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u00105R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u00105R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u001f\u0010 \u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u001d\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u001d¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b?\u00107R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bE\u00101R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bH\u0010I¨\u0006j"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel;", "", "isDbLoaded", "", "searchOnClickAction", "Lkotlin/Function0;", "", "smallStories", "", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory;", "stories", "Lcom/softlabs/network/model/response/stories/StoriesDataModel$Story;", "authorizedData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$AuthorizedData;", "unauthorizedData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$UnauthorizedData;", "preMatch", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "onClickPreMatch", "live", "onClickLive", "onClickCasino", "onClickLatrobet", "promoBlockers", "Lcom/softlabs/database/entities/PromoBlockers;", "evenListData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$EventListData;", "resultOnClickAction", "onTabClicked", "Lkotlin/Function1;", "", "forecastOnClickAction", "onClickLeague", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToEventsFragment;", "forecastHistoryList", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "errorOnClickAction", "timerText", "", "forecastPendingHistoryItem", "isRacingEnabled", "(ZLkotlin/jvm/functions/Function0;Ljava/util/List;Ljava/util/List;Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$AuthorizedData;Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$UnauthorizedData;Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;Lkotlin/jvm/functions/Function0;Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/softlabs/database/entities/PromoBlockers;Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$EventListData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;Z)V", "getAuthorizedData", "()Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$AuthorizedData;", "getErrorOnClickAction", "()Lkotlin/jvm/functions/Function0;", "getEvenListData", "()Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$EventListData;", "getForecastHistoryList", "()Ljava/util/List;", "getForecastOnClickAction", "getForecastPendingHistoryItem", "()Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "()Z", "getLive", "()Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "getOnClickCasino", "getOnClickLatrobet", "getOnClickLeague", "()Lkotlin/jvm/functions/Function1;", "getOnClickLive", "getOnClickPreMatch", "getOnTabClicked", "getPreMatch", "getPromoBlockers", "()Lcom/softlabs/database/entities/PromoBlockers;", "getResultOnClickAction", "getSearchOnClickAction", "getSmallStories", "getStories", "getTimerText", "()Ljava/lang/String;", "getUnauthorizedData", "()Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$UnauthorizedData;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "AuthorizedData", "EventListData", "LiveSportModel", "UnauthorizedData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LobbyPresentationModel {
    public static final int $stable = 8;
    private final AuthorizedData authorizedData;
    private final Function0<Unit> errorOnClickAction;
    private final EventListData evenListData;
    private final List<ForecastHistoryDomainModel> forecastHistoryList;
    private final Function0<Unit> forecastOnClickAction;
    private final ForecastHistoryDomainModel forecastPendingHistoryItem;
    private final boolean isDbLoaded;
    private final boolean isRacingEnabled;
    private final NumberOfSports live;
    private final Function0<Unit> onClickCasino;
    private final Function0<Unit> onClickLatrobet;
    private final Function1<LobbyViewModel.Navigation.NavToEventsFragment, Unit> onClickLeague;
    private final Function0<Unit> onClickLive;
    private final Function0<Unit> onClickPreMatch;
    private final Function1<Integer, Unit> onTabClicked;
    private final NumberOfSports preMatch;
    private final PromoBlockers promoBlockers;
    private final Function0<Unit> resultOnClickAction;
    private final Function0<Unit> searchOnClickAction;
    private final List<SmallStory> smallStories;
    private final List<StoriesDataModel.Story> stories;
    private final String timerText;
    private final UnauthorizedData unauthorizedData;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LobbyPresentationModel copy$default(LobbyPresentationModel lobbyPresentationModel, boolean z, Function0 function0, List list, List list2, AuthorizedData authorizedData, UnauthorizedData unauthorizedData, NumberOfSports numberOfSports, Function0 function02, NumberOfSports numberOfSports2, Function0 function03, Function0 function04, Function0 function05, PromoBlockers promoBlockers, EventListData eventListData, Function0 function06, Function1 function1, Function0 function07, Function1 function12, List list3, Function0 function08, String str, ForecastHistoryDomainModel forecastHistoryDomainModel, boolean z2, int i, Object obj) {
        return lobbyPresentationModel.copy((i & 1) != 0 ? lobbyPresentationModel.isDbLoaded : z, (i & 2) != 0 ? lobbyPresentationModel.searchOnClickAction : function0, (i & 4) != 0 ? lobbyPresentationModel.smallStories : list, (i & 8) != 0 ? lobbyPresentationModel.stories : list2, (i & 16) != 0 ? lobbyPresentationModel.authorizedData : authorizedData, (i & 32) != 0 ? lobbyPresentationModel.unauthorizedData : unauthorizedData, (i & 64) != 0 ? lobbyPresentationModel.preMatch : numberOfSports, (i & 128) != 0 ? lobbyPresentationModel.onClickPreMatch : function02, (i & 256) != 0 ? lobbyPresentationModel.live : numberOfSports2, (i & 512) != 0 ? lobbyPresentationModel.onClickLive : function03, (i & 1024) != 0 ? lobbyPresentationModel.onClickCasino : function04, (i & 2048) != 0 ? lobbyPresentationModel.onClickLatrobet : function05, (i & 4096) != 0 ? lobbyPresentationModel.promoBlockers : promoBlockers, (i & 8192) != 0 ? lobbyPresentationModel.evenListData : eventListData, (i & 16384) != 0 ? lobbyPresentationModel.resultOnClickAction : function06, (i & 32768) != 0 ? lobbyPresentationModel.onTabClicked : function1, (i & 65536) != 0 ? lobbyPresentationModel.forecastOnClickAction : function07, (i & 131072) != 0 ? lobbyPresentationModel.onClickLeague : function12, (i & 262144) != 0 ? lobbyPresentationModel.forecastHistoryList : list3, (i & 524288) != 0 ? lobbyPresentationModel.errorOnClickAction : function08, (i & 1048576) != 0 ? lobbyPresentationModel.timerText : str, (i & 2097152) != 0 ? lobbyPresentationModel.forecastPendingHistoryItem : forecastHistoryDomainModel, (i & 4194304) != 0 ? lobbyPresentationModel.isRacingEnabled : z2);
    }

    public final boolean component1() {
        return this.isDbLoaded;
    }

    public final Function0<Unit> component10() {
        return this.onClickLive;
    }

    public final Function0<Unit> component11() {
        return this.onClickCasino;
    }

    public final Function0<Unit> component12() {
        return this.onClickLatrobet;
    }

    public final PromoBlockers component13() {
        return this.promoBlockers;
    }

    public final EventListData component14() {
        return this.evenListData;
    }

    public final Function0<Unit> component15() {
        return this.resultOnClickAction;
    }

    public final Function1<Integer, Unit> component16() {
        return this.onTabClicked;
    }

    public final Function0<Unit> component17() {
        return this.forecastOnClickAction;
    }

    public final Function1<LobbyViewModel.Navigation.NavToEventsFragment, Unit> component18() {
        return this.onClickLeague;
    }

    public final List<ForecastHistoryDomainModel> component19() {
        return this.forecastHistoryList;
    }

    public final Function0<Unit> component2() {
        return this.searchOnClickAction;
    }

    public final Function0<Unit> component20() {
        return this.errorOnClickAction;
    }

    public final String component21() {
        return this.timerText;
    }

    public final ForecastHistoryDomainModel component22() {
        return this.forecastPendingHistoryItem;
    }

    public final boolean component23() {
        return this.isRacingEnabled;
    }

    public final List<SmallStory> component3() {
        return this.smallStories;
    }

    public final List<StoriesDataModel.Story> component4() {
        return this.stories;
    }

    public final AuthorizedData component5() {
        return this.authorizedData;
    }

    public final UnauthorizedData component6() {
        return this.unauthorizedData;
    }

    public final NumberOfSports component7() {
        return this.preMatch;
    }

    public final Function0<Unit> component8() {
        return this.onClickPreMatch;
    }

    public final NumberOfSports component9() {
        return this.live;
    }

    public final LobbyPresentationModel copy(boolean z, Function0<Unit> function0, List<SmallStory> smallStories, List<StoriesDataModel.Story> list, AuthorizedData authorizedData, UnauthorizedData unauthorizedData, NumberOfSports numberOfSports, Function0<Unit> function02, NumberOfSports numberOfSports2, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, PromoBlockers promoBlockers, EventListData eventListData, Function0<Unit> function06, Function1<? super Integer, Unit> onTabClicked, Function0<Unit> function07, Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> function1, List<ForecastHistoryDomainModel> list2, Function0<Unit> function08, String str, ForecastHistoryDomainModel forecastHistoryDomainModel, boolean z2) {
        Intrinsics.checkNotNullParameter(smallStories, "smallStories");
        Intrinsics.checkNotNullParameter(promoBlockers, "promoBlockers");
        Intrinsics.checkNotNullParameter(onTabClicked, "onTabClicked");
        return new LobbyPresentationModel(z, function0, smallStories, list, authorizedData, unauthorizedData, numberOfSports, function02, numberOfSports2, function03, function04, function05, promoBlockers, eventListData, function06, onTabClicked, function07, function1, list2, function08, str, forecastHistoryDomainModel, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LobbyPresentationModel) {
            LobbyPresentationModel lobbyPresentationModel = (LobbyPresentationModel) obj;
            return this.isDbLoaded == lobbyPresentationModel.isDbLoaded && Intrinsics.areEqual(this.searchOnClickAction, lobbyPresentationModel.searchOnClickAction) && Intrinsics.areEqual(this.smallStories, lobbyPresentationModel.smallStories) && Intrinsics.areEqual(this.stories, lobbyPresentationModel.stories) && Intrinsics.areEqual(this.authorizedData, lobbyPresentationModel.authorizedData) && Intrinsics.areEqual(this.unauthorizedData, lobbyPresentationModel.unauthorizedData) && Intrinsics.areEqual(this.preMatch, lobbyPresentationModel.preMatch) && Intrinsics.areEqual(this.onClickPreMatch, lobbyPresentationModel.onClickPreMatch) && Intrinsics.areEqual(this.live, lobbyPresentationModel.live) && Intrinsics.areEqual(this.onClickLive, lobbyPresentationModel.onClickLive) && Intrinsics.areEqual(this.onClickCasino, lobbyPresentationModel.onClickCasino) && Intrinsics.areEqual(this.onClickLatrobet, lobbyPresentationModel.onClickLatrobet) && Intrinsics.areEqual(this.promoBlockers, lobbyPresentationModel.promoBlockers) && Intrinsics.areEqual(this.evenListData, lobbyPresentationModel.evenListData) && Intrinsics.areEqual(this.resultOnClickAction, lobbyPresentationModel.resultOnClickAction) && Intrinsics.areEqual(this.onTabClicked, lobbyPresentationModel.onTabClicked) && Intrinsics.areEqual(this.forecastOnClickAction, lobbyPresentationModel.forecastOnClickAction) && Intrinsics.areEqual(this.onClickLeague, lobbyPresentationModel.onClickLeague) && Intrinsics.areEqual(this.forecastHistoryList, lobbyPresentationModel.forecastHistoryList) && Intrinsics.areEqual(this.errorOnClickAction, lobbyPresentationModel.errorOnClickAction) && Intrinsics.areEqual(this.timerText, lobbyPresentationModel.timerText) && Intrinsics.areEqual(this.forecastPendingHistoryItem, lobbyPresentationModel.forecastPendingHistoryItem) && this.isRacingEnabled == lobbyPresentationModel.isRacingEnabled;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    public int hashCode() {
        boolean z = this.isDbLoaded;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Function0<Unit> function0 = this.searchOnClickAction;
        int hashCode = (((i + (function0 == null ? 0 : function0.hashCode())) * 31) + this.smallStories.hashCode()) * 31;
        List<StoriesDataModel.Story> list = this.stories;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        AuthorizedData authorizedData = this.authorizedData;
        int hashCode3 = (hashCode2 + (authorizedData == null ? 0 : authorizedData.hashCode())) * 31;
        UnauthorizedData unauthorizedData = this.unauthorizedData;
        int hashCode4 = (hashCode3 + (unauthorizedData == null ? 0 : unauthorizedData.hashCode())) * 31;
        NumberOfSports numberOfSports = this.preMatch;
        int hashCode5 = (hashCode4 + (numberOfSports == null ? 0 : numberOfSports.hashCode())) * 31;
        Function0<Unit> function02 = this.onClickPreMatch;
        int hashCode6 = (hashCode5 + (function02 == null ? 0 : function02.hashCode())) * 31;
        NumberOfSports numberOfSports2 = this.live;
        int hashCode7 = (hashCode6 + (numberOfSports2 == null ? 0 : numberOfSports2.hashCode())) * 31;
        Function0<Unit> function03 = this.onClickLive;
        int hashCode8 = (hashCode7 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function0<Unit> function04 = this.onClickCasino;
        int hashCode9 = (hashCode8 + (function04 == null ? 0 : function04.hashCode())) * 31;
        Function0<Unit> function05 = this.onClickLatrobet;
        int hashCode10 = (((hashCode9 + (function05 == null ? 0 : function05.hashCode())) * 31) + this.promoBlockers.hashCode()) * 31;
        EventListData eventListData = this.evenListData;
        int hashCode11 = (hashCode10 + (eventListData == null ? 0 : eventListData.hashCode())) * 31;
        Function0<Unit> function06 = this.resultOnClickAction;
        int hashCode12 = (((hashCode11 + (function06 == null ? 0 : function06.hashCode())) * 31) + this.onTabClicked.hashCode()) * 31;
        Function0<Unit> function07 = this.forecastOnClickAction;
        int hashCode13 = (hashCode12 + (function07 == null ? 0 : function07.hashCode())) * 31;
        Function1<LobbyViewModel.Navigation.NavToEventsFragment, Unit> function1 = this.onClickLeague;
        int hashCode14 = (hashCode13 + (function1 == null ? 0 : function1.hashCode())) * 31;
        List<ForecastHistoryDomainModel> list2 = this.forecastHistoryList;
        int hashCode15 = (hashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Function0<Unit> function08 = this.errorOnClickAction;
        int hashCode16 = (hashCode15 + (function08 == null ? 0 : function08.hashCode())) * 31;
        String str = this.timerText;
        int hashCode17 = (hashCode16 + (str == null ? 0 : str.hashCode())) * 31;
        ForecastHistoryDomainModel forecastHistoryDomainModel = this.forecastPendingHistoryItem;
        int hashCode18 = (hashCode17 + (forecastHistoryDomainModel != null ? forecastHistoryDomainModel.hashCode() : 0)) * 31;
        boolean z2 = this.isRacingEnabled;
        return hashCode18 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        boolean z = this.isDbLoaded;
        Function0<Unit> function0 = this.searchOnClickAction;
        List<SmallStory> list = this.smallStories;
        List<StoriesDataModel.Story> list2 = this.stories;
        AuthorizedData authorizedData = this.authorizedData;
        UnauthorizedData unauthorizedData = this.unauthorizedData;
        NumberOfSports numberOfSports = this.preMatch;
        Function0<Unit> function02 = this.onClickPreMatch;
        NumberOfSports numberOfSports2 = this.live;
        Function0<Unit> function03 = this.onClickLive;
        Function0<Unit> function04 = this.onClickCasino;
        Function0<Unit> function05 = this.onClickLatrobet;
        PromoBlockers promoBlockers = this.promoBlockers;
        EventListData eventListData = this.evenListData;
        Function0<Unit> function06 = this.resultOnClickAction;
        Function1<Integer, Unit> function1 = this.onTabClicked;
        Function0<Unit> function07 = this.forecastOnClickAction;
        Function1<LobbyViewModel.Navigation.NavToEventsFragment, Unit> function12 = this.onClickLeague;
        List<ForecastHistoryDomainModel> list3 = this.forecastHistoryList;
        Function0<Unit> function08 = this.errorOnClickAction;
        String str = this.timerText;
        ForecastHistoryDomainModel forecastHistoryDomainModel = this.forecastPendingHistoryItem;
        boolean z2 = this.isRacingEnabled;
        return "LobbyPresentationModel(isDbLoaded=" + z + ", searchOnClickAction=" + function0 + ", smallStories=" + list + ", stories=" + list2 + ", authorizedData=" + authorizedData + ", unauthorizedData=" + unauthorizedData + ", preMatch=" + numberOfSports + ", onClickPreMatch=" + function02 + ", live=" + numberOfSports2 + ", onClickLive=" + function03 + ", onClickCasino=" + function04 + ", onClickLatrobet=" + function05 + ", promoBlockers=" + promoBlockers + ", evenListData=" + eventListData + ", resultOnClickAction=" + function06 + ", onTabClicked=" + function1 + ", forecastOnClickAction=" + function07 + ", onClickLeague=" + function12 + ", forecastHistoryList=" + list3 + ", errorOnClickAction=" + function08 + ", timerText=" + str + ", forecastPendingHistoryItem=" + forecastHistoryDomainModel + ", isRacingEnabled=" + z2 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LobbyPresentationModel(boolean z, Function0<Unit> function0, List<SmallStory> smallStories, List<StoriesDataModel.Story> list, AuthorizedData authorizedData, UnauthorizedData unauthorizedData, NumberOfSports numberOfSports, Function0<Unit> function02, NumberOfSports numberOfSports2, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, PromoBlockers promoBlockers, EventListData eventListData, Function0<Unit> function06, Function1<? super Integer, Unit> onTabClicked, Function0<Unit> function07, Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> function1, List<ForecastHistoryDomainModel> list2, Function0<Unit> function08, String str, ForecastHistoryDomainModel forecastHistoryDomainModel, boolean z2) {
        Intrinsics.checkNotNullParameter(smallStories, "smallStories");
        Intrinsics.checkNotNullParameter(promoBlockers, "promoBlockers");
        Intrinsics.checkNotNullParameter(onTabClicked, "onTabClicked");
        this.isDbLoaded = z;
        this.searchOnClickAction = function0;
        this.smallStories = smallStories;
        this.stories = list;
        this.authorizedData = authorizedData;
        this.unauthorizedData = unauthorizedData;
        this.preMatch = numberOfSports;
        this.onClickPreMatch = function02;
        this.live = numberOfSports2;
        this.onClickLive = function03;
        this.onClickCasino = function04;
        this.onClickLatrobet = function05;
        this.promoBlockers = promoBlockers;
        this.evenListData = eventListData;
        this.resultOnClickAction = function06;
        this.onTabClicked = onTabClicked;
        this.forecastOnClickAction = function07;
        this.onClickLeague = function1;
        this.forecastHistoryList = list2;
        this.errorOnClickAction = function08;
        this.timerText = str;
        this.forecastPendingHistoryItem = forecastHistoryDomainModel;
        this.isRacingEnabled = z2;
    }

    public final boolean isDbLoaded() {
        return this.isDbLoaded;
    }

    public final Function0<Unit> getSearchOnClickAction() {
        return this.searchOnClickAction;
    }

    public /* synthetic */ LobbyPresentationModel(boolean z, Function0 function0, List list, List list2, AuthorizedData authorizedData, UnauthorizedData unauthorizedData, NumberOfSports numberOfSports, Function0 function02, NumberOfSports numberOfSports2, Function0 function03, Function0 function04, Function0 function05, PromoBlockers promoBlockers, EventListData eventListData, Function0 function06, Function1 function1, Function0 function07, Function1 function12, List list3, Function0 function08, String str, ForecastHistoryDomainModel forecastHistoryDomainModel, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? CollectionsKt.listOf((Object[]) new Void[]{null, null, null, null, null, null}) : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : authorizedData, (i & 32) != 0 ? null : unauthorizedData, (i & 64) != 0 ? null : numberOfSports, (i & 128) != 0 ? null : function02, (i & 256) != 0 ? null : numberOfSports2, (i & 512) != 0 ? null : function03, (i & 1024) != 0 ? null : function04, (i & 2048) != 0 ? null : function05, (i & 4096) != 0 ? new PromoBlockers(0L, true, false, false) : promoBlockers, (i & 8192) != 0 ? new EventListData(0, null, null, 7, null) : eventListData, (i & 16384) != 0 ? null : function06, function1, (65536 & i) != 0 ? null : function07, (131072 & i) != 0 ? null : function12, (262144 & i) != 0 ? null : list3, (524288 & i) != 0 ? null : function08, (1048576 & i) != 0 ? null : str, (2097152 & i) != 0 ? null : forecastHistoryDomainModel, (i & 4194304) != 0 ? false : z2);
    }

    public final List<SmallStory> getSmallStories() {
        return this.smallStories;
    }

    public final List<StoriesDataModel.Story> getStories() {
        return this.stories;
    }

    public final AuthorizedData getAuthorizedData() {
        return this.authorizedData;
    }

    public final UnauthorizedData getUnauthorizedData() {
        return this.unauthorizedData;
    }

    public final NumberOfSports getPreMatch() {
        return this.preMatch;
    }

    public final Function0<Unit> getOnClickPreMatch() {
        return this.onClickPreMatch;
    }

    public final NumberOfSports getLive() {
        return this.live;
    }

    public final Function0<Unit> getOnClickLive() {
        return this.onClickLive;
    }

    public final Function0<Unit> getOnClickCasino() {
        return this.onClickCasino;
    }

    public final Function0<Unit> getOnClickLatrobet() {
        return this.onClickLatrobet;
    }

    public final PromoBlockers getPromoBlockers() {
        return this.promoBlockers;
    }

    public final EventListData getEvenListData() {
        return this.evenListData;
    }

    public final Function0<Unit> getResultOnClickAction() {
        return this.resultOnClickAction;
    }

    public final Function1<Integer, Unit> getOnTabClicked() {
        return this.onTabClicked;
    }

    public final Function0<Unit> getForecastOnClickAction() {
        return this.forecastOnClickAction;
    }

    public final Function1<LobbyViewModel.Navigation.NavToEventsFragment, Unit> getOnClickLeague() {
        return this.onClickLeague;
    }

    public final List<ForecastHistoryDomainModel> getForecastHistoryList() {
        return this.forecastHistoryList;
    }

    public final Function0<Unit> getErrorOnClickAction() {
        return this.errorOnClickAction;
    }

    public final String getTimerText() {
        return this.timerText;
    }

    public final ForecastHistoryDomainModel getForecastPendingHistoryItem() {
        return this.forecastPendingHistoryItem;
    }

    public final boolean isRacingEnabled() {
        return this.isRacingEnabled;
    }

    /* compiled from: LobbyPresentationModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$AuthorizedData;", "", "balance", "", "onClick", "Lkotlin/Function0;", "", "onClickDeposit", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getBalance", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getOnClickDeposit", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class AuthorizedData {
        public static final int $stable = 0;
        private final String balance;
        private final Function0<Unit> onClick;
        private final Function0<Unit> onClickDeposit;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AuthorizedData copy$default(AuthorizedData authorizedData, String str, Function0 function0, Function0 function02, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authorizedData.balance;
            }
            if ((i & 2) != 0) {
                function0 = authorizedData.onClick;
            }
            if ((i & 4) != 0) {
                function02 = authorizedData.onClickDeposit;
            }
            return authorizedData.copy(str, function0, function02);
        }

        public final String component1() {
            return this.balance;
        }

        public final Function0<Unit> component2() {
            return this.onClick;
        }

        public final Function0<Unit> component3() {
            return this.onClickDeposit;
        }

        public final AuthorizedData copy(String str, Function0<Unit> onClick, Function0<Unit> onClickDeposit) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onClickDeposit, "onClickDeposit");
            return new AuthorizedData(str, onClick, onClickDeposit);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AuthorizedData) {
                AuthorizedData authorizedData = (AuthorizedData) obj;
                return Intrinsics.areEqual(this.balance, authorizedData.balance) && Intrinsics.areEqual(this.onClick, authorizedData.onClick) && Intrinsics.areEqual(this.onClickDeposit, authorizedData.onClickDeposit);
            }
            return false;
        }

        public int hashCode() {
            String str = this.balance;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.onClick.hashCode()) * 31) + this.onClickDeposit.hashCode();
        }

        public String toString() {
            String str = this.balance;
            Function0<Unit> function0 = this.onClick;
            Function0<Unit> function02 = this.onClickDeposit;
            return "AuthorizedData(balance=" + str + ", onClick=" + function0 + ", onClickDeposit=" + function02 + ")";
        }

        public AuthorizedData(String str, Function0<Unit> onClick, Function0<Unit> onClickDeposit) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(onClickDeposit, "onClickDeposit");
            this.balance = str;
            this.onClick = onClick;
            this.onClickDeposit = onClickDeposit;
        }

        public final String getBalance() {
            return this.balance;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final Function0<Unit> getOnClickDeposit() {
            return this.onClickDeposit;
        }
    }

    /* compiled from: LobbyPresentationModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$UnauthorizedData;", "", "onClick", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class UnauthorizedData {
        public static final int $stable = 0;
        private final Function0<Unit> onClick;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UnauthorizedData copy$default(UnauthorizedData unauthorizedData, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = unauthorizedData.onClick;
            }
            return unauthorizedData.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.onClick;
        }

        public final UnauthorizedData copy(Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new UnauthorizedData(onClick);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UnauthorizedData) && Intrinsics.areEqual(this.onClick, ((UnauthorizedData) obj).onClick);
        }

        public int hashCode() {
            return this.onClick.hashCode();
        }

        public String toString() {
            Function0<Unit> function0 = this.onClick;
            return "UnauthorizedData(onClick=" + function0 + ")";
        }

        public UnauthorizedData(Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.onClick = onClick;
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }
    }

    /* compiled from: LobbyPresentationModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$LiveSportModel;", "", "count", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "", "(ILjava/util/List;)V", "getCount", "()I", "getSports", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class LiveSportModel {
        public static final int $stable = 8;
        private final int count;
        private final List<Long> sports;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LiveSportModel copy$default(LiveSportModel liveSportModel, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = liveSportModel.count;
            }
            if ((i2 & 2) != 0) {
                list = liveSportModel.sports;
            }
            return liveSportModel.copy(i, list);
        }

        public final int component1() {
            return this.count;
        }

        public final List<Long> component2() {
            return this.sports;
        }

        public final LiveSportModel copy(int i, List<Long> sports) {
            Intrinsics.checkNotNullParameter(sports, "sports");
            return new LiveSportModel(i, sports);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LiveSportModel) {
                LiveSportModel liveSportModel = (LiveSportModel) obj;
                return this.count == liveSportModel.count && Intrinsics.areEqual(this.sports, liveSportModel.sports);
            }
            return false;
        }

        public int hashCode() {
            return (this.count * 31) + this.sports.hashCode();
        }

        public String toString() {
            int i = this.count;
            List<Long> list = this.sports;
            return "LiveSportModel(count=" + i + ", sports=" + list + ")";
        }

        public LiveSportModel(int i, List<Long> sports) {
            Intrinsics.checkNotNullParameter(sports, "sports");
            this.count = i;
            this.sports = sports;
        }

        public final int getCount() {
            return this.count;
        }

        public final List<Long> getSports() {
            return this.sports;
        }
    }

    /* compiled from: LobbyPresentationModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$EventListData;", "", "tabLayoutSelected", "", "eventListData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "leagueSport", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/TopLeaguePresentationModel;", "(ILcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/TopLeaguePresentationModel;)V", "getEventListData", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "getLeagueSport", "()Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/TopLeaguePresentationModel;", "getTabLayoutSelected", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class EventListData {
        public static final int $stable = 8;
        private final EventPresentationState eventListData;
        private final TopLeaguePresentationModel leagueSport;
        private final int tabLayoutSelected;

        public EventListData() {
            this(0, null, null, 7, null);
        }

        public static /* synthetic */ EventListData copy$default(EventListData eventListData, int i, EventPresentationState eventPresentationState, TopLeaguePresentationModel topLeaguePresentationModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = eventListData.tabLayoutSelected;
            }
            if ((i2 & 2) != 0) {
                eventPresentationState = eventListData.eventListData;
            }
            if ((i2 & 4) != 0) {
                topLeaguePresentationModel = eventListData.leagueSport;
            }
            return eventListData.copy(i, eventPresentationState, topLeaguePresentationModel);
        }

        public final int component1() {
            return this.tabLayoutSelected;
        }

        public final EventPresentationState component2() {
            return this.eventListData;
        }

        public final TopLeaguePresentationModel component3() {
            return this.leagueSport;
        }

        public final EventListData copy(int i, EventPresentationState eventListData, TopLeaguePresentationModel topLeaguePresentationModel) {
            Intrinsics.checkNotNullParameter(eventListData, "eventListData");
            return new EventListData(i, eventListData, topLeaguePresentationModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EventListData) {
                EventListData eventListData = (EventListData) obj;
                return this.tabLayoutSelected == eventListData.tabLayoutSelected && Intrinsics.areEqual(this.eventListData, eventListData.eventListData) && Intrinsics.areEqual(this.leagueSport, eventListData.leagueSport);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((this.tabLayoutSelected * 31) + this.eventListData.hashCode()) * 31;
            TopLeaguePresentationModel topLeaguePresentationModel = this.leagueSport;
            return hashCode + (topLeaguePresentationModel == null ? 0 : topLeaguePresentationModel.hashCode());
        }

        public String toString() {
            int i = this.tabLayoutSelected;
            EventPresentationState eventPresentationState = this.eventListData;
            TopLeaguePresentationModel topLeaguePresentationModel = this.leagueSport;
            return "EventListData(tabLayoutSelected=" + i + ", eventListData=" + eventPresentationState + ", leagueSport=" + topLeaguePresentationModel + ")";
        }

        public EventListData(int i, EventPresentationState eventListData, TopLeaguePresentationModel topLeaguePresentationModel) {
            Intrinsics.checkNotNullParameter(eventListData, "eventListData");
            this.tabLayoutSelected = i;
            this.eventListData = eventListData;
            this.leagueSport = topLeaguePresentationModel;
        }

        public final int getTabLayoutSelected() {
            return this.tabLayoutSelected;
        }

        public /* synthetic */ EventListData(int i, EventPresentationState.Loading loading, TopLeaguePresentationModel topLeaguePresentationModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? EventPresentationState.Loading.INSTANCE : loading, (i2 & 4) != 0 ? null : topLeaguePresentationModel);
        }

        public final EventPresentationState getEventListData() {
            return this.eventListData;
        }

        public final TopLeaguePresentationModel getLeagueSport() {
            return this.leagueSport;
        }
    }
}
