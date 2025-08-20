package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase;
import com.softlabs.bet20.architecture.features.coupon.domain.EventType;
import com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventDomainModel;
import com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ActionBarGeneralPresentationModel;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.market.domain.MarketUseCase;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.socket.domain.events.SubscriptionEventType;
import com.softlabs.socket.domain.model.BroadcastState;
import com.softlabs.socket.domain.model.SportApiStatus;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: FullEventViewModel.kt */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\u000e\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WJ\u0018\u0010X\u001a\u00020U2\u0006\u0010Y\u001a\u0002072\u0006\u0010Z\u001a\u000207H\u0002J\b\u0010[\u001a\u00020UH\u0002J\u0006\u0010\\\u001a\u00020UJ\u0006\u0010]\u001a\u00020UJ\u0006\u0010^\u001a\u00020+J\u0013\u0010_\u001a\u0004\u0018\u00010`H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010aJ\u0015\u0010b\u001a\u00020U2\b\u0010>\u001a\u0004\u0018\u00010?¢\u0006\u0002\u0010cJ\u0016\u0010d\u001a\u00020U2\u0006\u0010e\u001a\u00020W2\u0006\u0010d\u001a\u00020+J\u001a\u0010f\u001a\u0004\u0018\u00010g2\b\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010i\u001a\u000207J\u000e\u0010j\u001a\u00020+2\u0006\u0010e\u001a\u00020WJ-\u0010k\u001a\u00020U2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u0001032\u0006\u0010o\u001a\u00020+H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010pJ\b\u0010q\u001a\u00020UH\u0014J\u000e\u0010r\u001a\u00020U2\u0006\u0010s\u001a\u00020+J\u0016\u0010t\u001a\u00020U2\u0006\u0010>\u001a\u00020?2\u0006\u0010u\u001a\u000207J\u0006\u0010v\u001a\u00020UJ\u0010\u0010w\u001a\u00020U2\u0006\u0010>\u001a\u00020?H\u0002J\u001c\u0010x\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010y*\n\u0012\u0004\u0012\u00020z\u0018\u00010yH\u0002R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b'\u0010(R!\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b,\u0010\"R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R!\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b4\u0010\"R!\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b8\u0010\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010$\u001a\u0004\b<\u0010\"R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010E\u001a\b\u0012\u0004\u0012\u00020+0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bE\u0010\"R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020+0\u001a¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\"R!\u0010H\u001a\b\u0012\u0004\u0012\u00020+0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010$\u001a\u0004\bI\u0010\"R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0L¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010O\u001a\u001e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020Q0Pj\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020Q`RX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u000207X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006{"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "fullEventUseCase", "Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "couponUseCase", "Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponUseCase;", "marketUseCase", "Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "socketDataStore", "Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "networkManager", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "(Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventUseCase;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponUseCase;Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/bet20/architecture/core/network/NetworkManager;)V", "_broadcastLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/socket/domain/model/BroadcastState;", "_networkStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "actionBarData", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarGeneralPresentationModel;", "getActionBarData", "()Landroidx/lifecycle/MutableLiveData;", "actionBarData$delegate", "Lkotlin/Lazy;", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "apiStatusIsEnable", "", "getApiStatusIsEnable", "apiStatusIsEnable$delegate", "broadcastLiveData", "Landroidx/lifecycle/LiveData;", "getBroadcastLiveData", "()Landroidx/lifecycle/LiveData;", "couponDataLiveData", "Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponDomainModel;", "getCouponDataLiveData", "couponDataLiveData$delegate", "couponError", "", "getCouponError", "couponError$delegate", "eventData", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventPresentationModel;", "getEventData", "eventData$delegate", GlobalKt.ARG_EVENT_ID, "", "getEventId", "()J", "setEventId", "(J)V", "isFirstTimeSubscribed", "isNoMarkets", "isNoMarkets$delegate", "isPrematchLiveData", "loadingStatus", "getLoadingStatus", "loadingStatus$delegate", "networkStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", FullLeagueRepositoryKt.RELATION_SPORTS, "Ljava/util/HashMap;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "Lkotlin/collections/HashMap;", ViewHierarchyNode.JsonKeys.TAG, "addCoupon", "", "data", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "animateShowMarketButton", GlobalKt.ARG_TITLE, "groupName", "clearAnimationForMarketsShown", "clearEventData", "deleteCoupon", "getIsNeedToSelectLiveVideoTab", "getUserDisableStatusCodeManager", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initEventId", "(Ljava/lang/Long;)V", "isShowLoading", "couponAddRequestData", "makeDiffForOdds", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/BetsOneGroup;", "currentModel", "tabName", "makeNotBet", "map", "fullEventDomainModel", "Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventDomainModel;", "couponDomainModel", "isApiStatusEnabled", "(Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventDomainModel;Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponDomainModel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "setIsNeedToSelectLiveVideoTab", "isSelected", "setNewBroadcastLink", "link", "startLoading", "subscribeForBroadcastState", "revokeOddsAnimationForBets", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBet;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<BroadcastState> _broadcastLiveData;
    private final MutableStateFlow<NetworkManager.NetworkState> _networkStateFlow;
    private final Lazy actionBarData$delegate;
    private final Lazy amplitudeUtils$delegate;
    private final Lazy apiStatusIsEnable$delegate;
    private final AppPrefs appPrefs;
    private final AppTranslationsManager appTranslationsManager;
    private final LiveData<BroadcastState> broadcastLiveData;
    private final Lazy couponDataLiveData$delegate;
    private final Lazy couponError$delegate;
    private final CouponUseCase couponUseCase;
    private final Lazy eventData$delegate;
    private long eventId;
    private final FullEventUseCase fullEventUseCase;
    private boolean isFirstTimeSubscribed;
    private final Lazy isNoMarkets$delegate;
    private final MutableLiveData<Boolean> isPrematchLiveData;
    private final Lazy loadingStatus$delegate;
    private final MarketUseCase marketUseCase;
    private final NetworkManager networkManager;
    private final StateFlow<NetworkManager.NetworkState> networkStateFlow;
    private final ResourceProvider resourceProvider;
    private final SettingsUseCase settingsUseCase;
    private final SocketDataStore socketDataStore;
    private HashMap<Long, Sport> sports;
    private final String tag;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventViewModel(FullEventUseCase fullEventUseCase, ResourceProvider resourceProvider, CouponUseCase couponUseCase, MarketUseCase marketUseCase, AppTranslationsManager appTranslationsManager, SettingsUseCase settingsUseCase, SocketDataStore socketDataStore, UserDisableStatusCodeManager userDisableStatusCodeManager, UserAlreadyLoggedInManager userAlreadyLoggedInManager, AppPrefs appPrefs, NetworkManager networkManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(fullEventUseCase, "fullEventUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(couponUseCase, "couponUseCase");
        Intrinsics.checkNotNullParameter(marketUseCase, "marketUseCase");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        Intrinsics.checkNotNullParameter(socketDataStore, "socketDataStore");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.fullEventUseCase = fullEventUseCase;
        this.resourceProvider = resourceProvider;
        this.couponUseCase = couponUseCase;
        this.marketUseCase = marketUseCase;
        this.appTranslationsManager = appTranslationsManager;
        this.settingsUseCase = settingsUseCase;
        this.socketDataStore = socketDataStore;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        this.appPrefs = appPrefs;
        this.networkManager = networkManager;
        this.tag = "FullEventViewModel";
        this.couponDataLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<CouponDomainModel>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<CouponDomainModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.eventData$delegate = LazyKt.lazy(new Function0<MutableLiveData<FullEventPresentationModel>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<FullEventPresentationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.loadingStatus$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(r1);
            }
        });
        this.apiStatusIsEnable$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.couponError$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        final FullEventViewModel fullEventViewModel = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), qualifier, function0);
            }
        });
        this.actionBarData$delegate = LazyKt.lazy(new Function0<MutableLiveData<ActionBarGeneralPresentationModel>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<ActionBarGeneralPresentationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.isFirstTimeSubscribed = true;
        this.eventId = -1L;
        this.isNoMarkets$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$special$$inlined$lazyLiveData$7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.sports = new HashMap<>();
        MutableStateFlow<NetworkManager.NetworkState> MutableStateFlow = StateFlowKt.MutableStateFlow(NetworkManager.NetworkState.DEFAULT);
        this._networkStateFlow = MutableStateFlow;
        this.networkStateFlow = MutableStateFlow;
        this.isPrematchLiveData = new MutableLiveData<>(false);
        MutableLiveData<BroadcastState> mutableLiveData = new MutableLiveData<>();
        this._broadcastLiveData = mutableLiveData;
        this.broadcastLiveData = mutableLiveData;
        FlowKt.launchIn(FlowKt.onEach(socketDataStore.getApiStatusFlow(), new AnonymousClass1(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(fullEventUseCase.getSportsFlow(), new AnonymousClass2(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(fullEventUseCase.getEventFlow(), new AnonymousClass3(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(couponUseCase.getCouponFlow(), new AnonymousClass4(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(couponUseCase.isCriticalErrorFlow(), new AnonymousClass5(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(fullEventUseCase.getErrorMessage(), new AnonymousClass6(null)), getCoroutineScope());
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass7(null), 3, null);
    }

    public final MutableLiveData<CouponDomainModel> getCouponDataLiveData() {
        return (MutableLiveData) this.couponDataLiveData$delegate.getValue();
    }

    public final MutableLiveData<FullEventPresentationModel> getEventData() {
        return (MutableLiveData) this.eventData$delegate.getValue();
    }

    public final MutableLiveData<Boolean> getLoadingStatus() {
        return (MutableLiveData) this.loadingStatus$delegate.getValue();
    }

    public final MutableLiveData<Boolean> getApiStatusIsEnable() {
        return (MutableLiveData) this.apiStatusIsEnable$delegate.getValue();
    }

    public final MutableLiveData<String> getCouponError() {
        return (MutableLiveData) this.couponError$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    public final MutableLiveData<ActionBarGeneralPresentationModel> getActionBarData() {
        return (MutableLiveData) this.actionBarData$delegate.getValue();
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final void setEventId(long j) {
        this.eventId = j;
    }

    public final MutableLiveData<Boolean> isNoMarkets() {
        return (MutableLiveData) this.isNoMarkets$delegate.getValue();
    }

    public final StateFlow<NetworkManager.NetworkState> getNetworkStateFlow() {
        return this.networkStateFlow;
    }

    public final MutableLiveData<Boolean> isPrematchLiveData() {
        return this.isPrematchLiveData;
    }

    public final LiveData<BroadcastState> getBroadcastLiveData() {
        return this.broadcastLiveData;
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/SportApiStatus;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$1", f = "FullEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<SportApiStatus, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SportApiStatus sportApiStatus, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sportApiStatus, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FullEventViewModel.this.getApiStatusIsEnable().postValue(Boxing.boxBoolean(((SportApiStatus) this.L$0).isEnabled()));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u0003H\u008a@"}, d2 = {"Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "Lkotlin/collections/HashMap;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$2", f = "FullEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<HashMap<Long, Sport>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HashMap<Long, Sport> hashMap, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(hashMap, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FullEventViewModel.this.sports = (HashMap) this.L$0;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/domain/FullEventDomainModel;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$3", f = "FullEventViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<FullEventDomainModel, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FullEventDomainModel fullEventDomainModel, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(fullEventDomainModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FullEventViewModel fullEventViewModel = FullEventViewModel.this;
                this.label = 1;
                if (fullEventViewModel.map((FullEventDomainModel) this.L$0, fullEventViewModel.couponUseCase.getCouponFlow().getValue(), FullEventViewModel.this.socketDataStore.getApiStatus().isEnabled(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponDomainModel;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$4", f = "FullEventViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CouponDomainModel, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CouponDomainModel couponDomainModel, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(couponDomainModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CouponDomainModel couponDomainModel = (CouponDomainModel) this.L$0;
                FullEventViewModel.this.getCouponDataLiveData().postValue(couponDomainModel);
                FullEventViewModel fullEventViewModel = FullEventViewModel.this;
                this.label = 1;
                if (fullEventViewModel.map(fullEventViewModel.fullEventUseCase.getEventFlow().getValue(), couponDomainModel, FullEventViewModel.this.socketDataStore.getApiStatus().isEnabled(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$5", f = "FullEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass5 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            if (str != null) {
                FullEventViewModel.this.getCouponError().postValue(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$6", f = "FullEventViewModel.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass6 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                if (str != null) {
                    MutableSharedFlow<ErrorMessageResourceType> errorMessageFlow = FullEventViewModel.this.getErrorMessageFlow();
                    ErrorMessageResourceType.Message message = new ErrorMessageResourceType.Message(str);
                    this.label = 1;
                    if (errorMessageFlow.emit(message, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FullEventViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$7", f = "FullEventViewModel.kt", i = {}, l = {116, 116}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.stateIn(FullEventViewModel.this.networkManager.getNetworkStateFlow(), FullEventViewModel.this.getCoroutineScope(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            } else {
                ResultKt.throwOnFailure(obj);
            }
            final FullEventViewModel fullEventViewModel = FullEventViewModel.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<NetworkManager.NetworkState>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel.7.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(NetworkManager.NetworkState networkState, Continuation continuation) {
                    return emit2(networkState, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
                    Object emit = FullEventViewModel.this._networkStateFlow.emit(networkState, continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void setNewBroadcastLink(long j, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.fullEventUseCase.setNewBroadcastLinkToEvent(j, link);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object map(com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventDomainModel r25, com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel r26, boolean r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel.map(com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventDomainModel, com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void initEventId(Long l) {
        if (l != null) {
            this.eventId = l.longValue();
        } else if (this.eventId == -1) {
            this.eventId = 0L;
        }
        this.isFirstTimeSubscribed = false;
        this.fullEventUseCase.subscribeOnEvents(this.eventId, SubscriptionEventType.EVENT.getId());
        subscribeForBroadcastState(this.eventId);
        startLoading();
    }

    private final void subscribeForBroadcastState(long j) {
        FlowKt.launchIn(FlowKt.onEach(this.socketDataStore.subscribeForBroadcast(j, SubscriptionEventType.EVENT.getId()), new FullEventViewModel$subscribeForBroadcastState$1(this, null)), getCoroutineScope());
    }

    public final void startLoading() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new FullEventViewModel$startLoading$1(this, null), 3, null);
    }

    public final void deleteCoupon() {
        getAmplitudeUtils().betOutcomeDelete();
        this.couponUseCase.deleteCoupon(this.eventId, Integer.valueOf(EventType.EVENT.getId()));
    }

    public final void addCoupon(CouponAddRequestData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new FullEventViewModel$addCoupon$1(this, data, null), 3, null);
    }

    public final void setIsNeedToSelectLiveVideoTab(boolean z) {
        this.appPrefs.isNeedToSelectLiveTab().set(Boolean.valueOf(z));
    }

    public final boolean getIsNeedToSelectLiveVideoTab() {
        return this.appPrefs.isNeedToSelectLiveTab().get().booleanValue();
    }

    public final void isShowLoading(CouponAddRequestData couponAddRequestData, boolean z) {
        List<BetsOneGroup> betsOneGroup;
        List<FullEventBet> bets;
        Intrinsics.checkNotNullParameter(couponAddRequestData, "couponAddRequestData");
        FullEventPresentationModel value = getEventData().getValue();
        if (value != null && (betsOneGroup = value.getBetsOneGroup()) != null) {
            for (BetsOneGroup betsOneGroup2 : betsOneGroup) {
                for (FullEventBetsOneCategory fullEventBetsOneCategory : betsOneGroup2.getBetsOneCategory()) {
                    if (fullEventBetsOneCategory.getOldMarketId() == couponAddRequestData.getMarketId() && (bets = fullEventBetsOneCategory.getBets()) != null) {
                        for (FullEventBet fullEventBet : bets) {
                            if (fullEventBet.getOldId() == couponAddRequestData.getOutcomeId() && Intrinsics.areEqual(fullEventBet.getMarketSpecifiers(), couponAddRequestData.getSpecifiers()) && !fullEventBet.isBet()) {
                                fullEventBet.setShowLoadingAnimation(z);
                            }
                        }
                    }
                }
            }
        }
        getEventData().postValue(value);
    }

    public final boolean makeNotBet(CouponAddRequestData couponAddRequestData) {
        List<BetsOneGroup> betsOneGroup;
        List<FullEventBet> bets;
        Intrinsics.checkNotNullParameter(couponAddRequestData, "couponAddRequestData");
        FullEventPresentationModel value = getEventData().getValue();
        if (value != null && (betsOneGroup = value.getBetsOneGroup()) != null) {
            for (BetsOneGroup betsOneGroup2 : betsOneGroup) {
                for (FullEventBetsOneCategory fullEventBetsOneCategory : betsOneGroup2.getBetsOneCategory()) {
                    if (fullEventBetsOneCategory.getOldMarketId() == couponAddRequestData.getMarketId() && (bets = fullEventBetsOneCategory.getBets()) != null) {
                        for (FullEventBet fullEventBet : bets) {
                            if (fullEventBet.getOldId() == couponAddRequestData.getOutcomeId() && Intrinsics.areEqual(fullEventBet.getMarketSpecifiers(), couponAddRequestData.getSpecifiers()) && fullEventBet.isBet()) {
                                fullEventBet.setBet(false);
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        getEventData().postValue(value);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateShowMarketButton(String str, String str2) {
        ArrayList arrayList;
        List<BetsOneGroup> betsOneGroup;
        ShownMarkets copy;
        FullEventPresentationModel value = getEventData().getValue();
        if (value == null || (betsOneGroup = value.getBetsOneGroup()) == null) {
            arrayList = null;
        } else {
            List<BetsOneGroup> list = betsOneGroup;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BetsOneGroup betsOneGroup2 : list) {
                List<FullEventBetsOneCategory> betsOneCategory = betsOneGroup2.getBetsOneCategory();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(betsOneCategory, 10));
                for (FullEventBetsOneCategory fullEventBetsOneCategory : betsOneCategory) {
                    if (Intrinsics.areEqual(fullEventBetsOneCategory.getCategoryTitle(), str) && Intrinsics.areEqual(betsOneGroup2.getGroupName(), str2)) {
                        copy = r16.copy((r18 & 1) != 0 ? r16.isNeedAnimation : true, (r18 & 2) != 0 ? r16.isMarketsShown : !fullEventBetsOneCategory.getShownMarkets().isMarketsShown(), (r18 & 4) != 0 ? r16.image : fullEventBetsOneCategory.getShownMarkets().isMarketsShown() ? R.drawable.ic_plus_full_event : R.drawable.ic_cross_full_event, (r18 & 8) != 0 ? r16.groupName : null, (r18 & 16) != 0 ? r16.categoryTitle : null, (r18 & 32) != 0 ? r16.tabName : null, (r18 & 64) != 0 ? r16.animateMarkets : null, (r18 & 128) != 0 ? fullEventBetsOneCategory.getShownMarkets().clearMarkets : null);
                        fullEventBetsOneCategory = fullEventBetsOneCategory.copy((r18 & 1) != 0 ? fullEventBetsOneCategory.groupName : null, (r18 & 2) != 0 ? fullEventBetsOneCategory.oldMarketId : 0L, (r18 & 4) != 0 ? fullEventBetsOneCategory.categoryTitle : null, (r18 & 8) != 0 ? fullEventBetsOneCategory.columns : 0, (r18 & 16) != 0 ? fullEventBetsOneCategory.shownMarkets : copy, (r18 & 32) != 0 ? fullEventBetsOneCategory.tip : Tip.copy$default(fullEventBetsOneCategory.getTip(), null, !fullEventBetsOneCategory.getShownMarkets().isMarketsShown(), 1, null), (r18 & 64) != 0 ? fullEventBetsOneCategory.bets : revokeOddsAnimationForBets(fullEventBetsOneCategory.getBets()));
                    }
                    arrayList3.add(fullEventBetsOneCategory);
                }
                arrayList2.add(BetsOneGroup.copy$default(betsOneGroup2, null, null, arrayList3, 3, null));
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            getEventData().postValue(FullEventPresentationModel.copy$default(value, null, null, false, arrayList, null, 23, null));
        }
    }

    private final List<FullEventBet> revokeOddsAnimationForBets(List<FullEventBet> list) {
        FullEventBet copy;
        if (list != null) {
            List<FullEventBet> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (FullEventBet fullEventBet : list2) {
                copy = fullEventBet.copy((r26 & 1) != 0 ? fullEventBet.name : null, (r26 & 2) != 0 ? fullEventBet.isBet : false, (r26 & 4) != 0 ? fullEventBet.marketSpecifiers : null, (r26 & 8) != 0 ? fullEventBet.rootBackground : null, (r26 & 16) != 0 ? fullEventBet.rootTouchListener : null, (r26 & 32) != 0 ? fullEventBet.lightCoefWithAnimation : CoefWithAnimation.copy$default(fullEventBet.getLightCoefWithAnimation(), null, LightAnimationState.NULL, 1, null), (r26 & 64) != 0 ? fullEventBet.couponAddRequestData : null, (r26 & 128) != 0 ? fullEventBet.stateClickOnBet : null, (r26 & 256) != 0 ? fullEventBet.isShowLoadingAnimation : false, (r26 & 512) != 0 ? fullEventBet.oldId : 0L, (r26 & 1024) != 0 ? fullEventBet.columnsNeedInOneRow : null);
                arrayList.add(copy);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAnimationForMarketsShown() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new FullEventViewModel$clearAnimationForMarketsShown$1(this, null), 3, null);
    }

    public final BetsOneGroup makeDiffForOdds(BetsOneGroup betsOneGroup, String tabName) {
        BetsOneGroup betsOneGroup2;
        List<FullEventBetsOneCategory> betsOneCategory;
        ArrayList arrayList;
        FullEventBetsOneCategory copy;
        FullEventBet fullEventBet;
        List<FullEventBetsOneCategory> betsOneCategory2;
        Object obj;
        List<FullEventBet> bets;
        Object obj2;
        boolean z;
        List<BetsOneGroup> betsOneGroup3;
        Object obj3;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        FullEventPresentationModel value = getEventData().getValue();
        ArrayList arrayList2 = null;
        if (value == null || (betsOneGroup3 = value.getBetsOneGroup()) == null) {
            betsOneGroup2 = null;
        } else {
            Iterator<T> it = betsOneGroup3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it.next();
                if (Intrinsics.areEqual(((BetsOneGroup) obj3).getGroupName(), tabName)) {
                    break;
                }
            }
            betsOneGroup2 = (BetsOneGroup) obj3;
        }
        if (betsOneGroup != null && (betsOneCategory = betsOneGroup.getBetsOneCategory()) != null) {
            List<FullEventBetsOneCategory> list = betsOneCategory;
            int i = 10;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (FullEventBetsOneCategory fullEventBetsOneCategory : list) {
                List<FullEventBet> bets2 = fullEventBetsOneCategory.getBets();
                if (bets2 != null) {
                    List<FullEventBet> list2 = bets2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                    for (FullEventBet fullEventBet2 : list2) {
                        if (betsOneGroup2 != null && (betsOneCategory2 = betsOneGroup2.getBetsOneCategory()) != null) {
                            Iterator<T> it2 = betsOneCategory2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it2.next();
                                if (Intrinsics.areEqual(((FullEventBetsOneCategory) obj).getCategoryTitle(), fullEventBetsOneCategory.getCategoryTitle())) {
                                    break;
                                }
                            }
                            FullEventBetsOneCategory fullEventBetsOneCategory2 = (FullEventBetsOneCategory) obj;
                            if (fullEventBetsOneCategory2 != null && (bets = fullEventBetsOneCategory2.getBets()) != null) {
                                Iterator<T> it3 = bets.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = it3.next();
                                    FullEventBet fullEventBet3 = (FullEventBet) obj2;
                                    if (fullEventBet3.getOldId() == fullEventBet2.getOldId() && Intrinsics.areEqual(fullEventBet3.getMarketSpecifiers(), fullEventBet2.getMarketSpecifiers())) {
                                        z = true;
                                        continue;
                                    } else {
                                        z = false;
                                        continue;
                                    }
                                    if (z) {
                                        break;
                                    }
                                }
                                fullEventBet = (FullEventBet) obj2;
                                if (fullEventBet != null && Intrinsics.areEqual(fullEventBet2.getLightCoefWithAnimation().getCoef(), fullEventBet.getLightCoefWithAnimation().getCoef())) {
                                    fullEventBet2 = fullEventBet2.copy((r26 & 1) != 0 ? fullEventBet2.name : null, (r26 & 2) != 0 ? fullEventBet2.isBet : false, (r26 & 4) != 0 ? fullEventBet2.marketSpecifiers : null, (r26 & 8) != 0 ? fullEventBet2.rootBackground : null, (r26 & 16) != 0 ? fullEventBet2.rootTouchListener : null, (r26 & 32) != 0 ? fullEventBet2.lightCoefWithAnimation : CoefWithAnimation.copy$default(fullEventBet2.getLightCoefWithAnimation(), null, LightAnimationState.NULL, 1, null), (r26 & 64) != 0 ? fullEventBet2.couponAddRequestData : null, (r26 & 128) != 0 ? fullEventBet2.stateClickOnBet : null, (r26 & 256) != 0 ? fullEventBet2.isShowLoadingAnimation : false, (r26 & 512) != 0 ? fullEventBet2.oldId : 0L, (r26 & 1024) != 0 ? fullEventBet2.columnsNeedInOneRow : null);
                                }
                                arrayList4.add(fullEventBet2);
                            }
                        }
                        fullEventBet = null;
                        if (fullEventBet != null) {
                            fullEventBet2 = fullEventBet2.copy((r26 & 1) != 0 ? fullEventBet2.name : null, (r26 & 2) != 0 ? fullEventBet2.isBet : false, (r26 & 4) != 0 ? fullEventBet2.marketSpecifiers : null, (r26 & 8) != 0 ? fullEventBet2.rootBackground : null, (r26 & 16) != 0 ? fullEventBet2.rootTouchListener : null, (r26 & 32) != 0 ? fullEventBet2.lightCoefWithAnimation : CoefWithAnimation.copy$default(fullEventBet2.getLightCoefWithAnimation(), null, LightAnimationState.NULL, 1, null), (r26 & 64) != 0 ? fullEventBet2.couponAddRequestData : null, (r26 & 128) != 0 ? fullEventBet2.stateClickOnBet : null, (r26 & 256) != 0 ? fullEventBet2.isShowLoadingAnimation : false, (r26 & 512) != 0 ? fullEventBet2.oldId : 0L, (r26 & 1024) != 0 ? fullEventBet2.columnsNeedInOneRow : null);
                        }
                        arrayList4.add(fullEventBet2);
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                copy = fullEventBetsOneCategory.copy((r18 & 1) != 0 ? fullEventBetsOneCategory.groupName : null, (r18 & 2) != 0 ? fullEventBetsOneCategory.oldMarketId : 0L, (r18 & 4) != 0 ? fullEventBetsOneCategory.categoryTitle : null, (r18 & 8) != 0 ? fullEventBetsOneCategory.columns : 0, (r18 & 16) != 0 ? fullEventBetsOneCategory.shownMarkets : null, (r18 & 32) != 0 ? fullEventBetsOneCategory.tip : null, (r18 & 64) != 0 ? fullEventBetsOneCategory.bets : arrayList);
                arrayList3.add(copy);
                i = 10;
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList5 = arrayList2;
        return arrayList5 != null ? BetsOneGroup.copy$default(betsOneGroup, null, null, arrayList5, 3, null) : betsOneGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUserDisableStatusCodeManager(kotlin.coroutines.Continuation<? super java.lang.Integer> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$getUserDisableStatusCodeManager$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$getUserDisableStatusCodeManager$1 r0 = (com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$getUserDisableStatusCodeManager$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$getUserDisableStatusCodeManager$1 r0 = new com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel$getUserDisableStatusCodeManager$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager r6 = r5.userAlreadyLoggedInManager
            boolean r6 = r6.isAuth()
            if (r6 == 0) goto L59
            com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager r6 = r5.userDisableStatusCodeManager
            kotlinx.coroutines.flow.Flow r6 = r6.getDisableStatusCodeFlow()
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r6, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            com.softlabs.userinfo.domain.user.domain.UserDisableStatusCode r6 = (com.softlabs.userinfo.domain.user.domain.UserDisableStatusCode) r6
            if (r6 == 0) goto L59
            int r6 = r6.getDisableStatusCode()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel.getUserDisableStatusCodeManager(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void clearEventData() {
        this.fullEventUseCase.clearEventData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        this.fullEventUseCase.onCleared();
        super.onCleared();
    }
}
