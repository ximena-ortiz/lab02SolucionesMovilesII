package com.softlabs.bet20.architecture.features.lobby.presentation;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.coroutines.WrapSameVal;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListInterface;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase;
import com.softlabs.bet20.architecture.features.forecast.data.ForecastCacheManager;
import com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastActiveUseCase;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState;
import com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManager;
import com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase;
import com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase;
import com.softlabs.domain.promoBlockers.PromoBlockersManager;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: LobbyViewModel.kt */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001iB]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\u0006\u0010E\u001a\u00020FJ\u0013\u0010G\u001a\u0004\u0018\u00010HH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u0004\u0018\u00010KH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0011\u0010L\u001a\u00020FH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\b\u0010M\u001a\u00020FH\u0002J\u0011\u0010N\u001a\u00020FH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0011\u0010O\u001a\u00020FH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\b\u0010P\u001a\u00020FH\u0002J\b\u0010Q\u001a\u00020FH\u0002J\b\u0010R\u001a\u00020FH\u0002J\b\u0010S\u001a\u00020TH\u0002J\u001b\u0010U\u001a\u00020F2\b\b\u0002\u0010V\u001a\u00020WH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010XJ\u0010\u0010Y\u001a\u00020F2\b\b\u0002\u0010V\u001a\u00020WJ\u0013\u0010Z\u001a\u0004\u0018\u00010[H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0013\u0010\\\u001a\u0004\u0018\u00010[H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0011\u0010]\u001a\u00020^H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0011\u0010_\u001a\u00020FH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010IJ\b\u0010`\u001a\u00020FH\u0014J\u0006\u0010a\u001a\u00020FJ\u0010\u0010b\u001a\u00020F2\u0006\u0010c\u001a\u00020\u001eH\u0002J\u000e\u0010d\u001a\u00020F2\u0006\u0010e\u001a\u00020WJ\b\u0010f\u001a\u00020FH\u0002J\u000e\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020\u001bR\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010&R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010)0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b(\u0010 R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\"\u001a\u0004\b2\u0010 R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\b?\u0010 R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001b0B¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006j"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "sportExUseCase", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;", "lobbyLoaderManager", "Lcom/softlabs/bet20/architecture/features/lobby/domain/LobbyLoaderManager;", "forecastCacheManager", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;", "timerUseCase", "Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userBalanceAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "promoBlockersManager", "Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;", "loadForecastActiveUseCase", "Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastActiveUseCase;", "latrobetManager", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LatrobetManager;", "(Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;Lcom/softlabs/bet20/architecture/features/lobby/domain/LobbyLoaderManager;Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastActiveUseCase;Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LatrobetManager;)V", "_userBalanceFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "disableStatusCodeLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getDisableStatusCodeLiveData", "()Landroidx/lifecycle/MutableLiveData;", "disableStatusCodeLiveData$delegate", "Lkotlin/Lazy;", "eventListUseCase", "Lcom/softlabs/bet20/architecture/features/eventlist/domain/EventListUseCase;", "getEventListUseCase", "()Lcom/softlabs/bet20/architecture/features/eventlist/domain/EventListUseCase;", "eventListUseCase$delegate", "isBetErrorLiveData", "Lcom/softlabs/bet20/architecture/core/common/coroutines/WrapSameVal;", "isBetErrorLiveData$delegate", "lobbyDataFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel;", "getLobbyDataFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "navigationLiveData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "getNavigationLiveData", "navigationLiveData$delegate", "screenName", "getScreenName", "()Ljava/lang/String;", "setScreenName", "(Ljava/lang/String;)V", "tabLayoutSelected", "getTabLayoutSelected", "()I", "setTabLayoutSelected", "(I)V", "topPrematchEventsCountLiveData", "getTopPrematchEventsCountLiveData", "topPrematchEventsCountLiveData$delegate", "userBalanceFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getUserBalanceFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "checkAuthForLobby", "", "createAuthorizedData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$AuthorizedData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUnauthorizedData", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyPresentationModel$UnauthorizedData;", "createUserData", "eventListFlowSubscribe", "getForecastActive", "getLeagueList", "initLobbyLoading", "initObservers", "loadBaseInformation", "loadCalendarData", "Lkotlinx/coroutines/Job;", "loadEventList", "isReloadNeeded", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadEventsData", "loadLineCount", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "loadLiveCount", "loadStories", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStoryList;", "loadTopPrematchEventsCount", "onCleared", "refreshData", "selectTab", "id", "setIsActive", "isActive", "showErrorEvents", "updateBalance", "balance", "Navigation", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LobbyViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final MutableSharedFlow<String> _userBalanceFlow;
    private final AppPrefs appPrefs;
    private final Lazy disableStatusCodeLiveData$delegate;
    private final Lazy eventListUseCase$delegate;
    private final ForecastCacheManager forecastCacheManager;
    private final Lazy isBetErrorLiveData$delegate;
    private final LatrobetManager latrobetManager;
    private final LoadForecastActiveUseCase loadForecastActiveUseCase;
    private final MutableStateFlow<LobbyPresentationModel> lobbyDataFlow;
    private final LobbyLoaderManager lobbyLoaderManager;
    private final Lazy navigationLiveData$delegate;
    private final PromoBlockersManager promoBlockersManager;
    private String screenName;
    private final PreMatchUseCase sportExUseCase;
    private int tabLayoutSelected;
    private final LobbyTimerUseCase timerUseCase;
    private final Lazy topPrematchEventsCountLiveData$delegate;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserBalanceAmountManager userBalanceAmountManager;
    private final SharedFlow<String> userBalanceFlow;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyViewModel(PreMatchUseCase sportExUseCase, LobbyLoaderManager lobbyLoaderManager, ForecastCacheManager forecastCacheManager, LobbyTimerUseCase timerUseCase, UserAlreadyLoggedInManager userAlreadyLoggedInManager, UserBalanceAmountManager userBalanceAmountManager, UserDisableStatusCodeManager userDisableStatusCodeManager, AppPrefs appPrefs, PromoBlockersManager promoBlockersManager, LoadForecastActiveUseCase loadForecastActiveUseCase, LatrobetManager latrobetManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(sportExUseCase, "sportExUseCase");
        Intrinsics.checkNotNullParameter(lobbyLoaderManager, "lobbyLoaderManager");
        Intrinsics.checkNotNullParameter(forecastCacheManager, "forecastCacheManager");
        Intrinsics.checkNotNullParameter(timerUseCase, "timerUseCase");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(userBalanceAmountManager, "userBalanceAmountManager");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(promoBlockersManager, "promoBlockersManager");
        Intrinsics.checkNotNullParameter(loadForecastActiveUseCase, "loadForecastActiveUseCase");
        Intrinsics.checkNotNullParameter(latrobetManager, "latrobetManager");
        this.sportExUseCase = sportExUseCase;
        this.lobbyLoaderManager = lobbyLoaderManager;
        this.forecastCacheManager = forecastCacheManager;
        this.timerUseCase = timerUseCase;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        this.userBalanceAmountManager = userBalanceAmountManager;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.appPrefs = appPrefs;
        this.promoBlockersManager = promoBlockersManager;
        this.loadForecastActiveUseCase = loadForecastActiveUseCase;
        this.latrobetManager = latrobetManager;
        final LobbyViewModel lobbyViewModel = this;
        final LobbyViewModel$eventListUseCase$2 lobbyViewModel$eventListUseCase$2 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListUseCase$2
            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(true);
            }
        };
        this.eventListUseCase$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<EventListUseCase>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final EventListUseCase invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = lobbyViewModel$eventListUseCase$2;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(EventListUseCase.class), qualifier, function0);
            }
        });
        this.lobbyDataFlow = StateFlowKt.MutableStateFlow(new LobbyPresentationModel(false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LobbyViewModel.this.getNavigationLiveData().setValue(LobbyViewModel.Navigation.NavToSearch.INSTANCE);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LobbyViewModel.this.getNavigationLiveData().setValue(LobbyViewModel.Navigation.NavToResult.INSTANCE);
            }
        }, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                LobbyViewModel.this.selectTab(i);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LobbyViewModel.this.getNavigationLiveData().setValue(LobbyViewModel.Navigation.NavToForecast.INSTANCE);
            }
        }, new Function1<Navigation.NavToEventsFragment, Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LobbyViewModel.Navigation.NavToEventsFragment navToEventsFragment) {
                invoke2(navToEventsFragment);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(LobbyViewModel.Navigation.NavToEventsFragment it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LobbyViewModel.this.getNavigationLiveData().setValue(new LobbyViewModel.Navigation.NavToEventsFragment(it.getName(), it.getSportId(), it.getIds()));
            }
        }, null, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$lobbyDataFlow$6
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LobbyViewModel.loadEventsData$default(LobbyViewModel.this, false, 1, null);
            }
        }, null, null, false, 7618557, null));
        this.topPrematchEventsCountLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.navigationLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Navigation>>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<LobbyViewModel.Navigation> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.isBetErrorLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<WrapSameVal<Integer>>>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<WrapSameVal<Integer>> invoke() {
                return new MutableLiveData<>(r1);
            }
        });
        this.screenName = "";
        MutableSharedFlow<String> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 1, BufferOverflow.DROP_OLDEST);
        this._userBalanceFlow = MutableSharedFlow;
        this.userBalanceFlow = FlowKt.asSharedFlow(MutableSharedFlow);
        this.disableStatusCodeLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$special$$inlined$lazyLiveData$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        initObservers();
        initLobbyLoading();
        loadCalendarData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EventListUseCase getEventListUseCase() {
        return (EventListUseCase) this.eventListUseCase$delegate.getValue();
    }

    public final MutableStateFlow<LobbyPresentationModel> getLobbyDataFlow() {
        return this.lobbyDataFlow;
    }

    public final MutableLiveData<Integer> getTopPrematchEventsCountLiveData() {
        return (MutableLiveData) this.topPrematchEventsCountLiveData$delegate.getValue();
    }

    public final MutableLiveData<Navigation> getNavigationLiveData() {
        return (MutableLiveData) this.navigationLiveData$delegate.getValue();
    }

    public final int getTabLayoutSelected() {
        return this.tabLayoutSelected;
    }

    public final void setTabLayoutSelected(int i) {
        this.tabLayoutSelected = i;
    }

    public final MutableLiveData<WrapSameVal<Integer>> isBetErrorLiveData() {
        return (MutableLiveData) this.isBetErrorLiveData$delegate.getValue();
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final SharedFlow<String> getUserBalanceFlow() {
        return this.userBalanceFlow;
    }

    public final MutableLiveData<Integer> getDisableStatusCodeLiveData() {
        return (MutableLiveData) this.disableStatusCodeLiveData$delegate.getValue();
    }

    private final Job loadCalendarData() {
        return BaseArcViewModel.io$default(this, this, null, new LobbyViewModel$loadCalendarData$1(this, null), 1, null);
    }

    private final void initObservers() {
        LobbyViewModel lobbyViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$5(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$6(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$7(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(lobbyViewModel), null, null, new LobbyViewModel$initObservers$8(this, null), 3, null);
        eventListFlowSubscribe();
    }

    private final void eventListFlowSubscribe() {
        final MutableStateFlow<EventState> eventListStateFlow = getEventListUseCase().getEventListStateFlow();
        FlowKt.launchIn(FlowKt.onEach(new Flow<EventPresentationState>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventPresentationState> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes6.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ LobbyViewModel this$0;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$$inlined$map$1$2", f = "LobbyViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes6.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, LobbyViewModel lobbyViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = lobbyViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r23, kotlin.coroutines.Continuation r24) {
                    /*
                        Method dump skipped, instructions count: 258
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$eventListFlowSubscribe$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new LobbyViewModel$eventListFlowSubscribe$2(this, null)), getCoroutineScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createAuthorizedData(kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel.AuthorizedData> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$1 r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$1 r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L53
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager r5 = r4.userAlreadyLoggedInManager
            boolean r5 = r5.isAuth()
            if (r5 == 0) goto L6d
            com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager r5 = r4.userBalanceAmountManager
            kotlinx.coroutines.flow.Flow r5 = r5.getBalanceFlow()
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r5, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            r0 = r4
        L53:
            com.softlabs.userinfo.domain.user.domain.UserBalanceAmount r5 = (com.softlabs.userinfo.domain.user.domain.UserBalanceAmount) r5
            java.lang.String r5 = r5.getBalance()
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$2 r1 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$2
            r1.<init>()
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$3 r2 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createAuthorizedData$3
            r2.<init>()
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel$AuthorizedData r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyPresentationModel$AuthorizedData
            r0.<init>(r5, r1, r2)
            goto L6e
        L6d:
            r0 = 0
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.createAuthorizedData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createUnauthorizedData(Continuation<? super LobbyPresentationModel.UnauthorizedData> continuation) {
        if (this.userAlreadyLoggedInManager.isAuth()) {
            return null;
        }
        return new LobbyPresentationModel.UnauthorizedData(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$createUnauthorizedData$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LobbyViewModel.this.getNavigationLiveData().setValue(LobbyViewModel.Navigation.NavToRegistrationDialog.INSTANCE);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlinx.coroutines.flow.MutableStateFlow] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a6 -> B:13:0x0045). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createUserData(kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.createUserData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void checkAuthForLobby() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LobbyViewModel$checkAuthForLobby$1(this, null), 3, null);
    }

    private final void initLobbyLoading() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LobbyViewModel$initLobbyLoading$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTopPrematchEventsCount(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadTopPrematchEventsCount$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadTopPrematchEventsCount$1 r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadTopPrematchEventsCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadTopPrematchEventsCount$1 r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadTopPrematchEventsCount$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4b
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase r5 = r4.getEventListUseCase()
            com.softlabs.network.model.response.events.EventStatus r2 = com.softlabs.network.model.response.events.EventStatus.LINE
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getTopPrematchEventsCount(r3, r2, r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            r0 = r4
        L4b:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            androidx.lifecycle.MutableLiveData r0 = r0.getTopPrematchEventsCountLiveData()
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            r0.postValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.loadTopPrematchEventsCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getForecastActive(Continuation<? super Unit> continuation) {
        Object execute = this.loadForecastActiveUseCase.execute(ForecastActiveLoadingState.FROM_LOBBY, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorEvents() {
        LobbyPresentationModel value;
        LobbyPresentationModel lobbyPresentationModel;
        LobbyPresentationModel.EventListData evenListData;
        MutableStateFlow<LobbyPresentationModel> mutableStateFlow = this.lobbyDataFlow;
        do {
            value = mutableStateFlow.getValue();
            lobbyPresentationModel = value;
            evenListData = lobbyPresentationModel.getEvenListData();
        } while (!mutableStateFlow.compareAndSet(value, LobbyPresentationModel.copy$default(lobbyPresentationModel, false, null, null, null, null, null, null, null, null, null, null, null, null, evenListData != null ? LobbyPresentationModel.EventListData.copy$default(evenListData, 0, EventPresentationState.Error.INSTANCE, null, 5, null) : null, null, null, null, null, null, null, null, null, false, 8380415, null)));
    }

    public final void setIsActive(boolean z) {
        getEventListUseCase().setIsActive(z);
    }

    public final void updateBalance(String balance) {
        LobbyPresentationModel value;
        LobbyPresentationModel lobbyPresentationModel;
        LobbyPresentationModel.AuthorizedData authorizedData;
        Intrinsics.checkNotNullParameter(balance, "balance");
        MutableStateFlow<LobbyPresentationModel> mutableStateFlow = this.lobbyDataFlow;
        do {
            value = mutableStateFlow.getValue();
            lobbyPresentationModel = value;
            authorizedData = lobbyPresentationModel.getAuthorizedData();
        } while (!mutableStateFlow.compareAndSet(value, LobbyPresentationModel.copy$default(lobbyPresentationModel, false, null, null, null, authorizedData != null ? LobbyPresentationModel.AuthorizedData.copy$default(authorizedData, balance, null, null, 6, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 8388591, null)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object loadEventList$default(LobbyViewModel lobbyViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return lobbyViewModel.loadEventList(z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadEventList(boolean z, Continuation<? super Unit> continuation) {
        Object eventList$default = EventListInterface.DefaultImpls.getEventList$default(getEventListUseCase(), Boxing.boxBoolean(true), this.tabLayoutSelected == 0 ? EventStatus.ONLINE : EventStatus.LINE, null, null, null, z, false, null, null, continuation, 472, null);
        return eventList$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? eventList$default : Unit.INSTANCE;
    }

    public final void refreshData() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LobbyViewModel$refreshData$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getLeagueList(Continuation<? super Unit> continuation) {
        Object topLeagueData = this.sportExUseCase.getTopLeagueData(continuation);
        return topLeagueData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? topLeagueData : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLiveCount(kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLiveCount$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLiveCount$1 r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLiveCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLiveCount$1 r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLiveCount$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7c
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel r2 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager r7 = r6.lobbyLoaderManager
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.loadSportMenuLiveWithAttempts(r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            r2 = r6
        L4e:
            com.softlabs.core.domain.OperationStatus r7 = (com.softlabs.core.domain.OperationStatus) r7
            boolean r4 = r7 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r4 == 0) goto L5d
            com.softlabs.core.domain.OperationStatus$Success r7 = (com.softlabs.core.domain.OperationStatus.Success) r7
            java.lang.Object r7 = r7.getData()
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r7 = (com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports) r7
            goto L83
        L5d:
            boolean r4 = r7 instanceof com.softlabs.core.domain.OperationStatus.Error
            r5 = 0
            if (r4 == 0) goto L82
            kotlinx.coroutines.flow.MutableSharedFlow r2 = r2.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r4 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            com.softlabs.core.domain.OperationStatus$Error r7 = (com.softlabs.core.domain.OperationStatus.Error) r7
            java.lang.String r7 = r7.getErrorMessage()
            r4.<init>(r7)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r2.emit(r4, r0)
            if (r7 != r1) goto L7c
            return r1
        L7c:
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r7 = new com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports
            r7.<init>()
            goto L83
        L82:
            r7 = r5
        L83:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.loadLiveCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLineCount(kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLineCount$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLineCount$1 r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLineCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLineCount$1 r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadLineCount$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7c
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel r2 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager r7 = r6.lobbyLoaderManager
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.loadSportMenuLineWithAttempts(r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            r2 = r6
        L4e:
            com.softlabs.core.domain.OperationStatus r7 = (com.softlabs.core.domain.OperationStatus) r7
            boolean r4 = r7 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r4 == 0) goto L5d
            com.softlabs.core.domain.OperationStatus$Success r7 = (com.softlabs.core.domain.OperationStatus.Success) r7
            java.lang.Object r7 = r7.getData()
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r7 = (com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports) r7
            goto L83
        L5d:
            boolean r4 = r7 instanceof com.softlabs.core.domain.OperationStatus.Error
            r5 = 0
            if (r4 == 0) goto L82
            kotlinx.coroutines.flow.MutableSharedFlow r2 = r2.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r4 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            com.softlabs.core.domain.OperationStatus$Error r7 = (com.softlabs.core.domain.OperationStatus.Error) r7
            java.lang.String r7 = r7.getErrorMessage()
            r4.<init>(r7)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r2.emit(r4, r0)
            if (r7 != r1) goto L7c
            return r1
        L7c:
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r7 = new com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports
            r7.<init>()
            goto L83
        L82:
            r7 = r5
        L83:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.loadLineCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadStories(kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadStories$1
            if (r0 == 0) goto L14
            r0 = r8
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadStories$1 r0 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadStories$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadStories$1 r0 = new com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel$loadStories$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel r2 = (com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager r8 = r7.lobbyLoaderManager
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r8.loadStoriesWithAttempts(r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            r2 = r7
        L50:
            com.softlabs.core.domain.OperationStatus r8 = (com.softlabs.core.domain.OperationStatus) r8
            boolean r5 = r8 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r5 == 0) goto L5f
            com.softlabs.core.domain.OperationStatus$Success r8 = (com.softlabs.core.domain.OperationStatus.Success) r8
            java.lang.Object r8 = r8.getData()
            com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList r8 = (com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList) r8
            goto L8c
        L5f:
            boolean r5 = r8 instanceof com.softlabs.core.domain.OperationStatus.Error
            if (r5 == 0) goto L83
            kotlinx.coroutines.flow.MutableSharedFlow r2 = r2.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r5 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            com.softlabs.core.domain.OperationStatus$Error r8 = (com.softlabs.core.domain.OperationStatus.Error) r8
            java.lang.String r8 = r8.getErrorMessage()
            r5.<init>(r8)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r8 = r2.emit(r5, r0)
            if (r8 != r1) goto L7d
            return r1
        L7d:
            com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList r8 = new com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList
            r8.<init>(r6, r6, r3, r6)
            goto L8c
        L83:
            boolean r8 = r8 instanceof com.softlabs.core.domain.OperationStatus.Loading
            if (r8 == 0) goto L8d
            com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList r8 = new com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList
            r8.<init>(r6, r6, r3, r6)
        L8c:
            return r8
        L8d:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel.loadStories(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadBaseInformation() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LobbyViewModel$loadBaseInformation$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectTab(int i) {
        this.tabLayoutSelected = i;
        loadEventsData$default(this, false, 1, null);
    }

    public static /* synthetic */ void loadEventsData$default(LobbyViewModel lobbyViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        lobbyViewModel.loadEventsData(z);
    }

    public final void loadEventsData(boolean z) {
        LobbyPresentationModel.EventListData eventListData;
        MutableStateFlow<LobbyPresentationModel> mutableStateFlow = this.lobbyDataFlow;
        while (true) {
            LobbyPresentationModel value = mutableStateFlow.getValue();
            LobbyPresentationModel lobbyPresentationModel = value;
            LobbyPresentationModel.EventListData evenListData = lobbyPresentationModel.getEvenListData();
            if (evenListData != null) {
                eventListData = LobbyPresentationModel.EventListData.copy$default(evenListData, this.tabLayoutSelected, EventPresentationState.Loading.INSTANCE, null, 4, null);
            } else {
                eventListData = null;
            }
            if (mutableStateFlow.compareAndSet(value, LobbyPresentationModel.copy$default(lobbyPresentationModel, false, null, null, null, null, null, null, null, null, null, null, null, null, eventListData, null, null, null, null, null, null, null, null, false, 8380415, null))) {
                BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new LobbyViewModel$loadEventsData$2(this, z, null), 3, null);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        getEventListUseCase().onCleared();
        super.onCleared();
    }

    /* compiled from: LobbyViewModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\f\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "", "()V", "NavToCasino", "NavToDeposit", "NavToEventsFragment", "NavToForecast", "NavToFullEvent", "NavToLatrobet", "NavToLive", "NavToLogin", "NavToRegistrationDialog", "NavToResult", "NavToSearch", "NavToSport", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToCasino;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToDeposit;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToEventsFragment;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToForecast;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToFullEvent;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLatrobet;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLive;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLogin;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToRegistrationDialog;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToResult;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToSearch;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToSport;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static abstract class Navigation {
        public static final int $stable = 0;

        public /* synthetic */ Navigation(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToSearch;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToSearch extends Navigation {
            public static final int $stable = 0;
            public static final NavToSearch INSTANCE = new NavToSearch();

            private NavToSearch() {
                super(null);
            }
        }

        private Navigation() {
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToFullEvent;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", GlobalKt.ARG_EVENT_ID, "", "isHideFab", "", "broadcastLink", "", "isTop", "isLiveTop", "(JZLjava/lang/String;ZZ)V", "getBroadcastLink", "()Ljava/lang/String;", "getEventId", "()J", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToFullEvent extends Navigation {
            public static final int $stable = 0;
            private final String broadcastLink;
            private final long eventId;
            private final boolean isHideFab;
            private final boolean isLiveTop;
            private final boolean isTop;

            public static /* synthetic */ NavToFullEvent copy$default(NavToFullEvent navToFullEvent, long j, boolean z, String str, boolean z2, boolean z3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = navToFullEvent.eventId;
                }
                long j2 = j;
                if ((i & 2) != 0) {
                    z = navToFullEvent.isHideFab;
                }
                boolean z4 = z;
                if ((i & 4) != 0) {
                    str = navToFullEvent.broadcastLink;
                }
                String str2 = str;
                if ((i & 8) != 0) {
                    z2 = navToFullEvent.isTop;
                }
                boolean z5 = z2;
                if ((i & 16) != 0) {
                    z3 = navToFullEvent.isLiveTop;
                }
                return navToFullEvent.copy(j2, z4, str2, z5, z3);
            }

            public final long component1() {
                return this.eventId;
            }

            public final boolean component2() {
                return this.isHideFab;
            }

            public final String component3() {
                return this.broadcastLink;
            }

            public final boolean component4() {
                return this.isTop;
            }

            public final boolean component5() {
                return this.isLiveTop;
            }

            public final NavToFullEvent copy(long j, boolean z, String str, boolean z2, boolean z3) {
                return new NavToFullEvent(j, z, str, z2, z3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof NavToFullEvent) {
                    NavToFullEvent navToFullEvent = (NavToFullEvent) obj;
                    return this.eventId == navToFullEvent.eventId && this.isHideFab == navToFullEvent.isHideFab && Intrinsics.areEqual(this.broadcastLink, navToFullEvent.broadcastLink) && this.isTop == navToFullEvent.isTop && this.isLiveTop == navToFullEvent.isLiveTop;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public int hashCode() {
                int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
                boolean z = this.isHideFab;
                int i = z;
                if (z != 0) {
                    i = 1;
                }
                int i2 = (m + i) * 31;
                String str = this.broadcastLink;
                int hashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
                boolean z2 = this.isTop;
                int i3 = z2;
                if (z2 != 0) {
                    i3 = 1;
                }
                int i4 = (hashCode + i3) * 31;
                boolean z3 = this.isLiveTop;
                return i4 + (z3 ? 1 : z3 ? 1 : 0);
            }

            public String toString() {
                long j = this.eventId;
                boolean z = this.isHideFab;
                String str = this.broadcastLink;
                boolean z2 = this.isTop;
                boolean z3 = this.isLiveTop;
                return "NavToFullEvent(eventId=" + j + ", isHideFab=" + z + ", broadcastLink=" + str + ", isTop=" + z2 + ", isLiveTop=" + z3 + ")";
            }

            public /* synthetic */ NavToFullEvent(long j, boolean z, String str, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, z, (i & 4) != 0 ? null : str, z2, z3);
            }

            public final long getEventId() {
                return this.eventId;
            }

            public final boolean isHideFab() {
                return this.isHideFab;
            }

            public final String getBroadcastLink() {
                return this.broadcastLink;
            }

            public final boolean isTop() {
                return this.isTop;
            }

            public final boolean isLiveTop() {
                return this.isLiveTop;
            }

            public NavToFullEvent(long j, boolean z, String str, boolean z2, boolean z3) {
                super(null);
                this.eventId = j;
                this.isHideFab = z;
                this.broadcastLink = str;
                this.isTop = z2;
                this.isLiveTop = z3;
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLive;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToLive extends Navigation {
            public static final int $stable = 0;
            public static final NavToLive INSTANCE = new NavToLive();

            private NavToLive() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToSport;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToSport extends Navigation {
            public static final int $stable = 0;
            public static final NavToSport INSTANCE = new NavToSport();

            private NavToSport() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToDeposit;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToDeposit extends Navigation {
            public static final int $stable = 0;
            public static final NavToDeposit INSTANCE = new NavToDeposit();

            private NavToDeposit() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToCasino;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToCasino extends Navigation {
            public static final int $stable = 0;
            public static final NavToCasino INSTANCE = new NavToCasino();

            private NavToCasino() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToResult;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToResult extends Navigation {
            public static final int $stable = 0;
            public static final NavToResult INSTANCE = new NavToResult();

            private NavToResult() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToForecast;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToForecast extends Navigation {
            public static final int $stable = 0;
            public static final NavToForecast INSTANCE = new NavToForecast();

            private NavToForecast() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLogin;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToLogin extends Navigation {
            public static final int $stable = 0;
            public static final NavToLogin INSTANCE = new NavToLogin();

            private NavToLogin() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToRegistrationDialog;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToRegistrationDialog extends Navigation {
            public static final int $stable = 0;
            public static final NavToRegistrationDialog INSTANCE = new NavToRegistrationDialog();

            private NavToRegistrationDialog() {
                super(null);
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToEventsFragment;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "name", "", GlobalKt.ARG_SPORT_ID, "", "ids", "(Ljava/lang/String;JJ)V", "getIds", "()J", "getName", "()Ljava/lang/String;", "getSportId", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToEventsFragment extends Navigation {
            public static final int $stable = 0;
            private final long ids;
            private final String name;
            private final long sportId;

            public final String getName() {
                return this.name;
            }

            public final long getSportId() {
                return this.sportId;
            }

            public final long getIds() {
                return this.ids;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavToEventsFragment(String name, long j, long j2) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.sportId = j;
                this.ids = j2;
            }
        }

        /* compiled from: LobbyViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation$NavToLatrobet;", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/LobbyViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToLatrobet extends Navigation {
            public static final int $stable = 0;
            public static final NavToLatrobet INSTANCE = new NavToLatrobet();

            private NavToLatrobet() {
                super(null);
            }
        }
    }
}
