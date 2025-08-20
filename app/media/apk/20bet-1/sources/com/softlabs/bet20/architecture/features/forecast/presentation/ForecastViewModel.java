package com.softlabs.bet20.architecture.features.forecast.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.features.forecast.data.ForecastCacheManager;
import com.softlabs.bet20.architecture.features.forecast.data.ShakeManager;
import com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastActiveUseCase;
import com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCase;
import com.softlabs.bet20.architecture.features.forecast.domain.MakeForecastUseCase;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.bet20.architecture.features.forecast.utils.ForecastDataExtensionUtilsKt;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: ForecastViewModel.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u001a\u0010'\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020(0*J\u0011\u0010,\u001a\u00020(H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-J\b\u0010.\u001a\u0004\u0018\u00010 J\u0006\u0010/\u001a\u00020+J\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u000201J\u0006\u00103\u001a\u000201J\u0006\u00104\u001a\u000201J*\u00105\u001a\u0002012\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0017\u0012\u0004\u0012\u00020(0*2\b\u00106\u001a\u0004\u0018\u00010 J\u0006\u00107\u001a\u00020(J\u0006\u00108\u001a\u00020(J\u0006\u00109\u001a\u00020(J\u000e\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020+R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\u0015\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018 \u001a*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u00170\u00170\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR5\u0010\u001f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020  \u001a*\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00170\u00170\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b!\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b%\u0010\u001cR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006<"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/ForecastViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "loadForecastActiveUseCase", "Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastActiveUseCase;", "loadForecastHistoryUseCase", "Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastHistoryUseCase;", "makeForecastUseCase", "Lcom/softlabs/bet20/architecture/features/forecast/domain/MakeForecastUseCase;", "userBalanceAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "forecastCacheManager", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "shakeManager", "Lcom/softlabs/bet20/architecture/features/forecast/data/ShakeManager;", "(Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastActiveUseCase;Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastHistoryUseCase;Lcom/softlabs/bet20/architecture/features/forecast/domain/MakeForecastUseCase;Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/core/dispatchers/AppDispatchers;Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/bet20/architecture/features/forecast/data/ShakeManager;)V", "forecastHistoryLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/core/domain/OperationStatus;", "", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "kotlin.jvm.PlatformType", "getForecastHistoryLiveData", "()Landroidx/lifecycle/MutableLiveData;", "forecastHistoryLiveData$delegate", "Lkotlin/Lazy;", "forecastPresentationModelLiveData", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "getForecastPresentationModelLiveData", "forecastPresentationModelLiveData$delegate", "userBalanceLiveData", "", "getUserBalanceLiveData", "userBalanceLiveData$delegate", "checkBan", "", "onStatusUpdate", "Lkotlin/Function1;", "", "collectForecastPresentationModel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForecastPresentationModel", "getRandomClickCount", "loadForecastActive", "Lkotlinx/coroutines/Job;", "loadForecastActiveWithDelay", "loadForecastHistory", "loadForecastHistoryWithDelay", "makeForecast", "forecastPresentationModel", "observeBalance", "refreshData", "selectRandomOutcomes", "updateRandomClickCount", "count", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final AppDispatchers dispatchers;
    private final ForecastCacheManager forecastCacheManager;
    private final Lazy forecastHistoryLiveData$delegate;
    private final Lazy forecastPresentationModelLiveData$delegate;
    private final LoadForecastActiveUseCase loadForecastActiveUseCase;
    private final LoadForecastHistoryUseCase loadForecastHistoryUseCase;
    private final MakeForecastUseCase makeForecastUseCase;
    private final ShakeManager shakeManager;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserBalanceAmountManager userBalanceAmountManager;
    private final Lazy userBalanceLiveData$delegate;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel(LoadForecastActiveUseCase loadForecastActiveUseCase, LoadForecastHistoryUseCase loadForecastHistoryUseCase, MakeForecastUseCase makeForecastUseCase, UserBalanceAmountManager userBalanceAmountManager, UserAlreadyLoggedInManager userAlreadyLoggedInManager, AppDispatchers dispatchers, ForecastCacheManager forecastCacheManager, UserDisableStatusCodeManager userDisableStatusCodeManager, ShakeManager shakeManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(loadForecastActiveUseCase, "loadForecastActiveUseCase");
        Intrinsics.checkNotNullParameter(loadForecastHistoryUseCase, "loadForecastHistoryUseCase");
        Intrinsics.checkNotNullParameter(makeForecastUseCase, "makeForecastUseCase");
        Intrinsics.checkNotNullParameter(userBalanceAmountManager, "userBalanceAmountManager");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(forecastCacheManager, "forecastCacheManager");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(shakeManager, "shakeManager");
        this.loadForecastActiveUseCase = loadForecastActiveUseCase;
        this.loadForecastHistoryUseCase = loadForecastHistoryUseCase;
        this.makeForecastUseCase = makeForecastUseCase;
        this.userBalanceAmountManager = userBalanceAmountManager;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        this.dispatchers = dispatchers;
        this.forecastCacheManager = forecastCacheManager;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.shakeManager = shakeManager;
        final OperationStatus.Loading loading = OperationStatus.Loading.INSTANCE;
        this.forecastPresentationModelLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends ForecastPresentationModel>>>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<OperationStatus<? extends ForecastPresentationModel>> invoke() {
                return new MutableLiveData<>(loading);
            }
        });
        final OperationStatus.Loading loading2 = OperationStatus.Loading.INSTANCE;
        this.forecastHistoryLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends List<? extends ForecastHistoryDomainModel>>>>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<OperationStatus<? extends List<? extends ForecastHistoryDomainModel>>> invoke() {
                return new MutableLiveData<>(loading2);
            }
        });
        this.userBalanceLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    public final MutableLiveData<OperationStatus<ForecastPresentationModel>> getForecastPresentationModelLiveData() {
        return (MutableLiveData) this.forecastPresentationModelLiveData$delegate.getValue();
    }

    public final MutableLiveData<OperationStatus<List<ForecastHistoryDomainModel>>> getForecastHistoryLiveData() {
        return (MutableLiveData) this.forecastHistoryLiveData$delegate.getValue();
    }

    public final MutableLiveData<String> getUserBalanceLiveData() {
        return (MutableLiveData) this.userBalanceLiveData$delegate.getValue();
    }

    public final void updateRandomClickCount(int i) {
        this.shakeManager.updateRandomClickCount(i);
    }

    public final int getRandomClickCount() {
        return this.shakeManager.getRandomClickCount();
    }

    public final void observeBalance() {
        FlowKt.launchIn(FlowKt.onEach(this.userBalanceAmountManager.getBalanceFlow(), new ForecastViewModel$observeBalance$1(this, null)), getCoroutineScope());
    }

    public final void checkBan(Function1<? super Integer, Unit> onStatusUpdate) {
        Intrinsics.checkNotNullParameter(onStatusUpdate, "onStatusUpdate");
        FlowKt.launchIn(FlowKt.onEach(this.userDisableStatusCodeManager.getDisableStatusCodeFlow(), new ForecastViewModel$checkBan$1(this, onStatusUpdate, null)), getCoroutineScope());
    }

    public final ForecastPresentationModel getForecastPresentationModel() {
        return this.forecastCacheManager.getForecastPresentationModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collectForecastPresentationModel(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$1 r0 = (com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$1 r0 = new com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 == r3) goto L31
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6e
        L35:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel r2 = (com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.forecast.data.ForecastCacheManager r6 = r5.forecastCacheManager
            kotlinx.coroutines.flow.Flow r6 = r6.getForecastPresentationFlow()
            r2 = r5
            androidx.lifecycle.ViewModel r2 = (androidx.lifecycle.ViewModel) r2
            kotlinx.coroutines.CoroutineScope r2 = androidx.lifecycle.ViewModelKt.getViewModelScope(r2)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.stateIn(r6, r2, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            r2 = r5
        L59:
            kotlinx.coroutines.flow.StateFlow r6 = (kotlinx.coroutines.flow.StateFlow) r6
            com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$2 r4 = new com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel$collectForecastPresentationModel$2
            r4.<init>()
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.collect(r4, r0)
            if (r6 != r1) goto L6e
            return r1
        L6e:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel.collectForecastPresentationModel(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Job loadForecastActive() {
        return BaseArcViewModel.io$default(this, this, null, new ForecastViewModel$loadForecastActive$1(this, null), 1, null);
    }

    public final Job loadForecastActiveWithDelay() {
        return BaseArcViewModel.io$default(this, this, null, new ForecastViewModel$loadForecastActiveWithDelay$1(this, null), 1, null);
    }

    public final Job loadForecastHistory() {
        return BaseArcViewModel.io$default(this, this, null, new ForecastViewModel$loadForecastHistory$1(this, null), 1, null);
    }

    public final Job loadForecastHistoryWithDelay() {
        return BaseArcViewModel.io$default(this, this, null, new ForecastViewModel$loadForecastHistoryWithDelay$1(this, null), 1, null);
    }

    public final Job makeForecast(Function1<? super OperationStatus<Unit>, Unit> onStatusUpdate, ForecastPresentationModel forecastPresentationModel) {
        Intrinsics.checkNotNullParameter(onStatusUpdate, "onStatusUpdate");
        return BaseArcViewModel.io$default(this, this, null, new ForecastViewModel$makeForecast$1(this, onStatusUpdate, forecastPresentationModel, null), 1, null);
    }

    public final void refreshData() {
        getForecastHistoryLiveData().postValue(OperationStatus.Loading.INSTANCE);
        getForecastPresentationModelLiveData().postValue(OperationStatus.Loading.INSTANCE);
        loadForecastActive();
        loadForecastHistory();
    }

    public final void selectRandomOutcomes() {
        EventListPresentationData.Outcome.OutcomeClick clickData;
        Function0<Unit> onClick;
        EventPresentationState eventPresentationState;
        ForecastPresentationModel forecastPresentationModel = this.forecastCacheManager.getForecastPresentationModel();
        List<EventListPresentationData> tryToGetEventList = (forecastPresentationModel == null || (eventPresentationState = forecastPresentationModel.getEventPresentationState()) == null) ? null : ForecastDataExtensionUtilsKt.tryToGetEventList(eventPresentationState);
        if (tryToGetEventList != null) {
            for (EventListPresentationData eventListPresentationData : tryToGetEventList) {
                for (EventListPresentationData.OutcomeGroup outcomeGroup : eventListPresentationData.getOutcomeGroups()) {
                    if (!outcomeGroup.getOutcomes().isEmpty()) {
                        EventListPresentationData.Outcome outcome = outcomeGroup.getOutcomes().get(Random.Default.nextInt(outcomeGroup.getOutcomes().size()));
                        if (!outcome.getOutcomeStatus().isSelected() && (clickData = outcome.getClickData()) != null && (onClick = clickData.getOnClick()) != null) {
                            onClick.invoke();
                        }
                    }
                }
            }
        }
    }
}
