package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.coroutines.WrapSameVal;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilter;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterType;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCase;
import com.softlabs.bet20.architecture.features.preMatch.domain.data.mappers.PreMatchMappersKt;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.PreMatchFiltersPresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
/* compiled from: SportExSharedViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00109\u001a\u00020*H\u0002J\u0006\u0010:\u001a\u00020*J\u0006\u0010;\u001a\u00020*J\b\u0010<\u001a\u00020*H\u0002J\u0006\u0010=\u001a\u00020*R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R+\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u001c0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R!\u0010&\u001a\b\u0012\u0004\u0012\u00020!0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b'\u0010\u0018R#\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b+\u0010\u0018R\u001a\u0010-\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExSharedViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "sportExUseCase", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;", "(Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchUseCase;)V", "currentFilterIndexMain", "", "getCurrentFilterIndexMain", "()I", "setCurrentFilterIndexMain", "(I)V", "currentFilterIndexSecondary", "getCurrentFilterIndexSecondary", "setCurrentFilterIndexSecondary", "currentFilterType", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "getCurrentFilterType", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "setCurrentFilterType", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;)V", "filtersLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/PreMatchFiltersPresentationModel;", "getFiltersLiveData", "()Landroidx/lifecycle/MutableLiveData;", "filtersLiveData$delegate", "Lkotlin/Lazy;", "isBetErrorLiveData", "Lcom/softlabs/bet20/architecture/core/common/coroutines/WrapSameVal;", "isBetErrorLiveData$delegate", "isStartLoadedData", "", "preMatchModeFilter", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "getPreMatchModeFilter", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "setPreMatchModeFilter", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;)V", "preMatchModeLiveData", "getPreMatchModeLiveData", "preMatchModeLiveData$delegate", "refreshLiveData", "", "getRefreshLiveData", "refreshLiveData$delegate", "screenName", "", "getScreenName", "()Ljava/lang/String;", "setScreenName", "(Ljava/lang/String;)V", "selectedFilterNameData", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "getSelectedFilterNameData", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "setSelectedFilterNameData", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;)V", "changeSelectedFilter", "refreshData", "resetPreMatchMode", "showLoadersFilters", "showPreMatchFilters", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportExSharedViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private int currentFilterIndexMain;
    private int currentFilterIndexSecondary;
    private PreMatchFilterType currentFilterType;
    private final Lazy filtersLiveData$delegate;
    private final Lazy isBetErrorLiveData$delegate;
    private boolean isStartLoadedData;
    private PreMatchMode preMatchModeFilter;
    private final Lazy preMatchModeLiveData$delegate;
    private final Lazy refreshLiveData$delegate;
    private String screenName;
    private PreMatchFilterNameData selectedFilterNameData;
    private final PreMatchUseCase sportExUseCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExSharedViewModel(PreMatchUseCase sportExUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(sportExUseCase, "sportExUseCase");
        this.sportExUseCase = sportExUseCase;
        this.refreshLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<Unit>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Unit> invoke() {
                return new MutableLiveData<>(r1);
            }
        });
        this.filtersLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PreMatchFiltersPresentationModel>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PreMatchFiltersPresentationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.preMatchModeLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<PreMatchMode>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<PreMatchMode> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.isBetErrorLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<WrapSameVal<Integer>>>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$special$$inlined$lazyLiveData$4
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
        this.currentFilterIndexMain = 1;
        this.currentFilterIndexSecondary = 1;
        this.currentFilterType = PreMatchFilterType.MAIN;
        this.preMatchModeFilter = PreMatchMode.TopLeagues.INSTANCE;
        showLoadersFilters();
    }

    public final MutableLiveData<Unit> getRefreshLiveData() {
        return (MutableLiveData) this.refreshLiveData$delegate.getValue();
    }

    public final MutableLiveData<PreMatchFiltersPresentationModel> getFiltersLiveData() {
        return (MutableLiveData) this.filtersLiveData$delegate.getValue();
    }

    public final MutableLiveData<PreMatchMode> getPreMatchModeLiveData() {
        return (MutableLiveData) this.preMatchModeLiveData$delegate.getValue();
    }

    public final MutableLiveData<WrapSameVal<Integer>> isBetErrorLiveData() {
        return (MutableLiveData) this.isBetErrorLiveData$delegate.getValue();
    }

    public final PreMatchFilterNameData getSelectedFilterNameData() {
        return this.selectedFilterNameData;
    }

    public final void setSelectedFilterNameData(PreMatchFilterNameData preMatchFilterNameData) {
        this.selectedFilterNameData = preMatchFilterNameData;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final int getCurrentFilterIndexMain() {
        return this.currentFilterIndexMain;
    }

    public final void setCurrentFilterIndexMain(int i) {
        this.currentFilterIndexMain = i;
    }

    public final int getCurrentFilterIndexSecondary() {
        return this.currentFilterIndexSecondary;
    }

    public final void setCurrentFilterIndexSecondary(int i) {
        this.currentFilterIndexSecondary = i;
    }

    public final PreMatchFilterType getCurrentFilterType() {
        return this.currentFilterType;
    }

    public final void setCurrentFilterType(PreMatchFilterType preMatchFilterType) {
        Intrinsics.checkNotNullParameter(preMatchFilterType, "<set-?>");
        this.currentFilterType = preMatchFilterType;
    }

    public final PreMatchMode getPreMatchModeFilter() {
        return this.preMatchModeFilter;
    }

    public final void setPreMatchModeFilter(PreMatchMode preMatchMode) {
        this.preMatchModeFilter = preMatchMode;
    }

    public final void showPreMatchFilters() {
        if (this.isStartLoadedData) {
            return;
        }
        final MutableStateFlow<List<PreMatchFilter>> filtersFlow = this.sportExUseCase.getFiltersFlow();
        FlowKt.launchIn(FlowKt.onEach(new Flow<PreMatchFiltersPresentationModel>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super PreMatchFiltersPresentationModel> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes6.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SportExSharedViewModel this$0;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2", f = "SportExSharedViewModel.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2$1  reason: invalid class name */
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

                public AnonymousClass2(FlowCollector flowCollector, SportExSharedViewModel sportExSharedViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sportExSharedViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2$1 r0 = (com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 - r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2$1 r0 = new com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L55
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        java.util.List r7 = (java.util.List) r7
                        com.softlabs.bet20.architecture.features.preMatch.presentation.data.PreMatchFiltersPresentationModel r2 = new com.softlabs.bet20.architecture.features.preMatch.presentation.data.PreMatchFiltersPresentationModel
                        com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$1$1 r4 = new com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$1$1
                        com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel r5 = r6.this$0
                        r4.<init>(r5)
                        kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
                        com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState r5 = com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState.SUCCESS
                        r2.<init>(r7, r4, r5)
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r2, r0)
                        if (r7 != r1) goto L55
                        return r1
                    L55:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExSharedViewModel$showPreMatchFilters$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new SportExSharedViewModel$showPreMatchFilters$2(this, null)), getCoroutineScope());
        this.isStartLoadedData = true;
    }

    private final void showLoadersFilters() {
        getFiltersLiveData().setValue(new PreMatchFiltersPresentationModel(CollectionsKt.emptyList(), null, ScreenState.LOADING));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeSelectedFilter() {
        PreMatchFilter preMatchFilter;
        ArrayList arrayList;
        PreMatchFilterNameData nameData;
        List<PreMatchFilter> secondaryFilters;
        Object obj;
        PreMatchFiltersPresentationModel value = getFiltersLiveData().getValue();
        List<PreMatchFilter> filters = value != null ? value.getFilters() : null;
        List<PreMatchFilter> mapSelectedFilter = filters != null ? PreMatchMappersKt.mapSelectedFilter(filters, this.currentFilterIndexMain) : null;
        if (mapSelectedFilter != null) {
            Iterator<T> it = mapSelectedFilter.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((PreMatchFilter) obj).isSelected()) {
                    break;
                }
            }
            preMatchFilter = (PreMatchFilter) obj;
        } else {
            preMatchFilter = null;
        }
        List<PreMatchFilter> mapSelectedFilter2 = (preMatchFilter == null || (secondaryFilters = preMatchFilter.getSecondaryFilters()) == null) ? null : PreMatchMappersKt.mapSelectedFilter(secondaryFilters, this.currentFilterIndexSecondary);
        if (mapSelectedFilter != null) {
            List<PreMatchFilter> list = mapSelectedFilter;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PreMatchFilter preMatchFilter2 : list) {
                arrayList2.add(Intrinsics.areEqual(preMatchFilter2.getNameData().getId(), (preMatchFilter == null || (nameData = preMatchFilter.getNameData()) == null) ? null : nameData.getId()) ? PreMatchFilter.copy$default(preMatchFilter2, null, null, mapSelectedFilter2, false, false, null, 59, null) : PreMatchFilter.copy$default(preMatchFilter2, null, null, preMatchFilter2.getSecondaryFilters(), false, false, null, 59, null));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            MutableLiveData<PreMatchFiltersPresentationModel> filtersLiveData = getFiltersLiveData();
            PreMatchFiltersPresentationModel value2 = getFiltersLiveData().getValue();
            filtersLiveData.setValue(value2 != null ? PreMatchFiltersPresentationModel.copy$default(value2, arrayList, null, null, 6, null) : null);
        }
    }

    public final void refreshData() {
        getRefreshLiveData().setValue(Unit.INSTANCE);
    }

    public final void resetPreMatchMode() {
        getPreMatchModeLiveData().setValue(PreMatchMode.All.INSTANCE);
        this.currentFilterIndexMain = 0;
        this.currentFilterIndexSecondary = 1;
        this.currentFilterType = PreMatchFilterType.MAIN;
        this.preMatchModeFilter = PreMatchMode.All.INSTANCE;
        changeSelectedFilter();
    }
}
