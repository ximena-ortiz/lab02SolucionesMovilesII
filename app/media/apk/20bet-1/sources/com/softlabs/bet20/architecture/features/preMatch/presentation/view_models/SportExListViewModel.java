package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.coroutines.WrapSameVal;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.eventlist.domain.EventListUseCase;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeague;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.OpenLiveLeagueFrom;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.SportsDisciplinePresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.TopLeaguePresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.preferences.AppPrefs;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: SportExListViewModel.kt */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002deB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010I\u001a\u00020E2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010K\u001a\u0004\u0018\u00010\u001aH\u0002J\u000e\u0010L\u001a\u00020M2\u0006\u0010K\u001a\u00020\u001aJ\b\u0010N\u001a\u00020MH\u0002J\u0006\u0010O\u001a\u00020MJ\u0006\u0010P\u001a\u00020MJ\b\u0010Q\u001a\u00020MH\u0002J\b\u0010R\u001a\u00020MH\u0014J\u0010\u0010S\u001a\u00020M2\u0006\u0010T\u001a\u00020\u0011H\u0002J\u001a\u0010U\u001a\u00020M2\u0006\u0010V\u001a\u00020W2\b\u0010K\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010X\u001a\u00020M2\u0006\u0010K\u001a\u00020\u001aH\u0002J\u0010\u0010Y\u001a\u00020M2\b\b\u0002\u0010Z\u001a\u00020[J\b\u0010\\\u001a\u00020MH\u0002J\u000e\u0010]\u001a\u00020M2\u0006\u0010^\u001a\u00020[J\b\u0010_\u001a\u00020MH\u0002J\b\u0010`\u001a\u00020MH\u0002J2\u0010a\u001a\u00020M2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002J\u0010\u0010c\u001a\u00020M2\u0006\u0010T\u001a\u00020\u0011H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b!\u0010\u0013R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b%\u0010&R+\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b(\u0010\u0013R \u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R#\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\r\u001a\u0004\b5\u0010\u0013R\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010C\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020E F*\n\u0012\u0004\u0012\u00020E\u0018\u00010D0D0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\r\u001a\u0004\bG\u0010\u0013¨\u0006f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "Lorg/koin/core/component/KoinComponent;", "sportExUseCase", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;Lcom/softlabs/preferences/AppPrefs;)V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "dataOutrightsLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDiscipline;", "getDataOutrightsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "dataOutrightsLiveData$delegate", "dataTopLeagueLiveData", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/TopLeaguePresentationModel;", "getDataTopLeagueLiveData", "dataTopLeagueLiveData$delegate", "displayMode", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "getDisplayMode", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "setDisplayMode", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;)V", "eventListLiveData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "getEventListLiveData", "eventListLiveData$delegate", "eventListUseCase", "Lcom/softlabs/bet20/architecture/features/eventlist/domain/EventListUseCase;", "getEventListUseCase", "()Lcom/softlabs/bet20/architecture/features/eventlist/domain/EventListUseCase;", "eventListUseCase$delegate", "isBetErrorLiveData", "Lcom/softlabs/bet20/architecture/core/common/coroutines/WrapSameVal;", "", "isBetErrorLiveData$delegate", "listIDS", "", "", "getListIDS", "()Ljava/util/Set;", "setListIDS", "(Ljava/util/Set;)V", "navigationLiveData", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "getNavigationLiveData", "navigationLiveData$delegate", "openLiveLeagueFrom", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/OpenLiveLeagueFrom;", "getOpenLiveLeagueFrom", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/OpenLiveLeagueFrom;", "setOpenLiveLeagueFrom", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/OpenLiveLeagueFrom;)V", "screenName", "", "getScreenName", "()Ljava/lang/String;", "setScreenName", "(Ljava/lang/String;)V", "sportsData", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/SportsDisciplinePresentationModel;", "kotlin.jvm.PlatformType", "getSportsData", "sportsData$delegate", "createSportsDisciplinePresentationModel", "list", "preMatchMode", "getCalendarDataOfDisplayMode", "", "getDataTopLeague", "getEventList", "getOutrights", "loadData", "onCleared", "onExpandClick", "sportsDiscipline", "onInnerClick", "sportLeague", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "refreshCalendarData", "refreshData", "isAfterCollapsingApp", "", "refreshOutrights", "setIsActive", "isActive", "showEventsError", "subsFlow", "updateVisual", "newDataList", "writeShowed", "Navigation", "SportExPresentationModel", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportExListViewModel extends BaseArcViewModel implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final AppPrefs appPrefs;
    private final Lazy dataOutrightsLiveData$delegate;
    private final Lazy dataTopLeagueLiveData$delegate;
    private PreMatchMode displayMode;
    private final Lazy eventListLiveData$delegate;
    private final Lazy eventListUseCase$delegate;
    private final Lazy isBetErrorLiveData$delegate;
    private Set<Long> listIDS;
    private final Lazy navigationLiveData$delegate;
    private OpenLiveLeagueFrom openLiveLeagueFrom;
    private String screenName;
    private final PreMatchUseCase sportExUseCase;
    private final Lazy sportsData$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExListViewModel(PreMatchUseCase sportExUseCase, AppPrefs appPrefs) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(sportExUseCase, "sportExUseCase");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.sportExUseCase = sportExUseCase;
        this.appPrefs = appPrefs;
        final SportExListViewModel sportExListViewModel = this;
        final SportExListViewModel$eventListUseCase$2 sportExListViewModel$eventListUseCase$2 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$eventListUseCase$2
            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(false);
            }
        };
        this.eventListUseCase$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<EventListUseCase>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$inject$default$1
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
                Function0<? extends ParametersHolder> function0 = sportExListViewModel$eventListUseCase$2;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(EventListUseCase.class), qualifier, function0);
            }
        });
        final OperationStatus.Loading loading = OperationStatus.Loading.INSTANCE;
        this.sportsData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends SportsDisciplinePresentationModel>>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<OperationStatus<? extends SportsDisciplinePresentationModel>> invoke() {
                return new MutableLiveData<>(loading);
            }
        });
        this.dataTopLeagueLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<TopLeaguePresentationModel>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<TopLeaguePresentationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.dataOutrightsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends SportsDiscipline>>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends SportsDiscipline>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.eventListLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<EventPresentationState>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<EventPresentationState> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.navigationLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Navigation>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<SportExListViewModel.Navigation> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.listIDS = new LinkedHashSet();
        this.isBetErrorLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<WrapSameVal<Integer>>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$lazyLiveData$6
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
        this.amplitudeUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$special$$inlined$inject$default$2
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
        this.screenName = "";
        this.openLiveLeagueFrom = OpenLiveLeagueFrom.SPORTS;
        loadData();
        subsFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EventListUseCase getEventListUseCase() {
        return (EventListUseCase) this.eventListUseCase$delegate.getValue();
    }

    public final MutableLiveData<OperationStatus<SportsDisciplinePresentationModel>> getSportsData() {
        return (MutableLiveData) this.sportsData$delegate.getValue();
    }

    public final MutableLiveData<TopLeaguePresentationModel> getDataTopLeagueLiveData() {
        return (MutableLiveData) this.dataTopLeagueLiveData$delegate.getValue();
    }

    public final MutableLiveData<List<SportsDiscipline>> getDataOutrightsLiveData() {
        return (MutableLiveData) this.dataOutrightsLiveData$delegate.getValue();
    }

    public final MutableLiveData<EventPresentationState> getEventListLiveData() {
        return (MutableLiveData) this.eventListLiveData$delegate.getValue();
    }

    public final MutableLiveData<Navigation> getNavigationLiveData() {
        return (MutableLiveData) this.navigationLiveData$delegate.getValue();
    }

    public final Set<Long> getListIDS() {
        return this.listIDS;
    }

    public final void setListIDS(Set<Long> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.listIDS = set;
    }

    public final MutableLiveData<WrapSameVal<Integer>> isBetErrorLiveData() {
        return (MutableLiveData) this.isBetErrorLiveData$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final PreMatchMode getDisplayMode() {
        return this.displayMode;
    }

    public final void setDisplayMode(PreMatchMode preMatchMode) {
        this.displayMode = preMatchMode;
    }

    public final OpenLiveLeagueFrom getOpenLiveLeagueFrom() {
        return this.openLiveLeagueFrom;
    }

    public final void setOpenLiveLeagueFrom(OpenLiveLeagueFrom openLiveLeagueFrom) {
        Intrinsics.checkNotNullParameter(openLiveLeagueFrom, "<set-?>");
        this.openLiveLeagueFrom = openLiveLeagueFrom;
    }

    private final void loadData() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$loadData$1(this, null), 3, null);
    }

    private final void subsFlow() {
        FlowKt.launchIn(FlowKt.onEach(getEventListUseCase().isCriticalError(), new SportExListViewModel$subsFlow$1(this, null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(getEventListUseCase().isBetErrorFlow(), new SportExListViewModel$subsFlow$2(this, null)), getCoroutineScope());
        final Flow sample = FlowKt.sample(getEventListUseCase().getEventListStateFlow(), 200L);
        FlowKt.launchIn(FlowKt.onEach(new Flow<EventPresentationState>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventPresentationState> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes6.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SportExListViewModel this$0;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$$inlined$map$1$2", f = "SportExListViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$$inlined$map$1$2$1  reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, SportExListViewModel sportExListViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sportExListViewModel;
                }

                /* JADX WARN: Multi-variable type inference failed */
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
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new SportExListViewModel$subsFlow$4(this, null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(getEventListUseCase().getNavigateToLoginFlow(), new SportExListViewModel$subsFlow$5(this, null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(this.sportExUseCase.isCriticalErrorFlow(), new SportExListViewModel$subsFlow$6(this, null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(this.sportExUseCase.getTopLeagueFlow(), new SportExListViewModel$subsFlow$7(this, null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(this.sportExUseCase.getOutrightDataFlow(), new SportExListViewModel$subsFlow$8(this, null)), getCoroutineScope());
    }

    public final void getEventList() {
        if (getNetworkChangeReceiver().isNetworkNotDisabled()) {
            getEventListLiveData().setValue(EventPresentationState.Loading.INSTANCE);
            BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$getEventList$1(this, null), 3, null);
            return;
        }
        showEventsError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEventsError() {
        getEventListLiveData().postValue(EventPresentationState.Error.INSTANCE);
    }

    private final void getDataTopLeague() {
        if (getNetworkChangeReceiver().isNetworkNotDisabled()) {
            getDataTopLeagueLiveData().postValue(new TopLeaguePresentationModel(CollectionsKt.emptyList(), null, ScreenState.LOADING));
            BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$getDataTopLeague$1(this, null), 3, null);
            return;
        }
        getDataTopLeagueLiveData().postValue(new TopLeaguePresentationModel(CollectionsKt.emptyList(), null, ScreenState.ERROR, 2, null));
    }

    public final void getOutrights() {
        updateVisual$default(this, null, PreMatchMode.Outright.INSTANCE, this.sportExUseCase.returnOutrights(), 1, null);
    }

    private final void writeShowed(SportsDiscipline sportsDiscipline) {
        if (this.listIDS.contains(Long.valueOf(sportsDiscipline.getId()))) {
            this.listIDS.remove(Long.valueOf(sportsDiscipline.getId()));
        } else {
            this.listIDS.add(Long.valueOf(sportsDiscipline.getId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateVisual$default(SportExListViewModel sportExListViewModel, SportsDiscipline sportsDiscipline, PreMatchMode preMatchMode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sportsDiscipline = null;
        }
        if ((i & 2) != 0) {
            preMatchMode = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        sportExListViewModel.updateVisual(sportsDiscipline, preMatchMode, list);
    }

    private final void updateVisual(SportsDiscipline sportsDiscipline, PreMatchMode preMatchMode, List<SportsDiscipline> list) {
        if (sportsDiscipline != null && preMatchMode != null) {
            writeShowed(sportsDiscipline);
            BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$updateVisual$1(preMatchMode, this, null), 3, null);
        } else if (list != null) {
            if (preMatchMode != null && Intrinsics.areEqual(preMatchMode, PreMatchMode.Outright.INSTANCE) && this.listIDS.isEmpty()) {
                if (!list.isEmpty()) {
                    this.listIDS.add(Long.valueOf(((SportsDiscipline) CollectionsKt.first((List<? extends Object>) list)).getId()));
                }
            } else if (this.listIDS.isEmpty() && this.openLiveLeagueFrom == OpenLiveLeagueFrom.LIVE && (!list.isEmpty())) {
                this.listIDS.add(Long.valueOf(((SportsDiscipline) CollectionsKt.first((List<? extends Object>) list)).getId()));
            }
            List<SportsDiscipline> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SportsDiscipline sportsDiscipline2 : list2) {
                if (this.listIDS.contains(Long.valueOf(sportsDiscipline2.getId()))) {
                    sportsDiscipline2 = sportsDiscipline2.copy((r20 & 1) != 0 ? sportsDiscipline2.id : 0L, (r20 & 2) != 0 ? sportsDiscipline2.name : null, (r20 & 4) != 0 ? sportsDiscipline2.countEvents : 0, (r20 & 8) != 0 ? sportsDiscipline2.dataOwnership : null, (r20 & 16) != 0 ? sportsDiscipline2.isTopLeague : false, (r20 & 32) != 0 ? sportsDiscipline2.countEventsLive : 0, (r20 & 64) != 0 ? sportsDiscipline2.selected : true, (r20 & 128) != 0 ? sportsDiscipline2.itemList : null);
                }
                arrayList.add(sportsDiscipline2);
            }
            getSportsData().postValue(new OperationStatus.Success(createSportsDisciplinePresentationModel(arrayList, preMatchMode)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportsDisciplinePresentationModel createSportsDisciplinePresentationModel(List<SportsDiscipline> list, final PreMatchMode preMatchMode) {
        ArrayList arrayList;
        SportsDiscipline copy;
        if (this.openLiveLeagueFrom == OpenLiveLeagueFrom.LIVE) {
            List<SportsDiscipline> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SportsDiscipline sportsDiscipline : list2) {
                copy = sportsDiscipline.copy((r20 & 1) != 0 ? sportsDiscipline.id : 0L, (r20 & 2) != 0 ? sportsDiscipline.name : null, (r20 & 4) != 0 ? sportsDiscipline.countEvents : sportsDiscipline.getCountEventsLive(), (r20 & 8) != 0 ? sportsDiscipline.dataOwnership : null, (r20 & 16) != 0 ? sportsDiscipline.isTopLeague : false, (r20 & 32) != 0 ? sportsDiscipline.countEventsLive : sportsDiscipline.getCountEvents(), (r20 & 64) != 0 ? sportsDiscipline.selected : false, (r20 & 128) != 0 ? sportsDiscipline.itemList : null);
                arrayList2.add(copy);
            }
            arrayList = arrayList2;
        } else {
            arrayList = list;
        }
        return new SportsDisciplinePresentationModel(arrayList, new Function1<SportsDiscipline, Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$createSportsDisciplinePresentationModel$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SportsDiscipline sportsDiscipline2) {
                invoke2(sportsDiscipline2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(SportsDiscipline sportsDiscipline2) {
                Intrinsics.checkNotNullParameter(sportsDiscipline2, "sportsDiscipline");
                SportExListViewModel.this.onExpandClick(sportsDiscipline2);
            }
        }, new Function1<SportLeague, Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$createSportsDisciplinePresentationModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SportLeague sportLeague) {
                invoke2(sportLeague);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(SportLeague sportLeague) {
                Intrinsics.checkNotNullParameter(sportLeague, "sportLeague");
                SportExListViewModel.this.onInnerClick(sportLeague, preMatchMode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExpandClick(SportsDiscipline sportsDiscipline) {
        getAmplitudeUtils().sportCategorySelect(sportsDiscipline.getName());
        updateVisual$default(this, sportsDiscipline, this.displayMode, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInnerClick(SportLeague sportLeague, PreMatchMode preMatchMode) {
        if (Intrinsics.areEqual(preMatchMode, PreMatchMode.Outright.INSTANCE)) {
            getNavigationLiveData().setValue(new Navigation.NavToFullLeague(sportLeague.getId()));
        } else if (sportLeague.isTopLeague()) {
            getNavigationLiveData().setValue(new Navigation.NavToEventsFragment(sportLeague));
        } else {
            getNavigationLiveData().setValue(new Navigation.NavToPreMatchLeaguesFragment(sportLeague, this.sportExUseCase.getEventsStatusFromPreMatchMode(this.displayMode)));
        }
    }

    public final void getCalendarDataOfDisplayMode(PreMatchMode preMatchMode) {
        Intrinsics.checkNotNullParameter(preMatchMode, "preMatchMode");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$getCalendarDataOfDisplayMode$1(this, preMatchMode, null), 3, null);
    }

    public static /* synthetic */ void refreshData$default(SportExListViewModel sportExListViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sportExListViewModel.refreshData(z);
    }

    public final void refreshData(boolean z) {
        PreMatchMode preMatchMode;
        PreMatchMode preMatchMode2 = this.displayMode;
        if (Intrinsics.areEqual(preMatchMode2, PreMatchMode.Outright.INSTANCE)) {
            refreshOutrights();
        } else {
            if ((Intrinsics.areEqual(preMatchMode2, PreMatchMode.All.INSTANCE) ? true : preMatchMode2 instanceof PreMatchMode.Today ? true : preMatchMode2 instanceof PreMatchMode.Calendar ? true : Intrinsics.areEqual(preMatchMode2, PreMatchMode.Live.INSTANCE)) && (preMatchMode = this.displayMode) != null) {
                refreshCalendarData(preMatchMode);
            }
        }
        if (z) {
            return;
        }
        getEventListLiveData().setValue(EventPresentationState.Loading.INSTANCE);
        getEventList();
        getDataTopLeagueLiveData().postValue(new TopLeaguePresentationModel(CollectionsKt.emptyList(), null, ScreenState.LOADING));
        getDataTopLeague();
    }

    private final void refreshCalendarData(PreMatchMode preMatchMode) {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$refreshCalendarData$1(this, preMatchMode, null), 3, null);
    }

    private final void refreshOutrights() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SportExListViewModel$refreshOutrights$1(this, null), 3, null);
    }

    public final void setIsActive(boolean z) {
        getEventListUseCase().setIsActive(z);
    }

    /* compiled from: SportExListViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$SportExPresentationModel;", "", "isEventListVisible", "", "leagues", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "eventList", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "(ZLjava/util/List;Ljava/util/List;)V", "getEventList", "()Ljava/util/List;", "()Z", "getLeagues", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class SportExPresentationModel {
        public static final int $stable = 8;
        private final List<EventListPresentationData> eventList;
        private final boolean isEventListVisible;
        private final List<SportLeague> leagues;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SportExPresentationModel copy$default(SportExPresentationModel sportExPresentationModel, boolean z, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = sportExPresentationModel.isEventListVisible;
            }
            if ((i & 2) != 0) {
                list = sportExPresentationModel.leagues;
            }
            if ((i & 4) != 0) {
                list2 = sportExPresentationModel.eventList;
            }
            return sportExPresentationModel.copy(z, list, list2);
        }

        public final boolean component1() {
            return this.isEventListVisible;
        }

        public final List<SportLeague> component2() {
            return this.leagues;
        }

        public final List<EventListPresentationData> component3() {
            return this.eventList;
        }

        public final SportExPresentationModel copy(boolean z, List<SportLeague> list, List<EventListPresentationData> list2) {
            return new SportExPresentationModel(z, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SportExPresentationModel) {
                SportExPresentationModel sportExPresentationModel = (SportExPresentationModel) obj;
                return this.isEventListVisible == sportExPresentationModel.isEventListVisible && Intrinsics.areEqual(this.leagues, sportExPresentationModel.leagues) && Intrinsics.areEqual(this.eventList, sportExPresentationModel.eventList);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean z = this.isEventListVisible;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            List<SportLeague> list = this.leagues;
            int hashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
            List<EventListPresentationData> list2 = this.eventList;
            return hashCode + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            boolean z = this.isEventListVisible;
            List<SportLeague> list = this.leagues;
            List<EventListPresentationData> list2 = this.eventList;
            return "SportExPresentationModel(isEventListVisible=" + z + ", leagues=" + list + ", eventList=" + list2 + ")";
        }

        public SportExPresentationModel(boolean z, List<SportLeague> list, List<EventListPresentationData> list2) {
            this.isEventListVisible = z;
            this.leagues = list;
            this.eventList = list2;
        }

        public /* synthetic */ SportExPresentationModel(boolean z, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2);
        }

        public final boolean isEventListVisible() {
            return this.isEventListVisible;
        }

        public final List<SportLeague> getLeagues() {
            return this.leagues;
        }

        public final List<EventListPresentationData> getEventList() {
            return this.eventList;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        getEventListUseCase().onCleared();
        super.onCleared();
    }

    /* compiled from: SportExListViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "", "()V", "NavToEventsFragment", "NavToEventsFragmentFromTopLeague", "NavToFullEvent", "NavToFullLeague", "NavToLoginDialog", "NavToPreMatchLeaguesFragment", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragment;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragmentFromTopLeague;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToFullEvent;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToFullLeague;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToLoginDialog;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToPreMatchLeaguesFragment;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static abstract class Navigation {
        public static final int $stable = 0;

        public /* synthetic */ Navigation(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToFullEvent;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", GlobalKt.ARG_EVENT_ID, "", "isHideFab", "", "broadcastLink", "", "isTop", "isLiveTop", "(JZLjava/lang/String;ZZ)V", "getBroadcastLink", "()Ljava/lang/String;", "getEventId", "()J", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        private Navigation() {
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToLoginDialog;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToLoginDialog extends Navigation {
            public static final int $stable = 0;
            public static final NavToLoginDialog INSTANCE = new NavToLoginDialog();

            private NavToLoginDialog() {
                super(null);
            }
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragmentFromTopLeague;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "name", "", GlobalKt.ARG_SPORT_ID, "", "ids", "(Ljava/lang/String;JJ)V", "getIds", "()J", "getName", "()Ljava/lang/String;", "getSportId", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToEventsFragmentFromTopLeague extends Navigation {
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
            public NavToEventsFragmentFromTopLeague(String name, long j, long j2) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.sportId = j;
                this.ids = j2;
            }
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragment;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "sportLeague", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;)V", "getSportLeague", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToEventsFragment extends Navigation {
            public static final int $stable = 8;
            private final SportLeague sportLeague;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavToEventsFragment(SportLeague sportLeague) {
                super(null);
                Intrinsics.checkNotNullParameter(sportLeague, "sportLeague");
                this.sportLeague = sportLeague;
            }

            public final SportLeague getSportLeague() {
                return this.sportLeague;
            }
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToPreMatchLeaguesFragment;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", "sportLeague", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "eventsStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;Lcom/softlabs/network/model/response/events/EventStatus;)V", "getEventsStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getSportLeague", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToPreMatchLeaguesFragment extends Navigation {
            public static final int $stable = 8;
            private final EventStatus eventsStatus;
            private final SportLeague sportLeague;

            public final SportLeague getSportLeague() {
                return this.sportLeague;
            }

            public final EventStatus getEventsStatus() {
                return this.eventsStatus;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavToPreMatchLeaguesFragment(SportLeague sportLeague, EventStatus eventsStatus) {
                super(null);
                Intrinsics.checkNotNullParameter(sportLeague, "sportLeague");
                Intrinsics.checkNotNullParameter(eventsStatus, "eventsStatus");
                this.sportLeague = sportLeague;
                this.eventsStatus = eventsStatus;
            }
        }

        /* compiled from: SportExListViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToFullLeague;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation;", FullLeagueFragmentKt.OUTRIGHT_ID, "", "(J)V", "getOutrightId", "()J", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class NavToFullLeague extends Navigation {
            public static final int $stable = 0;
            private final long outrightId;

            public NavToFullLeague(long j) {
                super(null);
                this.outrightId = j;
            }

            public final long getOutrightId() {
                return this.outrightId;
            }
        }
    }
}
